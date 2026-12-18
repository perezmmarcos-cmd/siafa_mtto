package finanmadrid.dominio.consultas;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.beans.consulta.SimuladorPagosBean;
import finanmadrid.beans.procesos.cobros.MoratorioBean;
import finanmadrid.comun.dominio.decora.AmortizaDeco;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.CobrosConstantes.TiposAplicacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.amortizador.AmortizadorManejador;
import finanmadrid.dominio.cobros.LiquidacionService;
import finanmadrid.dominio.procesos.cobros.MoratorioService;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.exceptions.CotizadorException;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.consulta.SimuladorPagosForm;
import finanmadrid.persistencia.DAO.VwMontoFinanciadoDAO;
import finanmadrid.persistencia.ext.dao.AmortizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.VwClientesProspectoExtDAO;
import finanmadrid.persistencia.ext.dao.VwProsVehiculoCotizacionExtDAO;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.FmatftMensualidadNivelada;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;

/**
 * 
 *
 */
public class SimuladorPagosManejador extends SiafaManejador implements SimuladorPagosService {
	
	
	private MoratorioService moraManejador;
	private LiquidacionService liquidacionManejador;
	private AmortizadorManejador amortizadorManejador;
	private SegurosService segurosManejador;
	private AmortizacionesExtDAO adao = new AmortizacionesExtDAO();
	
	public void verificaEsquema(SimuladorPagosForm form) throws FinanMadridException, ValidationException {

		validaFecha(form.getBean().getFecha());
		validaDatos(form.getBean());
		verificaEsquema(form.getBean());
		
		if (form.getBean() != null && form.getBean().getLiquida() != null) {
			form.setTxtLiquidacion("" + form.getBean().getLiquida());
		}
		if (form.getBean().getAmortiza() != null) {
			form.setTxtNuevoSaldo(form.getBean().getAmortiza().getMonFinan() + "");
			form.setTxtMensualidad(Parser.round(form.getBean().getAmortiza().getMensExt()) + "");
			form.setTxtPlazoSimu(form.getBean().getAmortiza().getPlazo() + "");
		}
	}
	
	
	public SimuladorPagosBean mkPrint(Long esq, Long idProsOper, Date fecha, Double pago)  throws FinanMadridException, ValidationException  {
		SimuladorPagosBean bean = mkSimula( idProsOper, fecha, (esq == null ? TiposAplicacion.NO_APLICA : TiposAplicacion.getTipo(esq)), pago);
		verificaEsquema(bean);
		
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
		
		bean.setImporteSeguroVidaDoceMeses(0.0);
		bean.setImporteSeguroAutoDoceMeses(0.0);
		bean.setTipoPoliza(prospectoOperaciones.getFmatfTCatTipoPoliza().getDescripcion());

		mkNAmortiza(bean);
		return bean;
	}
	
	public SimuladorPagosBean mkSimula(Long idProsOper, Date fecha, TiposAplicacion ta, Double pago) throws FinanMadridException{
		if(idProsOper == null) {
			return null;
		}
		SimuladorPagosBean bean = new SimuladorPagosBean();
		try {
			VwClientesProspectoExtDAO vwCliProsDAO = new VwClientesProspectoExtDAO();
			VwProsVehiculoCotizacionExtDAO pvcdao = new VwProsVehiculoCotizacionExtDAO();
			OperacionesExtDAO operDAO = new OperacionesExtDAO();
			VwMontoFinanciadoDAO vwMontoDAO = new VwMontoFinanciadoDAO();
			
			bean.setVwCliente(vwCliProsDAO.findById(idProsOper));
			bean.setFinancia(pvcdao.findByPOper(idProsOper));
			bean.setOperaciones(operDAO.findByIdProsOper(idProsOper));
			
			bean.setInsoluto(liquidacionManejador.obtenIsoluto(bean.getOperaciones()));
			bean.setImpagado(liquidacionManejador.obtenImpagados(bean.getOperaciones().getIdOper(),fecha));
			
			moraManejador.consultaImpagadosSimulador(bean, new MoratorioBean(),bean.getIdOpera());
					
			bean.setVwMonto(vwMontoDAO.findById(idProsOper));
			bean.setFecha(fecha == null ? new Date() : fecha);
			bean.setTipo(ta);
			bean.setPago(pago == null ? 0D : pago);
			bean.setFinContrato(adao.findFinContAct(bean.getIdOpera()));
			bean.setInitContrato(adao.findIniContAct(bean.getIdOpera()));
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al hacer simulacion");
		}
		return bean;
	}

	private void validaDatos(SimuladorPagosBean bean) throws FinanMadridException, ValidationException {
		switch(bean.getTipo()) {
			case NO_APLICA:
				throw new ValidationException("msgErr.simEsqu", false);
			case LIQ_TOTAL:
			case ORDINARIO: 
			case LIQ_SINIESTRO: 
			case LIQ_REFINAN:
				break;
			case RED_PLAZO_DIR: 					
			case RED_CUOTA_DIR: 
			case RED_PLAZO_ORD: 
			case RED_CUOTA_ORD: 
				if (bean.getPago() == null) {
					throw new ValidationException("msgErr.simPago", false);
				}
				break;
		}		
	}

	/**
	 * genera los saldos vencido (deuda) y no vencido (insoluto)
	 * @param bean
	 * @return Double[insoluto, deuda]
	 */
	private void calculaImporteTipo(SimuladorPagosBean bean) {
		bean.setPendiente(bean.getImpagado());
		bean.setNoVencido(bean.getInsoluto());
		bean.setSimula(new Date());
		
		Amortizaciones amortiza = amortizadorManejador.amortizaVigenteAt(bean.getOperaciones(), null, bean.getFecha());
		
		if(amortiza == null) {
			bean.setSimula(new Date());			
			return;
		}
		bean.setNoVencido(amortiza.getInsoluto());
		bean.setSimula(AmortizaDeco.getExige(amortiza));
		switch(bean.getTipo()) {
			case RED_PLAZO_ORD:
			case RED_CUOTA_ORD:
				bean.setNoVencido(bean.getNoVencido() - amortiza.getAmortizacion() + amortiza.getExtra());
				bean.setPendiente(bean.getPendiente() + amortiza.getAmortizacion() + amortiza.getExtra() + amortiza.getInteres() + amortiza.getIva());
				bean.getSimula().add(Calendar.MONTH, 1);
				break;
		}
	}

	/**
	 * objeto que genera el resto de la tabla despues del pago simulado
	 * @param simu
	 */
	@SuppressWarnings("unchecked")
	private void mkNAmortiza(SimuladorPagosBean simu) throws FinanMadridException, ValidationException {
		simu.setAmortiza(new AmortizadorBean());
		simu.getAmortiza().setIva(simu.getIva());
		simu.getAmortiza().setVaria(0);
		simu.getAmortiza().setTasa(simu.getTasa());
		simu.getAmortiza().setMonFinan(simu.getNoVencido() + simu.getPendiente() - simu.getPago());
		simu.getAmortiza().setPlazo(Parser.bmonths(simu.getSimula(), simu.getFinContrato()));

		
		amortizadorManejador.mkExtra(simu.getFinancia().getCotizaciones(), simu.getFecha(), simu.getAmortiza());
		amortizadorManejador.fitRange(simu.getAmortiza());
		switch(simu.getTipo())
		{
			case RED_CUOTA_DIR:
			case RED_CUOTA_ORD:
				try {
					
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", simu.getOperaciones().getProspectoOperaciones().getIdProsOper());
					VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",simu.getOperaciones().getProspectoOperaciones().getIdProsOper());
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ",simu.getOperaciones().getProspectoOperaciones().getIdProsOper());
					List<ResidenciaMovtosCotizacion> internoResidenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					List<ResidenciaMovtosCotizacion> externoResidenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 8 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

					simu.getAmortiza().setTipoPoliza(prospectoOperaciones.getFmatfTCatTipoPoliza().getDescripcion());
					simu.getAmortiza().setImporteSeguroAutoDoceMeses(vwProsAccesoriosFinanciados.getSeguroAuto());
					simu.getAmortiza().setImporteSeguroVidaDoceMeses(vwProsAccesoriosFinanciados.getSeguroVida());
					
					if(!externoResidenciaMovtosCotizacionList.isEmpty() ){
						simu.getAmortiza().setSeguroExternoActivo(true);
					}else{
						simu.getAmortiza().setSeguroExternoActivo(false);
					}
					
					if(prospectoOperaciones.getSeguroGratis() != null){
						if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
							simu.getAmortiza().setSeguroGratisActivo(true);
						}else{
							simu.getAmortiza().setSeguroGratisActivo(false);
						}
					}else{
						simu.getAmortiza().setSeguroGratisActivo(false);
					}
					
					
					if(!internoResidenciaMovtosCotizacionList.isEmpty()){
						simu.getAmortiza().setSeguroContadoActivo(true);
					}else{
						simu.getAmortiza().setSeguroContadoActivo(false);
					}
					
					
					if("ACTIVO".equals(segurosManejador.consultarApagarAnualNivelado())) {
						FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",simu.getOperaciones().getProspectoOperaciones().getIdProsOper());
						if(fmatftMensualidadNivelada != null) {
							if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
								simu.getAmortiza().setImporteSeguroAutoDoceMesesSubsecuente(fmatftMensualidadNivelada.getMontoSubsecuentes());
							}
						}
					}
					amortizadorManejador.genMensualExtra
					(simu.getAmortiza(), false,((simu.getFinancia().getCotizaciones().getPlazoCarencia()==null?0:simu.getFinancia().getCotizaciones().getPlazoCarencia().intValue()))
							,0.0+0.0);
				} catch(CotizadorException e) {
					e.printStackTrace();
					throw new FinanMadridException("exceptionCotiza");
//					catalogaSiafaErrorParam(e, "exceptionCotiza", e.getMessage());
				}
				break;
			default:
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", simu.getOperaciones().getProspectoOperaciones().getIdProsOper());
				VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",simu.getOperaciones().getProspectoOperaciones().getIdProsOper());
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ",simu.getOperaciones().getProspectoOperaciones().getIdProsOper());
				List<ResidenciaMovtosCotizacion> internoResidenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				List<ResidenciaMovtosCotizacion> externoResidenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 8 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

				simu.getAmortiza().setTipoPoliza(prospectoOperaciones.getFmatfTCatTipoPoliza().getDescripcion());
				simu.getAmortiza().setImporteSeguroAutoDoceMeses(vwProsAccesoriosFinanciados.getSeguroAuto());
				simu.getAmortiza().setImporteSeguroVidaDoceMeses(vwProsAccesoriosFinanciados.getSeguroVida());
				
				if(!externoResidenciaMovtosCotizacionList.isEmpty() ){
					simu.getAmortiza().setSeguroExternoActivo(true);
				}else{
					simu.getAmortiza().setSeguroExternoActivo(false);
				}
				
				if(prospectoOperaciones.getSeguroGratis() != null){
					if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
						simu.getAmortiza().setSeguroGratisActivo(true);
					}else{
						simu.getAmortiza().setSeguroGratisActivo(false);
					}
				}else{
					simu.getAmortiza().setSeguroGratisActivo(false);
				}
				
				
				if(!internoResidenciaMovtosCotizacionList.isEmpty()){
					simu.getAmortiza().setSeguroContadoActivo(true);
				}else{
					simu.getAmortiza().setSeguroContadoActivo(false);
				}
				
				if("ACTIVO".equals(segurosManejador.consultarApagarAnualNivelado())) {
					FmatftMensualidadNivelada fmatftMensualidadNivelada = (FmatftMensualidadNivelada) findUniqueByProperties(FmatftMensualidadNivelada.class, "prospectoOperaciones.idProsOper = ? ",simu.getOperaciones().getProspectoOperaciones().getIdProsOper());
						if(fmatftMensualidadNivelada != null) {
							if(fmatftMensualidadNivelada.getMontoSubsecuentes() != null) {
								simu.getAmortiza().setImporteSeguroAutoDoceMesesSubsecuente(fmatftMensualidadNivelada.getMontoSubsecuentes());
							}
						 }
				}
				
				simu.getAmortiza().setMensExt(simu.getOperaciones().getMensualidad());//bean.getVwVehiculo().getCotizaciones().getMensualidad());
				break;
		}
		amortizadorManejador.mkAmortiza(simu.getAmortiza());
		simu.getAmortiza().setPlazo(simu.obtenPlazo());
	}

	private void regeneraTabla(SimuladorPagosBean bean) throws FinanMadridException, ValidationException {
		calculaImporteTipo(bean);
		if ( bean.getPago() - bean.getPendiente() < 0 ) {
			throw new ValidationException("msgErr.simLiqu", false);
//			catalogaError(new FinanMadridException(), "msgErr.simLiqu");
//			return;
		}
		mkNAmortiza(bean);
	}

	/**
	 * 
	 * @param bean
	 * @throws FinanMadridException
	 */
	private void verificaEsquema(SimuladorPagosBean bean) throws FinanMadridException, ValidationException  {
		switch (bean.getTipo()) {
		case LIQ_TOTAL:
			bean.setLiquida(liquidacionManejador.calculaLiquidacion(bean.getOperaciones(), bean.getFecha()));
			return;
		case RED_PLAZO_DIR:
		case RED_CUOTA_DIR:
		case RED_PLAZO_ORD:
		case RED_CUOTA_ORD:
			regeneraTabla(bean);
			return;
		case ORDINARIO:
		case LIQ_SINIESTRO:
		case LIQ_REFINAN:
		default:
			return;
		}
	}

	/**
	 * 
	 * @param bean
	 * @return
	 */
	private void validaFecha(Date fecha) throws FinanMadridException, ValidationException{
		try {
			if(fecha == null) {
				throw new ValidationException("msgErr.date", false);
			}
			
			Calendar fechaIni = Calendar.getInstance();
			fechaIni.set(Calendar.HOUR_OF_DAY, 0);
			fechaIni.set(Calendar.MINUTE, 0);
			fechaIni.set(Calendar.SECOND, 0);
			fechaIni.set(Calendar.MILLISECOND, 0);
			
			Calendar fechaFin = Calendar.getInstance();
			fechaFin.set(Calendar.DATE, 1);
			fechaFin.add(Calendar.MONTH, +1);
			fechaFin.set(Calendar.HOUR_OF_DAY, 0);
			fechaFin.set(Calendar.MINUTE, 0);
			fechaFin.set(Calendar.SECOND, 0);
			fechaFin.set(Calendar.MILLISECOND, 0);
			
			Calendar fechaCalculo = Calendar.getInstance();
			fechaCalculo.setTime(fecha);
			
			if (fechaIni.getTimeInMillis() <= fechaCalculo.getTimeInMillis() &&  fechaCalculo.getTimeInMillis() < fechaFin.getTimeInMillis()) {
			} else {
				throw new ValidationException("msgErr.date", false);
			}
		} catch (ValidationException v) {
			throw v;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al validar fecha");
		}
	}
	

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}


	public void setLiquidacionManejador(LiquidacionService liquidacionManejador) {
		this.liquidacionManejador = liquidacionManejador;
	}


	public void setAmortizadorManejador(AmortizadorManejador amortizadorManejador) {
		this.amortizadorManejador = amortizadorManejador;
	}


	public void setMoraManejador(MoratorioService moraManejador) {
		this.moraManejador = moraManejador;
	}	

}
