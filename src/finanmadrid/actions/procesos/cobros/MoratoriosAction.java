package finanmadrid.actions.procesos.cobros;

import hildebrando.framework.util.Fechas;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.StringUtils;
import org.fmm.logger.RegistroTiempos;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.procesos.cobros.CalculaMoratoriosBean;
import finanmadrid.beans.procesos.cobros.MoratorioBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.cobranza.CobranzaConsultasService;
import finanmadrid.dominio.procesos.cobros.MoratorioService;
import finanmadrid.dominio.procesos.cobros.Parametros;
import finanmadrid.dominio.reportes.cobranza.CobrosMoratoriosService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.procesos.cobros.CalculaMoratoriosForm;
import finanmadrid.persistencia.filters.cobranza.ConsultaCobranzaEncabezadoMoratorioSqlFilter;
import finanmadrid.persistencia.pojo.CatTiposPenalizacion;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Penalizaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.cobranza.SqlConsultaEncabezadoMoratorios;
import finanmadrid.persistencia.servicios.FilterService;

public class MoratoriosAction extends SiafaBaseAction {
	private MoratorioService moraManejador;
	private CobrosMoratoriosService cobrosMoratoriosManejador;
	private FilterService filterService;
	private CobranzaConsultasService cobranzaConsultasManejador;

	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		CalculaMoratoriosForm forma = (CalculaMoratoriosForm) form;
		
		forma.setCondonacionUsuario(cobrosMoratoriosManejador.determinarCondonacionXusuario(forma.getIdUsr()));
		
		Long conteo = SiafaConstantes.CERO_LONG;
		if(forma.getOrderList() != null){
			if(!forma.getOrderList().isEmpty()){
				for (CalculaMoratoriosBean element : forma.getOrderList()) {
					if(forma.getNumeroReciboParametro().toString().equals(element.getNumeroRecibo())){
						if(new Double(element.getDescMoratorios()) > 0.0){
							if(new Double(element.getDescMoratorios()) < element.getPenalizacionCobrado()){
								throw new ValidationException("error.validacion","No puedes ingresar un moratorio asignado de "+Parser.toMoneda(new Double(element.getDescMoratorios()))+" menor al moratorio cobrado "+Parser.toMoneda(new Double(element.getPenalizacionCobrado()))+" en recibo "+element.getNumeroRecibo()+" ");
							}
						}
						if(new Double(element.getDescMoratorios()).equals(element.getPenalizacionCobrado())){
							conteo++;
						}
						if(conteo.equals(SiafaConstantes.CERO_LONG)){
							if(element.getMoratorioCalculado() < new Double(element.getDescMoratorios())){
								throw new ValidationException("error.validacion","No puedes ingresar un moratorio asignado de "+Parser.toMoneda(new Double(element.getDescMoratorios()))+" mayor al moratorio calculado de "+Parser.toMoneda(new Double(element.getMoratorioCalculado()))+" en recibo "+element.getNumeroRecibo()+" ");
							}
						}
					}
				}
			}			
		}		
		
		if (forma.getOp() != null) {
			if ("Aplicar".equals(forma.getOp())) {
				pagoMoratorioPorRecibo(forma);
				Date fechaHoy = new Date();
				String fechaParametro = Parser.shDate(fechaHoy);
				cobranzaConsultasManejador.guardarIndividualCalculadoAsignado(forma.getUser().getIdUsuario(), fechaParametro, forma.getIdOper(),Parser.mkLong(forma.getNumeroReciboParametro()));
			} 
		} 

	}

	/**
	 * guarda el monto de la tabla de penalizaciones
	 * @param obj
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	private void pagoMoratorioPorRecibo(CalculaMoratoriosForm calculaMoratoriosForm) throws ValidationException,FinanMadridException{
		CalculaMoratoriosForm forma = (CalculaMoratoriosForm)calculaMoratoriosForm;
		if(forma.getMora() == null){
			forma.setMora(new MoratorioBean());
		}
		forma.getMora().setPenas(new ArrayList<Penalizaciones>());
		Long idOper = forma.getIdOper();
		List <CalculaMoratoriosBean> beans = forma.getOrderList();
		String recibos = "";
		for (CalculaMoratoriosBean element : beans){
			if(forma.getNumeroReciboParametro().toString().equals(element.getNumeroRecibo())){
			
				if (Parser.mkDouble(Fechas.strQuitaComas(element.getDescMoratorios())) - Parser.mkDouble(element.getMoraPagada()) < 0){
					recibos += " " + element.getNumeroRecibo();
					throw new ValidationException("error.validacion","El importe Asignado no puede ser menor al importe pagado del recibo: "+forma.getNumeroReciboParametro());
					
				} else {
					Double desMoratorios = Double.valueOf(Fechas.strQuitaComas(element.getDescMoratorios()));
					if(desMoratorios < 0){
						continue;
					}
					Double moratorios = Parser.round(desMoratorios / (1 + getIvaA(idOper,forma.getIdProsOper(),null)));
					Double ivaMoratorios = moratorios * getIvaA(idOper,forma.getIdProsOper(),null);
					Long recibo = Parser.mkLong(element.getNumeroRecibo());
					if(recibo == null){
						continue;
					}
					Penalizaciones penalizacion = mkPenalizacion(idOper, recibo, Parametros.MORATORIOS, desMoratorios);
					if (penalizacion == null){
						continue;
					}
					penalizacion.setAudFecha(new Date());
					penalizacion.setAudUsuario(forma.getIdUsr());
					penalizacion.setImporte(moratorios);
					penalizacion.setIva(ivaMoratorios);
					penalizacion.setImporteAnterior(new Double("0"));
					penalizacion.setFechaVigencia(new Date());
					penalizacion.setAux1(recibo);
					forma.getMora().getPenas().add(penalizacion);
				}		
		}
		}
		cobrosMoratoriosManejador.guardarAsignacionPenalizacion(forma.getMora().getPenas());
	}
	
	/**
	 * Llena los datos de la tabla de penalizaciones para despues guardar
	 * @param idOper
	 * @param numRecibo
	 * @param idPenalizacion
	 * @param impCond
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	protected Penalizaciones mkPenalizacion(Long idOper, Long numRecibo, Long idPenalizacion, Double impCond ) throws FinanMadridException {
		try {
			List<Penalizaciones> penalizaciones = (List<Penalizaciones>) siafaManejador.findByProperties
					(Penalizaciones.class, "operaciones.idOper = ? and aux1 = ? ", idOper, numRecibo);
			for(Penalizaciones pena : penalizaciones){
				return pena;
			}
			Penalizaciones pena = new Penalizaciones();
			pena.setOperaciones(new Operaciones(idOper));
			pena.setAux1(numRecibo);
			pena.setCatTiposPenalizacion(new CatTiposPenalizacion (SiafaConstantes.DOS_LONG));
			return pena;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}	
	
	
	
	/**
	 * obtener los datos de la operacion para alimentar al metodo IVA B
	 * @param idOper
	 * @param idProsOper
	 * @param at
	 * @return
	 * @throws FinanMadridException
	 */
	public double getIvaA(Long idOper, Long idProsOper, Date at) throws FinanMadridException{
		double iva = .16;
		VwProsVehiculoCotizacion pvc = null;
		if(idProsOper != null){
			pvc =(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ?", idProsOper);
			//VwProsVehiculoCotizacion pvc = pvcDAO.findByPOper(idProsOper);
			if(pvc != null && pvc.getCotizaciones() != null && pvc.getCotizaciones().getCatIva() != null && 
				pvc.getCotizaciones().getCatIva().getValor() != null)
				iva = pvc.getCotizaciones().getCatIva().getValor();
		}
		if(pvc.getCotizaciones().getIdCotizacion() != null){
			Cotizaciones cotiza =(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ?", pvc.getCotizaciones().getIdCotizacion());
			if(cotiza != null && cotiza.getCatIva() != null && cotiza.getCatIva().getValor() != null){
				iva = cotiza.getCatIva().getValor();
			}
		}
		return getIvaB(iva, at);
	}
	
	/**
	 * obtiene los datos de IVA A, para dar el valor de IVA final para la operacion
	 * @param iva
	 * @param at
	 * @return
	 */
	private double getIvaB(double iva, Date at){
		Calendar cat = Calendar.getInstance();
		Calendar civa = Calendar.getInstance();
		
		if(at != null) {
			cat.setTime(at);
		}

		String fechaNewIVA = ParametrosSistema.obtenerValor(IndiceParametros.FECHA_NEW_IVA);
		if(StringUtils.isNotBlank(fechaNewIVA)) {
			civa.setTime(Parser.mkDate(fechaNewIVA));
		}
		
		//TODO: Validar factor IVA
		if(cat.before(civa) && (iva == .11 || iva == .16)) {	
			return iva -.01;
		}
		if(!cat.before(civa) && (iva == .10 || iva == .15))
		{
			return iva +.01;
		}
		return iva;
	}
	
	
	
	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		CalculaMoratoriosForm forma = (CalculaMoratoriosForm) form;
		RegistroTiempos tiempo = new RegistroTiempos("COBRANZA_MORATORIOS","CONSULTAR");
		tiempo.start();
		
		ConsultaCobranzaEncabezadoMoratorioSqlFilter  filter =new ConsultaCobranzaEncabezadoMoratorioSqlFilter(forma.getIdOper());
		List <SqlConsultaEncabezadoMoratorios> lista = (List <SqlConsultaEncabezadoMoratorios>) filterService.findBySqlFilter(filter);
		if(!lista.isEmpty()){
			for (SqlConsultaEncabezadoMoratorios element : lista) {
				forma.setTxtIdContrato(element.getNumeroContrato());
				forma.setNumeroReferencia(element.getReferenciaUnica());
				forma.setTxtNombreCliente(element.getNombreCompleto());
				forma.setTxtPrescriptor(element.getPrescriptor());
				forma.setTxtProveedor(element.getProveedor());
				forma.setTxtMarca(element.getMarca());
				forma.setTxtModelo(element.getModelo());
				forma.setTxtAnio(element.getAnio().toString());
				forma.setTxtIncidencias((element.getNumeroIncidencias()==null?"0":element.getNumeroIncidencias().toString()));
				forma.setTxtPeorCartera(element.getPeorCartera().toString());
				forma.setTxtInsuluto(element.getInsoluto());
				forma.setTxtTasa(element.getTasaBase());
				forma.setTxtFechaVencimiento(element.getFechaVencimiento());
				forma.setTxtPlazo(element.getPlazo().toString());
				forma.setTxtStatus(element.getEstatus());
			}
		}
		
		moraManejador.cargaDatos(forma);
		tiempo.detener();
		tiempo.imprimir();
		request.setAttribute("frmMoras", forma);

	}
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}

	public MoratorioService getMoraManejador() {
		return moraManejador;
	}

	public void setMoraManejador(MoratorioService moraManejador) {
		this.moraManejador = moraManejador;
	}

	public void setCobrosMoratoriosManejador(
			CobrosMoratoriosService cobrosMoratoriosManejador) {
		this.cobrosMoratoriosManejador = cobrosMoratoriosManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setCobranzaConsultasManejador(
			CobranzaConsultasService cobranzaConsultasManejador) {
		this.cobranzaConsultasManejador = cobranzaConsultasManejador;
	}
	
	
}
