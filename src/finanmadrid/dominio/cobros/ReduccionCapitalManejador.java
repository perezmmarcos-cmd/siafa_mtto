package finanmadrid.dominio.cobros;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.CobrosConstantes.AccesoriosAmortizacion;
import finanmadrid.constantes.CobrosConstantes.TipoAmortizacionDetalle;
import finanmadrid.constantes.CobrosConstantes.TiposAplicacion;
import finanmadrid.constantes.ConstantesContable.DireccionContable;
import finanmadrid.constantes.ConstantesContable.Transaccion;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.amortizador.ConsultasAmortizacionesService;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.apertura.cotizador.CotizacionesService;
import finanmadrid.dominio.contabilidad.ContabilidadUtil;
import finanmadrid.dominio.operaciones.AccesoriosFinanService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.amortizaciones.SaldosAccesoriosFinanNiveladosSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.CobrosAmortizacionId;
import finanmadrid.persistencia.pojo.Contabilidad;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SqlDatosOperacion;
import finanmadrid.persistencia.pojo.amortizacion.SqlPlazos;
import finanmadrid.persistencia.pojo.amortizacion.SqlRecibo;
import finanmadrid.persistencia.pojo.amortizacion.SqlSaldosVidaAutoCapital;
import finanmadrid.persistencia.pojo.cobros.FmatfTCobroAmortizaDetalle;
import finanmadrid.persistencia.pojo.cobros.SqlCobros;

/**
 * 
 * @author AMARROQUIN 
 * 
 */
public class ReduccionCapitalManejador extends CobrosManejador implements ReduccionCapitalService {
	private static Log log = LogFactory.getLog(ReduccionCapitalManejador.class);
	
	
	private AccesoriosFinanService accesoriosFinanManejador;  
	private ImpuestosService impuestosManejador;
	private CotizacionesService cotizacionesManejador;
	private ConsultasAmortizacionesService consultasAmortizacionesManejador;
	private AmortizacionDetalleService amortizacionDetalleManejador;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.ReduccionCapitalService#guardarCobroReduccionCapital(finanmadrid.persistencia.pojo.Operaciones, finanmadrid.persistencia.pojo.DetCobros, finanmadrid.constantes.CobrosConstantes.TiposAplicacion, java.math.BigDecimal, java.lang.Integer, finanmadrid.persistencia.pojo.Contabilidad)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public BigDecimal guardarCobroReduccionCapital(Long idOper,Long idTipoSeguro,Long primerReciboApagar, Long cveEstatusOperativo, Long idEstatusCartera, DetCobros detCobro, TiposAplicacion tiposAplicacion, BigDecimal importePago, Integer numAdelantos, Contabilidad contabilidad, CatUsuarios usuario) throws FinanMadridException, ValidationException {
		log.debug("Generando cobro para reducción de capital...");
		try {

			if(!tiposAplicacion.isAdelantados()) {
				numAdelantos--;
			}
				
			List<SqlRecibo> reciosNoExigibleList = consultasAmortizacionesManejador.consultarNoExigibles(idOper, detCobro.getCobros().getFechaCobro(), numAdelantos +1);

			if (!reciosNoExigibleList.isEmpty()) {
				
				//Inicializar datos de entrada					
				SqlRecibo reciboPivote = reciosNoExigibleList.get(0);
				Long numReciboPivote = reciboPivote.getNumeroRecibo();
				
				validarDevengados(reciboPivote.getFechaFin());
				validarIncrementosPosteriores(idOper, numReciboPivote);
								
				Date fechaInicio = reciboPivote.getFechaInicio();
				Double mensualidad = reciboPivote.getMensualidad();
				Double comision = 0.0;
				Operaciones operaciones = 
				(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", idOper);
				List<FmatfTBitComisionInteres> fmatfTBitComisionInteresLista = (List<FmatfTBitComisionInteres>) 
				findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? order by recibo asc  ",operaciones.getProspectoOperaciones().getIdProsOper());
				if(!fmatfTBitComisionInteresLista.isEmpty()){
					for (FmatfTBitComisionInteres element : fmatfTBitComisionInteresLista) {
						if(!SiafaConstantes.ACTIVO.equals(element.getPagoCapitalActivo())){
							comision = Parser.round2(element.getComision()+element.getIva_comision());
							break;
						}
					}
				 }
				
				Double tasaIva = impuestosManejador.obtenerIvaAcreditable(idOper, detCobro.getCobros().getFechaCobro());
				Double tasaInteres = cotizacionesManejador.consultaTasaBaseInteres(idOper)/100;
				SqlPlazos plazos = consultasAmortizacionesManejador.consultarPlazos(idOper,fechaInicio);
			
				SqlDatosOperacion datosOperacion = accesoriosFinanManejador.consultarSaldosAccesoriosFinanciados(idOper, numReciboPivote);
				datosOperacion.setTasaIva(tasaIva);
				datosOperacion.setTasaInteres(tasaInteres);
				datosOperacion.setMensualidad(mensualidad);
				datosOperacion.setPlazo(plazos.getPlazoRemanente());
				datosOperacion.setComisionInteresIva(comision);
				
//				importePago = this.guardarTablaAmortizacion(operacion, datosOperacion, tiposAplicacion, detCobro, importePago, numReciboPivote, fechaInicio, contabilidad, usuario);
				importePago = this.guardarTablaAmortizacion(idOper, cveEstatusOperativo, idEstatusCartera, datosOperacion, tiposAplicacion, detCobro, importePago, numReciboPivote, fechaInicio, contabilidad, usuario);
			}
			return importePago;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "al generar cobro para reducción de capital.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.cobros.ReduccionCapitalService#construirTablaAmortizacion(finanmadrid.persistencia.pojo.Operaciones, finanmadrid.persistencia.pojo.SqlDatosOperacion, finanmadrid.constantes.CobrosConstantes.TiposAplicacion, finanmadrid.persistencia.pojo.DetCobros, java.math.BigDecimal, java.lang.Long, java.util.Date, finanmadrid.persistencia.pojo.Contabilidad, finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	//@SuppressWarnings("unchecked")
	@Override
	public BigDecimal guardarTablaAmortizacion(Long idOper, Long cveEstatusOperativo, Long idEstatusCartera, SqlDatosOperacion datosOperacion, TiposAplicacion tiposAplicacion, DetCobros detCobro, BigDecimal importePago, Long numReciboPivote, Date fechaInicio, Contabilidad contabilidad, CatUsuarios usuario) throws FinanMadridException, ValidationException {
		try {
			Long numeroRecibo = numReciboPivote + 1;
			
			Double saldoAutoCapitalTotal = 0.0;
			Double saldoVidaCapitalTotal = 0.0;
			
			Operaciones operaciones =  (Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ? ", datosOperacion.getIdOper());
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
			
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
			
				SaldosAccesoriosFinanNiveladosSqlFilter  filter =new SaldosAccesoriosFinanNiveladosSqlFilter(idOper, numReciboPivote);
				@SuppressWarnings("unchecked")
				List <SqlSaldosVidaAutoCapital> datosAutoVidaCapitalSumadoList = (List <SqlSaldosVidaAutoCapital>) filterService.findBySqlFilter(filter);
				
				if(!datosAutoVidaCapitalSumadoList.isEmpty()) {
					for (SqlSaldosVidaAutoCapital element : datosAutoVidaCapitalSumadoList) {
						saldoAutoCapitalTotal = (element.getSaldoCapitalAuto()==null?0.0:element.getSaldoCapitalAuto());
						saldoVidaCapitalTotal = (element.getSaldoCapitalVida()==null?0.0:element.getSaldoCapitalVida());
								
					}
				}
			}
			
			amortizacionDetalleManejador.eliminarTablaDesde(idOper, numReciboPivote);
						
//			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",operaciones.getProspectoOperaciones().getIdProsOper());
//			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
//			}
			
			//Guarda entrega a capital y reduce el saldo en datos operacion
			Amortizaciones recibo = amortizacionDetalleManejador.guardarReciboReduccionCapital(datosOperacion, numReciboPivote, detCobro.getCobros().getFechaCobro(), importePago,TipoAmortizacionDetalle.NORMAL_TABLA.getId(),saldoAutoCapitalTotal,saldoVidaCapitalTotal);
			
			CobrosAmortizacion cobrosAmortizacion = new CobrosAmortizacion(new CobrosAmortizacionId(detCobro, recibo));
			SqlCobros cobroSeparado = new SqlCobros(cobrosAmortizacion.getIdOper(), cobrosAmortizacion.getNumeroRecibo(), cobrosAmortizacion.getId().getDetCobros().getIdDetCobro(), cobrosAmortizacion.getId().getDetCobros().getCobros().getCatBancos().getIdBanco());
			importePago = guardarCobroReduccion(importePago, cobrosAmortizacion, cobroSeparado);
			
			Transaccion transaccion = ContabilidadUtil.obtenerTransaccion(cveEstatusOperativo, idEstatusCartera, cobrosAmortizacion.getId().getAmortizaciones().getFechaFin(), detCobro.getCobros().getFechaCobro());
			
			generarProvisionInteres(contabilidad, transaccion, cobroSeparado.getIdOper(), cobroSeparado.getNumeroRecibo(), cobroSeparado.getIdDetCobro());
			contabilidadManejador.ejecutarGeneradorContabilidad(contabilidad,cobroSeparado, DireccionContable.ORDINARIO,transaccion.getId());
			
			if (TiposAplicacion.ORDINARIO.equals(tiposAplicacion) || TiposAplicacion.RED_PLAZO_ORD.equals(tiposAplicacion) || TiposAplicacion.RED_PLAZO_DIR.equals(tiposAplicacion)) {
				Double mensualidad = datosOperacion.getMensualidad();
				if(numReciboPivote == 1) {
					Operaciones operacion = (Operaciones) findById(idOper, Operaciones.class);
					mensualidad = operacion.getMensualidad() -datosOperacion.getComisionInteresIva();
				}
				
				amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, numeroRecibo, fechaInicio, mensualidad);
				
			} else if (TiposAplicacion.RED_CUOTA_ORD.equals(tiposAplicacion) || TiposAplicacion.RED_CUOTA_DIR.equals(tiposAplicacion)) {
				
				if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
					amortizacionDetalleManejador.guardarTablasAmortizacionCuotaNivelada(datosOperacion, numeroRecibo, fechaInicio, datosOperacion.getPlazo(),false);
				}else {
					amortizacionDetalleManejador.guardarTablasAmortizacion(datosOperacion, numeroRecibo, fechaInicio, datosOperacion.getPlazo(),false);
				}
	
			}
			return importePago;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			log.error("Error al construir tabla de amortizaion", e);
			throw new FinanMadridException(e, "error.general", "al generar cobro para reducción de capital.");
		}
		
	}
	
	
	/**
	 * 
	 * @param importePago
	 * @param cobrosAmortizacion
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private BigDecimal guardarCobroReduccion(BigDecimal importePago, CobrosAmortizacion cobrosAmortizacion, SqlCobros cobroSeparado) throws FinanMadridException {
		log.debug("Generando detalle de cobro reducción...");
		try {						
			
			Double importePagoD = importePago.doubleValue();
			
			Long idOper = cobrosAmortizacion.getIdOper();
			Long numeroRecibo = cobrosAmortizacion.getNumeroRecibo();
			Long idDetCobro = cobrosAmortizacion.getId().getDetCobros().getIdDetCobro();
			
			guardar(cobrosAmortizacion);
			Double pagoCapitalTotal = 0.0;
			Double pagoComisionAperturaTotal = 0.0;
			Double pagoIvaComisionAperturaTotal = 0.0;
			
			List<FmatfTAmortizacionesDetalle> amortizacionDetalleList = (List<FmatfTAmortizacionesDetalle>) findByProperties(FmatfTAmortizacionesDetalle.class, "id.idOper = ? and id.numeroRecibo = ? ", idOper, numeroRecibo);
			
			for (FmatfTAmortizacionesDetalle amortizacionDetalle : amortizacionDetalleList) {
				
				FmatfTCobroAmortizaDetalle cobroDetalle = new FmatfTCobroAmortizaDetalle(idOper, numeroRecibo, amortizacionDetalle.getId().getIdAccesorio(), idDetCobro);
				
				Double pagoCapital = CobrosUtil.calcularImporteAPagar(amortizacionDetalle.getCapital(), importePago.doubleValue());
				cobroDetalle.setCapital(pagoCapital);
				
				if (AccesoriosAmortizacion.COMISION_APERTURA.getId().equals(amortizacionDetalle.getId().getIdAccesorio())) {
					pagoComisionAperturaTotal += pagoCapital;
				} else if (AccesoriosAmortizacion.IVA_COMISION_APERTURA.getId().equals(amortizacionDetalle.getId().getIdAccesorio())) {
					pagoIvaComisionAperturaTotal += pagoCapital;
				} else {
					pagoCapitalTotal += pagoCapital;
				}
				
				cobroDetalle.setInteres(0.0);
				cobroDetalle.setIva(0.0);
				
				importePagoD -= pagoCapital;		
				
				insertar(cobroDetalle);
				
			}
			
			cobrosAmortizacion.setAmortizacion(pagoCapitalTotal + pagoComisionAperturaTotal + pagoIvaComisionAperturaTotal);
			cobrosAmortizacion.setInteres(0.0);
			cobrosAmortizacion.setIva(0.0);
			
			cobroSeparado.setAmortizacion(pagoCapitalTotal);
			cobroSeparado.setComisionApertura(pagoComisionAperturaTotal);
			cobroSeparado.setIvaComisionApertura(pagoIvaComisionAperturaTotal);
			cobroSeparado.setInteres(0.0);
			cobroSeparado.setIva(0.0);
			
			insertar(cobrosAmortizacion);
			
			return new BigDecimal(importePagoD);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al generar detalle de cobro reducción");
		}
	}

	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setCotizacionesManejador(CotizacionesService cotizacionesManejador) {
		this.cotizacionesManejador = cotizacionesManejador;
	}

	public void setConsultasAmortizacionesManejador(ConsultasAmortizacionesService consultasAmortizacionesManejador) {
		this.consultasAmortizacionesManejador = consultasAmortizacionesManejador;
	}

	public void setAmortizacionDetalleManejador(AmortizacionDetalleService amortizacionDetalleManejador) {
		this.amortizacionDetalleManejador = amortizacionDetalleManejador;
	}

	public void setAccesoriosFinanManejador(AccesoriosFinanService accesoriosFinanManejador) {
		this.accesoriosFinanManejador = accesoriosFinanManejador;
	}
	
}
