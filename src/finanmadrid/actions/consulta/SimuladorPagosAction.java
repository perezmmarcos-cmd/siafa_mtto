package finanmadrid.actions.consulta;

import hildebrando.framework.logging.Logger;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.consulta.SimuladorPagosBean;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.CobrosConstantes.TiposAplicacion;
import finanmadrid.dominio.amortizador.AmortizacionService;
import finanmadrid.dominio.consultas.SimuladorPagosManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.SimuladorPagosForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

public class SimuladorPagosAction extends SiafaBaseAction {
	
	
	private SimuladorPagosManejador simuladorPagosManejador;
	private AmortizacionService amortizacionManejador;
	
	
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		SimuladorPagosForm forma = (SimuladorPagosForm) baseForm;
		
		if (Parser.isCad((String)request.getParameter("idProsOper"))) {
			forma.setIdProsOper((String)request.getParameter("idProsOper"));
		}
		cargarDatos(forma);
		
	}
	
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		SimuladorPagosForm forma = (SimuladorPagosForm) form;		
		
		
		if (forma.getOp() != null) {
			Logger.log(Logger.INFO, getClass().getName() + " usr: " + forma.getUsr() + " op: " + forma.getOp());
			if (forma.getOp().equals("muestraImpagados")){
				validaMuestraTabla(forma);
			} else if(forma.getOp().equals("calcula")){
				simuladorPagosManejador.verificaEsquema(forma);
			} else if(forma.getOp().equals("verificaEsquema")){
				validaTipoEsquema(forma);
			} else if(forma.getOp().equals("limpia")){
				limpia(forma);
			}
		}
		
		
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		SimuladorPagosForm forma = (SimuladorPagosForm) baseForm;
		cargaCombo(forma);
		
		Double pendienteComisionInteres =0.0; 
		Double pendienteComisionIva =0.0;
		Operaciones operaciones = 
			(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
			(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", operaciones.getProspectoOperaciones().getIdProsOper());
		Cotizaciones cotizaciones = 
			(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

		Double totalComisionCobrada = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("comision"), "operaciones.idOper = ? ", operaciones.getIdOper());
		Double totalComisionCobradaIva = (Double) siafaManejador.findUniqueByProperties(FmatfTSaldoComisionInteres.class, UniqueOperation.sum("iva_comision"), "operaciones.idOper = ? ", operaciones.getIdOper());
		
		pendienteComisionInteres = (cotizaciones.getComisionInteresTotal()==null?0.0:cotizaciones.getComisionInteresTotal()) - (totalComisionCobrada==null?0.0:totalComisionCobrada);
		pendienteComisionIva = (cotizaciones.getComisionIvaTotal()==null?0.0:cotizaciones.getComisionIvaTotal()) - (totalComisionCobradaIva==null?0.0:totalComisionCobradaIva);
		
		forma.setPendienteComisionInteres((pendienteComisionInteres==null?0.0:pendienteComisionInteres));
		forma.setPendienteComisionIva((pendienteComisionIva==null?0.0:pendienteComisionIva));
		forma.setCobradoComisionInteres((totalComisionCobrada==null?0.0:totalComisionCobrada));
		forma.setCobradoComisionIva((totalComisionCobradaIva==null?0.0:totalComisionCobradaIva));
		forma.setOrigenComisionInteres((cotizaciones.getComisionInteresTotal()==null?0.0:cotizaciones.getComisionInteresTotal()));
		forma.setOrigenComisionIva((cotizaciones.getComisionIvaTotal()==null?0.0:cotizaciones.getComisionIvaTotal()));
		
		List<FmatfTBitComisionInteres> consultalist = (List<FmatfTBitComisionInteres>) 
		siafaManejador.findByProperties(FmatfTBitComisionInteres.class, "prospectoOperaciones.idProsOper = ? ",new Long(forma.getIdProsOper()));
		for (FmatfTBitComisionInteres element : consultalist) {
			forma.setComisionInteresParcial(element.getComision());
			forma.setComisionIvaParcial(element.getIva_comision());
			break;
		}
		
		request.setAttribute("lstImpagados", forma.getBean().getImpas());
		request.setAttribute("frmSmlPagos",forma);
	}

	

	private void cargaCombo(Object obj) {
		SimuladorPagosForm forma = (SimuladorPagosForm) obj;
		CatalogosManejador catalogos = new CatalogosManejador();
		forma.setLstEsquemas(catalogos.lstTiposAplicacionbyProperty("idTipoAplicacionCobro", this.lstIdTipo()));
	}
	
	private List<Long> lstIdTipo() //aplicaciones no liquida
	{
		String[] idsTipos = "1,2,3,11,12,4".split(",");
		List<Long> tipos = new ArrayList<Long>();
		for (int i = 0; i < idsTipos.length; i++) {
			tipos.add(new Long(idsTipos[i]));
		}
		return tipos;
	}
	
	private void fillForm(Object obj, SimuladorPagosBean bean) {
		SimuladorPagosForm form = (SimuladorPagosForm) obj;
		if (bean == null)
			return;
		try {
			form.setTxtCliente(Decora.getFullName(bean.getVwCliente()));
			form.setTxtContrato(bean.getOperaciones().getNumeroContrato());
			if (bean.getFinancia() != null) {
				if (bean.getFinancia().getCotizaciones() != null) {
					form.setTxtPlazo(bean.getFinancia().getCotizaciones().getPlazo() + "");
				}
			}

			form.setTxtImpagados(bean.getImpagado() + "");
			form.setTxtSaldo(bean.getInsoluto() + "");
			form.setTxtNuevoSaldo(bean.getInsoluto() + "");
			Double mensualidad = amortizacionManejador.obtenerMensualidadActual(bean.getOperaciones().getIdOper());
			form.setTxtMensualidadAntes(mensualidad.toString());
			form.setTxtMonto(bean.getVwMonto().getMonto() + "");

			form.setTxtMensualidad(mensualidad.toString());
			form.setTxtPlazoNow(Parser.bmonths(bean.getInitContrato(), bean.getFinContrato()) + "");
			form.setTxtPlazoSimu("");
		} catch (Exception e) {
//			catalogaSiafaErrorParam(e);
		}
	}
	
	public void cargarDatos(Object obj) throws FinanMadridException {
		SimuladorPagosForm form = (SimuladorPagosForm) obj;
		Long esq = Parser.mkLong(form.getCboEsquema());
		if(form.getTxtPago() == null || form.getTxtPago().equals("NaN"))
		{
			form.setTxtPago("0");
		}
		form.setBean(simuladorPagosManejador.mkSimula(
			Parser.mkLong(form.getIdProsOper()), 
			Parser.mkDate(form.getTxtFecha()), 
			(esq == null ? TiposAplicacion.NO_APLICA : TiposAplicacion.getTipo(esq)),
			Parser.mkDouble(form.getTxtPago())));
		fillForm(obj, form.getBean());
	}
	
	public void limpia(Object obj) throws FinanMadridException {
		cargarDatos(obj);
		limpiar(obj);
	}
	
	public void limpiar(Object obj) 
	{
		SimuladorPagosForm forma = (SimuladorPagosForm) obj;
		forma.setCboEsquema("");
		forma.setTxtFecha("");
		forma.setMuestraAnticipo("");
		forma.setTxtPlazoSimu("");
		forma.setTxtPago("0");
		forma.setTxtMensualidad("0");
	}
	
	
	public void validaTipoEsquema(Object obj) throws FinanMadridException {
		SimuladorPagosForm forma = (SimuladorPagosForm) obj;
		cargarDatos(obj);
		forma.setMuestraAnticipo("S");
		if (!Parser.isCad(forma.getCboEsquema()) || forma.getCboEsquema().equals("4") || forma.getCboEsquema().equals("1")) 
		{
			forma.setMuestraAnticipo("N");
		} 
			
	}

	public void validaMuestraTabla(Object obj) throws FinanMadridException {
		SimuladorPagosForm forma = (SimuladorPagosForm) obj;
		if (forma.getMuestraImpagados().equals("N"))
			forma.setMuestraImpagados("S");
		else
			forma.setMuestraImpagados("N");
		cargarDatos(obj);
	}

	public void setSimuladorPagosManejador(SimuladorPagosManejador simuladorPagosManejador) {
		this.simuladorPagosManejador = simuladorPagosManejador;
	}

	public void setAmortizacionManejador(AmortizacionService amortizacionManejador) {
		this.amortizacionManejador = amortizacionManejador;
	}
	
}
