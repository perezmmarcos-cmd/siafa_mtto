package finanmadrid.dominio.activacion;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.beans.activacion.DocumentPdfBean;
import finanmadrid.beans.apertura.cotizador.AccesorioFinanciableBean;
import finanmadrid.beans.operaciones.OperaStsParams;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoCartera;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.amortizador.detalle.AmortizacionDetalleService;
import finanmadrid.dominio.apertura.cotizador.CotizadorManejador;
import finanmadrid.dominio.cat.Cat2015Service;
import finanmadrid.dominio.consultas.ConsultaDetalleOperacionService;
import finanmadrid.dominio.consultas.ReferenciaPagosSTPService;
import finanmadrid.dominio.seguros.ConstantesSeguros.Aseguradoras;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.servicios.ServiciosManejador;
import finanmadrid.exceptions.CotizadorException;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.forms.activacion.SegRepreForm;
import finanmadrid.forms.apertura.cotizador.CotizadorForm;
import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.enums.TipoPersonaFisica;
import finanmadrid.persistencia.ext.dao.CotizacionesExtDAO;
import finanmadrid.persistencia.ext.dao.OperacionesExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoOperacionesExtDAO;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTCatControlExpediente;
import finanmadrid.persistencia.pojo.FmatfTCatTiposCartera;
import finanmadrid.persistencia.pojo.FmatfTPpa;
import finanmadrid.persistencia.pojo.FmatfTRefPolizas;
import finanmadrid.persistencia.pojo.FmatfTRefPolizasId;
import finanmadrid.persistencia.pojo.FmatftBitacoraIva;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlDatosCotizacion;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMenuActiva;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.cobros.referencia.FmatfTReferenciasPagosStp;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoras;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import hildebrando.framework.util.FechaUtil;
import hildebrando.framework.util.FormatNumber;

public class ImpresionManejador extends BaseActivacionManejador implements ImpresionService {
	private Long sts[] = { OperaStsParams.IMPRESO, OperaStsParams.APROBADO };
	
	private CotizadorManejador cotizadorManejador  = new CotizadorManejador();
	private Cat2015Service cat2015Manejador;
	private ActivacionesService activacionesManejador;
	private AmortizacionDetalleService amortizacionDetalleManejador;
	private ConsultaDetalleOperacionService consultaDetalleOperacionManejador;
	private ReferenciaPagosSTPService referenciaPagosSTPManejador;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.activacion.ImpresionService#validate(finanmadrid.
	 * forms.activacion.SegRepreForm)
	 */
	public void validate(SegRepreForm bean) {
		if (bean == null) {
			catalogaSiafaErrorParam(new FinanMadridException());
			return;
		}
		Operaciones oper = odao.findByIdProsOper(Parser.mkLong(bean.getIdProsOper()));
		if (oper == null) {
			catalogaSiafaErrorParam(new FinanMadridException());
			return;
		}
		if (oper.getProspectoOperaciones().getCatStatusOperacion().getCveStatus().intValue() == OperaStsParams.IMPRESO.intValue()) {
			catalogaSiafaMsgParam("msg.save");
			bean.setIdOper(oper.getIdOper() + "");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ImpresionService#validarEstatus(java.lang.Long)
	 */
	@Override
	public void validarEstatus(Long idProsOper) throws FinanMadridException, ValidationException {
		try {
			
			Long cveStatus = (Long) findUniqueByProperty(UniqueOperation.min("catStatusOperacion.cveStatus"), "idProsOper", idProsOper, ProspectoOperaciones.class);
			
			if(cveStatus == null || !EstatusOperacion.APROBADO.getClave().equals(cveStatus)) {
				throw new ValidationException("error.validacion","Para generar contrato la solicitud debe estar en estatus "+EstatusOperacion.APROBADO.name());
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {	
			throw new FinanMadridException(e,"error.general","al validar estatus de solicición en impresión de contrato");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ImpresionService#validarRangoFechaFirma(java.util.Date)
	 */
	@Override
	public void validarRangoFechaFirma(Date date) throws ValidationException, FinanMadridException {
		try {
			if(date == null) {
				throw new ValidationException("error.validacion", "Se debe ingresar fecha firma");
			}
			
			Integer paramInferior = ParametrosSistema.obtenerValorInt(IndiceParametros.FECHA_FIRMA_LIMITE_INFERIOR);
			if(paramInferior == null) {
				throw new ValidationException("error.validacion", "Parametro limite inferior fecha firma no deifnido");
			}

			Integer paramSuperior = ParametrosSistema.obtenerValorInt(IndiceParametros.FECHA_FIRMA_LIMITE_SUPERIOR);
			if(paramSuperior == null) {
				throw new ValidationException("error.validacion", "Parametro limite superior fecha firma no deifnido");
			}
			
			
			Calendar iCal = Calendar.getInstance(); iCal.add(Calendar.DAY_OF_MONTH, -1 + paramInferior);
			Calendar fCal = Calendar.getInstance(); fCal.add(Calendar.DAY_OF_MONTH, paramSuperior);
			
			if(!date.after(iCal.getTime())) {
				//throw new ValidationException("error.validacion", "Fecha firma fuera del rango permitido, no puede ser anterior al "+Parser.mkSFDate(iCal.getTime(),"dd/MM/yyyy"));
			}
			
			if(!date.before(fCal.getTime())) {
				//throw new ValidationException("error.validacion", "Fecha firma fuera del rango permitido, no pueder posterior al "+Parser.mkSFDate(fCal.getTime(),"dd/MM/yyyy"));
			}

		} catch (ValidationException e) {
				throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al validar rango permitido en fecha firma");
		}

	}
	 
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.ImpresionService#validarRangoFechaFirmaImpresion(java.util.Date)
	 */
	@Override
	public String validarRangoFechaFirmaImpresion(Date date) throws FinanMadridException {
		String regresaValidacion = "";
		try {
			if(date == null) {
				regresaValidacion = "Se debe ingresar fecha firma";
			}
			
			Integer paramInferior = ParametrosSistema.obtenerValorInt(IndiceParametros.FECHA_FIRMA_LIMITE_INFERIOR);
			if(paramInferior == null) {
				regresaValidacion = "Parametro limite inferior fecha firma no deifnido";
			}

			Integer paramSuperior = ParametrosSistema.obtenerValorInt(IndiceParametros.FECHA_FIRMA_LIMITE_SUPERIOR);
			if(paramSuperior == null) {
				regresaValidacion = "Parametro limite superior fecha firma no deifnido";
			}
			
			Calendar iCal = Calendar.getInstance(); iCal.add(Calendar.DAY_OF_MONTH, -1 + paramInferior);
			Calendar fCal = Calendar.getInstance(); fCal.add(Calendar.DAY_OF_MONTH, paramSuperior);
			
			if(!date.after(iCal.getTime())) {
				regresaValidacion = "Fecha firma fuera del rango permitido, no puede ser anterior al "+Parser.mkSFDate(iCal.getTime(),"dd/MM/yyyy");
			}
			
			if(!date.before(fCal.getTime())) {
				regresaValidacion = "Fecha firma fuera del rango permitido, no puede ser posterior al "+Parser.mkSFDate(fCal.getTime(),"dd/MM/yyyy");
			}
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.SWITCH_FECHA_FIRMA_IMPRESION);
			if(!"ACTIVO".equals(catParametros.getValor())){
				regresaValidacion =  "";
			}
	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "al validar rango permitido en fecha firma validarRangoFechaFirmaImpresion");
		}
		return regresaValidacion;

	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.activacion.BaseActivacionManejador#center(finanmadrid.forms.activacion.ActivacionForm)
	 */
	@SuppressWarnings("unchecked")
	public void center(ActivacionForm bean) throws Exception {
		
		try {
			if (bean.getOp() != null) {
				
				
				
				// SETEAR  TIPO CARTERA, CONTROL EXPEDIENTE, POLIZA Y ASEGURADORA DE AUTO
				Long tipoCartera = obtenerTipoCartera(new Long(bean.getIdProsOper()));
				
				bean.getOper().getOperDB().setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(tipoCartera));
				bean.getOper().getOperDB().setFmatfTCatControlExpediente(new FmatfTCatControlExpediente(SiafaConstantes.UNO_LONG+1));
				setearPolizaYaseguradora(new Long(bean.getIdProsOper()), bean);

				if (Parser.isCad(bean.getIdProsOper())) {
					
					Long idProsOper = Parser.mkLong(bean.getIdProsOper());
							
					mkOpera(bean);
					
					//CAMBIA ESTATUS A IMPRESO
					if("saveSign".equals(bean.getOp())){
						
						
						validarEstatus(idProsOper);

						Date fechaFirma = Parser.mkDate(bean.getFecFirma());
						validarRangoFechaFirma(fechaFirma);
						
						SimpleDateFormat fechas = new SimpleDateFormat("mm/dd/yyyy");
						Date fechaFinPoliza = fechas.parse(bean.getFechaVigenciaPoliza());
						
						int diasDif = 0;
						diasDif = FechaUtil.diferenciaDias2(fechaFinPoliza, fechaFirma);
						
						if(diasDif < 375){
							bean.getOper().getProsOper().setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(1L));
						}else{
							bean.getOper().getProsOper().setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(2L));
						}
						
						bean.getOper().getProsOper().setCatStatusOperacion(new CatStatusOperacion(11L));
						

						
						if(bean.getUrlEmisionPolizaAuto()!= null){
							if(!"".equals(bean.getUrlEmisionPolizaAuto())){
								bean.getOper().getProsOper().setUrlEmisionPolizaAuto(bean.getUrlEmisionPolizaAuto());
							}
						}
						if(bean.getUrlEmisionPolizaVida()!= null){
							if(!"".equals(bean.getUrlEmisionPolizaVida())){
								bean.getOper().getProsOper().setUrlEmisionPolizaVida(bean.getUrlEmisionPolizaVida());
							}
						}
				        
						if(!TipoBroker.MAPFRE.getId().equals(bean.getIdTipoBroker())){
							FmatfTRefPolizas fmatfTRefPolizas = new FmatfTRefPolizas();
							fmatfTRefPolizas.setId(new FmatfTRefPolizasId());
							fmatfTRefPolizas.getId().setCatAccesoriosFinanciados(new CatAccesoriosFinanciados(2L));
							fmatfTRefPolizas.getId().setCotizaciones(new Cotizaciones(bean.getIdCotizacion()));
							fmatfTRefPolizas.setRefPoliza(bean.getPolizaVida());
							
							List<FmatfTRefPolizas> listaPoliza = new ArrayList<FmatfTRefPolizas>();
							listaPoliza.add(fmatfTRefPolizas);
							bean.getOper().getSol().getOperBean().setRefsProveedor(listaPoliza);
						}
						
					}
					if (!isValidSt(bean.getOper().getProsOper(), sts)) {
						catalogaSiafaErrorParam(new FinanMadridException(), "msg.noStatus");
						return;
					}
		
					//VALIDACIONES Y LOGICA DE NEGOCIO PARA WS DE MAPFRE Y LORANT
					if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.saveSign"))) {
						//todo el consumo de servicios de mapfre esta en este metodo
						synchronized (this) {
							if(activacionesManejador.existenciaPolizaAuto(idProsOper) || 
									activacionesManejador.existenciaPolizaVida(idProsOper)  ){
						    	  throw new ValidationException("error.validacion","ERROR, YA SE GENERO CONTRATO Y POLIZAS...", "");
							} else{
								actOper(bean);
							}
						}
		
					}
					
					// SEGMENTO DE IMPRESION DE DOCUMENTOS
					if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.contra")) 
							|| bean.getOp().equals(Mensajes.messages.getMessage("Accion.anexo")) 
							|| bean.getOp().equals(Mensajes.messages.getMessage("Accion.anexos")) 
							|| bean.getOp().equals(Mensajes.messages.getMessage("Accion.anexos2"))
							|| bean.getOp().equals(Mensajes.messages.getMessage("Accion.beneficia")) ) {
						
						if (getCatError() != null && getCatError().isError())
							return;
							if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.contra"))) {
								
								
								
									bean.getPdf().add(new DocumentPdfBean("WelcomePDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));// 1
									bean.getPdf().add(new DocumentPdfBean("AnexoBuroCreditoPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));//2
			                        
			                        
							 VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, " idProsOper = ? ", Long
			            					.parseLong(bean.getIdProsOper()));
			                        
							 
								VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
									(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", Long.parseLong(bean.getIdProsOper()));
								Cotizaciones cotizaciones = 
									(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
								CondicionesTarifa condicionesTarifa = 
									(CondicionesTarifa) findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
								List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) findByProperties(RelTarifaVariante.class
										, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());
								if(!relTarifaVarianteList.isEmpty()){
			                        if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
										bean.getPdf().add(new DocumentPdfBean("ContratoCIBancoFisicasSubPrimePDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));//3-10
			                        }else{
										bean.getPdf().add(new DocumentPdfBean("ContratoCIBancoMoralesSubPrimePDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));//3-10
			                        }
									
								}else{
					                 if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
											bean.getPdf().add(new DocumentPdfBean("ContratoCIBancoFisicasPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));//3-10
					                 }else{
											bean.getPdf().add(new DocumentPdfBean("ContratoCIBancoPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));//3-10
					                 }

								}
							 
										
			                        
			                        
							}
							if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.anexos"))) {
		                            bean.getPdf().add(new DocumentPdfBean("AmortizacionPDF.do?", bean.getOper().getOperDB().getIdOper()));//11
		                            bean.getPdf().add(new DocumentPdfBean("AnexoComisionesPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));//12
			                          if(bean.getOper().getSol()!=null){
			                              if(bean.getOper().getSol().getSolFisBean()!=null){
			                            	  if(bean.getOper().getSol().getSolFisBean().getTitularBean().getFis().getFis().getActividad() == 1){
			                            		  bean.getPdf().add(new DocumentPdfBean("CartaOperaSinIvaPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
			                            	  }  
			                              }  
			                          }
			       			}
							if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.anexos2"))) {
								bean.getPdf().add(new DocumentPdfBean("FacturaDocumentoPDF.do?op=init&", bean.getOper().getOperDB().getIdOper())); 
							    bean.getPdf().add(new DocumentPdfBean("DomiciliaPDF.do?", bean.getOper().getOperDB().getIdOper()));
								bean.getPdf().add(new DocumentPdfBean("EmisionCartaPDF.do?", bean.getOper().getOperDB().getIdOper()));
								bean.getPdf().add(new DocumentPdfBean("ConsentimientoPDF.do?", bean.getOper().getOperDB().getIdOper()));
						
								CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CONVENIO_PDF_SUBPRIME);
								if("ACTIVO".equals(catParametros.getValor())){

									VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
										(VwProsVehiculoCotizacion) findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", Long.parseLong(bean.getIdProsOper()));
									Cotizaciones cotizaciones = 
										(Cotizaciones) findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
									CondicionesTarifa condicionesTarifa = 
										(CondicionesTarifa) findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
									List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) findByProperties(RelTarifaVariante.class
											, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());
									if(!relTarifaVarianteList.isEmpty()){
										bean.getPdf().add(new DocumentPdfBean("ConvenioSubprimePDF.do?", bean.getOper().getOperDB().getIdOper()));
									}
									
								}
								
								
							}
								
							if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.anexo"))) {
									if(bean.getOper().getSol().getOperBean().getAccTp(5).getRsMovtoCot().getMonto()!= null){
										bean.getPdf().add(new DocumentPdfBean("ContratoLocalizadorPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
									}
							}
							
							if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.beneficia"))) {
								if(bean.getOper().getSol().getOperBean().getAccTp(9).getRsMovtoCot().getMonto()!= null){
									bean.getPdf().add(new DocumentPdfBean("BeneficiaPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
								}
								if(bean.getOper().getSol().getOperBean().getAccTp(10).getRsMovtoCot().getMonto()!= null){

									CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ","SWITCH_CERTIFICADO_GARANTIA_ESTETICA");
									if("ACTIVO".equals(catParametros.getValor())){
										CatParametros catParametros2 = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ","MONTO_GARANTIA_ESTETICA");
										if(new Double(catParametros2.getValor()).equals(bean.getOper().getSol().getOperBean().getAccTp(10).getRsMovtoCot().getMonto())) {//mas reciente
											bean.getPdf().add(new DocumentPdfBean("GarantiaEsteticaCornerStonePDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
										}else{
											if("NO".equals(bean.getOper().getSol().getOperBean().getVehi().getUsado())){
												bean.getPdf().add(new DocumentPdfBean("GarantiaEsteticaUsadosPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
											}else if("SI".equals(bean.getOper().getSol().getOperBean().getVehi().getUsado())){
												bean.getPdf().add(new DocumentPdfBean("GarantiaEsteticaPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
											}									
										}
									}else{
											if("NO".equals(bean.getOper().getSol().getOperBean().getVehi().getUsado())){
												bean.getPdf().add(new DocumentPdfBean("GarantiaEsteticaUsadosPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
											}else if("SI".equals(bean.getOper().getSol().getOperBean().getVehi().getUsado())){
												bean.getPdf().add(new DocumentPdfBean("GarantiaEsteticaPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
											}									
										}
								}
								if(bean.getOper().getSol().getOperBean().getAccTp(11).getRsMovtoCot().getMonto()!= null){
									
									if(new Double(1040.52).equals(bean.getOper().getSol().getOperBean().getAccTp(11).getRsMovtoCot().getMonto())) {
										bean.getPdf().add(new DocumentPdfBean("KeyCertificadoPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
									}else{
										bean.getPdf().add(new DocumentPdfBean("PlusKeyConLlantaRinPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
									}
									
								}
								if(bean.getOper().getSol().getOperBean().getAccTp(12).getRsMovtoCot().getMonto()!= null){
									if("NO".equals(bean.getOper().getSol().getOperBean().getVehi().getUsado())){
										bean.getPdf().add(new DocumentPdfBean("CeroDedicibleCertificadoSemiPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
									}else if("SI".equals(bean.getOper().getSol().getOperBean().getVehi().getUsado())){
										bean.getPdf().add(new DocumentPdfBean("CeroDedicibleCertificadoPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
									}
								}
								if(bean.getOper().getSol().getOperBean().getAccTp(13).getRsMovtoCot().getMonto()!= null){
									if(new Double(694.84).equals(bean.getOper().getSol().getOperBean().getAccTp(13).getRsMovtoCot().getMonto())) {
										bean.getPdf().add(new DocumentPdfBean("LlantasRinesCertificadoPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
									}else{
										bean.getPdf().add(new DocumentPdfBean("PlusKeyConLlantaRinPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
									}
								}
								if(bean.getOper().getSol().getOperBean().getAccTp(14).getRsMovtoCot().getMonto()!= null){
										bean.getPdf().add(new DocumentPdfBean("AsistenciaFunerariaPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
								}
								
								if(bean.getOper().getSol().getOperBean().getAccTp(15).getRsMovtoCot().getMonto()!= null){
									bean.getPdf().add(new DocumentPdfBean("PerdidaTotalPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
								}
								
							}
							
					}
					if (bean.getOp().equals("preceptos")) {
						bean.getPdf().add(new DocumentPdfBean("LeyOrganizacionesActividadesPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
						bean.getPdf().add(new DocumentPdfBean("PagarePDF.do?", bean.getOper().getOperDB().getIdOper()));
					}
					if (bean.getOp().equals("avisoPrivacidad")) {
						if(TipoBroker.MAPFRE.getId().equals(bean.getIdTipoBroker())){
							bean.getPdf().add(new DocumentPdfBean("DatosContratantePDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
						}
						bean.getPdf().add(new DocumentPdfBean("AvisoPrivacidadPDF.do?op=init&", bean.getOper().getOperDB().getIdOper()));
					}
					if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.poliz"))) {
						bean.getPdf().add(new
						 DocumentPdfBean("PolizaPDF.do?",
						 bean.getOper().getOperDB().getIdOper()));
					}
					if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.seguroVida"))) {
						bean.getPdf().add(new
						 DocumentPdfBean("SeguroVidaPDF.do?",
						 bean.getOper().getOperDB().getIdOper()));
						
					}
					
					//SETEO DE INFORMACION EN PANTALLA
					mkDateSign(bean);
				}
	
				if (bean.getOp().equals(Mensajes.messages.getMessage("Accion.find"))) {
					bean.setLisOperaActBean(mkListOperAct(bean));
				}
			}
			mkBean(bean, getStrSts(sts));
			bean.setOp("");
	
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? ", Long
					.parseLong(bean.getIdProsOper()), TipoAccesorio.COTIZACION.getIdLong(), SiafaConstantes.ACTIVO);
	
			Cotizaciones cotizaciones = (Cotizaciones) findUniqueByProperty("idCotizacion", prospecto.getId().getIdAccesorio(), Cotizaciones.class);
			if (bean.getOper().getOperDB() != null) {
				guardarBitacoraIva(cotizaciones, bean.getOper().getOperDB().getIdOper(), bean.getUser());
			}
		
			
		} catch (ValidationException e) {
			throw e;	
		} catch (FinanMadridException e) {
			throw e;	
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al generar contrato");
		}
	}

	
	/**
	 * 
	 * @param cotizaciones
	 * @param idoper
	 * @param catUsuarios
	 */
	private void guardarBitacoraIva(Cotizaciones cotizaciones, Long idoper, CatUsuarios catUsuarios) {

		try {
			// verifica que no tenga un registro en la bitacora
			if (findByProperty("operaciones.idOper", idoper, FmatftBitacoraIva.class).size() > 0) {
				return;
			}

			Session session = org.fmm.dao.HibernateSessionFactory.getSession();
			Transaction tx = session.beginTransaction();
			tx.begin();
			try {

				Long idBit = null;
				Calendar cal = null;
				cal = Calendar.getInstance();
				cal.add(Calendar.DAY_OF_MONTH, -1);
				// Obtener el primer dia del mes
				Calendar calPrimerDiaMes = Calendar.getInstance();
				calPrimerDiaMes.set(Calendar.DAY_OF_MONTH, calPrimerDiaMes.getActualMinimum(Calendar.DAY_OF_MONTH));
				calPrimerDiaMes.set(calPrimerDiaMes.get(Calendar.YEAR), calPrimerDiaMes.get(Calendar.MONTH), calPrimerDiaMes.get(Calendar.DATE), 00, 00, 00);

				FmatftBitacoraIva bitIvaNuevo = new FmatftBitacoraIva();

				bitIvaNuevo.setCatIva(cotizaciones.getCatIva());
				bitIvaNuevo.setCatUsuarios(catUsuarios);

				// Obtener el primer dia del mes
				bitIvaNuevo.setFechaInicio(calPrimerDiaMes.getTime());

				// Fecha fin de nuevo registro
				cal.set(2050, Calendar.DECEMBER, 31, 0, 0, 0);
				bitIvaNuevo.setFechaFin(cal.getTime());
				// otros valores para el nuevo registro

				Operaciones ope = (Operaciones) findUniqueByProperty("idOper", idoper, Operaciones.class);

				bitIvaNuevo.setMensualidad(ope.getMensualidad());
				bitIvaNuevo.setPlazo(cotizaciones.getPlazo());

				idBit = bitIvaDAO.getMaxId(FmatftBitacoraIva.class, "idBitacora");
				bitIvaNuevo.setIdBitacora(idBit);

				bitIvaNuevo.setOperaciones(ope);
				bitIvaDAO.save(bitIvaNuevo);

				tx.commit();
				catalogaSiafaMsgParam("msg.save");
			} catch (Exception e) {
				tx.rollback();
				catalogaSiafaErrorParam(e, "msg.errSaveData");
			} finally {
				session.close();
			}
		} catch (Exception e) {
			catalogaSiafaErrorParam(e, "msg.errSaveData");
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.activacion.ImpresionService#actOper(finanmadrid.forms
	 * .activacion.ActivacionForm)
	 */
	@SuppressWarnings({ "deprecation", "unchecked" })
	private void actOper(ActivacionForm bean) throws FinanMadridException, ValidationException {
		String fechaFirmaEmision = "";
		HibernateSessionFactory.getSession().flush();
//		if(TipoBroker.MAPFRE.getId().equals(bean.getIdTipoBroker())){
//			try {
//				validPrint(bean);
//			} catch (Exception e) {
//				catalogaSiafaErrorParam(e, e.getMessage());
//				return;
//			}
//		}
		
		setCatError(getCatalogaError());
		setCatMensaje(getCatMensaje());
		Long idProsOper = Parser.mkLong(bean.getIdProsOper());

		
//		validarEstatus(idProsOper);
//		validarRangoFechaFirma(Parser.mkDate(bean.getFecFirma()));
		fechaFirmaEmision = bean.getFecFirma();
		if (!Parser.isCad(bean.getFecFirma()))
			return;
		if (bean.getOper().getOperDB() == null) {
			bean.getOper().setOperDB(mkDBOper(idProsOper));
			
			
			// SETEAR  TIPO CARTERA EN BEAN PARA MORALES
//			Long tipoCartera = 0L;
//			Long tipoPersona = obtenerTipoCartera(idProsOper);
			Long tipoCartera = obtenerTipoCartera(idProsOper);
			bean.getOper().getOperDB().setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(tipoCartera));
			
			bean.getOper().getOperDB().setFmatfTCatControlExpediente(new FmatfTCatControlExpediente(SiafaConstantes.UNO_LONG+1));
			setearPolizaYaseguradora(idProsOper, bean);
			
			if (bean.getOper().getOperDB() == null) {
				catalogaSiafaErrorParam(new FinanMadridException(), "error.noDataOper");
				return;
			}
		}
		
		Date fechaFirma = null;
		SqlDatosCotizacion datosCotizacion = consultaDetalleOperacionManejador.obtenerDatosGeneralesCotizacion(idProsOper);
		try {

			CotizacionesExtDAO cotizacionesExtDAO = new CotizacionesExtDAO();
			List<FmatFtRelReestructurados> listaCo = cotizacionesExtDAO.findByIdReestructura(idProsOper);
			
			if(listaCo.isEmpty()){ 
				mkPolizaAuto(bean, fechaFirmaEmision);
			} 
			
			fechaFirma = Parser.mkDate(bean.getFecFirma());
			bean.getOper().getOperDB().setFechaFirma(fechaFirma);
			bean.getOper().getOperDB().setFechaVencimientoPoliza(Parser.mkDate(bean.getFechaVigenciaPoliza()));
			bean.getOper().getOperDB().setMensualidad(datosCotizacion.getMensualidadInicial());//restarle los montos de comision
			bean.getOper().getOperDB().setComisionCedida(datosCotizacion.getComisionCedida());
						
		} catch (Exception e) {
			e.printStackTrace();
			catalogaSiafaErrorParam(e, "exceptionCotiza", e.getMessage());
			return;
		}		
		
		storeDB(bean.getOper(), bean.getOper().getProsOper(), OperaStsParams.IMPRESO, bean.getIdUsr(),bean);		

		Long idOper = bean.getOper().getOperDB().getIdOper();
		
		FmatFtRelReestructurados fmatFtRelReestructurados = (FmatFtRelReestructurados) 
		findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);

		if(fmatFtRelReestructurados!=null){
			amortizacionDetalleManejador.guardarTablasAmortizacion(idOper, 1L, fmatFtRelReestructurados.getFecha(), fmatFtRelReestructurados.getPlazoReestructura(), fmatFtRelReestructurados.getTasaReestructura()/100, datosCotizacion.getIva(),true);
			
		}else{ 

			amortizacionDetalleManejador.guardarTablasAmortizacion(idOper, 1L, fechaFirma, datosCotizacion.getPlazoInicial(), datosCotizacion.getTasa()/100, datosCotizacion.getIva(),true);
		} 
		

		guardarPPA(idOper, bean.getOper().getOperDB().getNumeroContrato());
		
		Double importeSeguroVida = 0.0;
		Double importeSeguroAuto = 0.0;
		boolean seguroExterno = false;
		boolean seguroGratis = false;
		boolean seguroContado =false;
		ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones)findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", idProsOper);
		
		List<VwProsAccesoriosFinanciados> vwProsAccesoriosFinanciadosLista = (List<VwProsAccesoriosFinanciados>) findByProperties(VwProsAccesoriosFinanciados.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
		if(!vwProsAccesoriosFinanciadosLista.isEmpty()){
			for (VwProsAccesoriosFinanciados element : vwProsAccesoriosFinanciadosLista) {
					importeSeguroVida = (element.getSeguroVida()==null?0.0:element.getSeguroVida());
					importeSeguroAuto = (element.getSeguroAuto()==null?0.0:element.getSeguroAuto());
					Double seguroExternoMonto = element.getOtrosGastos();
					if(seguroExternoMonto > 0.0){
						seguroExterno = true;
					}else{
						seguroExterno = false;
					}
					
					
			}
		}

		if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
			seguroGratis = true;
		}else{
			seguroGratis = false;
		}
		
		VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ",idProsOper);
		List<ResidenciaMovtosCotizacion> residenciaMovtosCotizacionList = (List<ResidenciaMovtosCotizacion>) findByProperties(ResidenciaMovtosCotizacion.class, " id.catOpcionesAccesorios.idOpcionAccesorio = 3 and catFormaLiquidacion.idFormaLiquidacion = 2 and id.cotizaciones.idCotizacion = ? ",vwProsAccesoriosFinanciados.getCotizaciones().getIdCotizacion());
		
		if(!residenciaMovtosCotizacionList.isEmpty()){
			seguroContado = true;
		}else{
			seguroContado = false;
		}
		
		
		//Double cat = cat2015Manejador.mkCatOpGenerico(idOper);
		Double cat = cat2015Manejador.mkCatOpGenerico(datosCotizacion.getIdCotizacion(), new Date(),fmatFtRelReestructurados,prospectoOperaciones.getFmatfTCatTipoPoliza().getDescripcion(),importeSeguroVida,importeSeguroAuto,seguroExterno,seguroGratis,seguroContado);
		if(fmatFtRelReestructurados==null){  
			cat = FormatNumber.porcentaje(cat, 1);
		}
		
		cotizadorManejador.guardarCat(bean.getOper().getOperDB().getProspectoOperaciones().getIdProsOper(), cat);
		
		
	}
	
	public void guardarCarteraFisicosActividadEmpresarial(final Long idProsOper) throws FinanMadridException {
		try {
			if(idProsOper != null) {
				VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
				if(vwClientesProspecto !=null) {
					if( TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
						Fisicas fisicas = (Fisicas) findUniqueByProperties(Fisicas.class, "idPersona = ? ", vwClientesProspecto.getIdPersona());
						if(fisicas != null) {
							if(fisicas.getActividad() != null) {
									if(TipoPersonaFisica.PFAE.getId().equals(fisicas.getActividad())) {
										Operaciones operaciones = (Operaciones) findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
										if(operaciones != null) {
											if(operaciones.getFmatfTCatTiposCartera() != null) {
												operaciones.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(TipoCartera.COMERCIAL.getId()));
												guardar(operaciones);											
											}
										}
									}
							}
						}
					}
				}
			}
					
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al guardarCarteraFisicosActividadEmpresarial");
		}
		
	}
	
	private void guardarPPA(Long idOper, String numeroContrato) throws FinanMadridException {
		try {
			
			Double ppa = (Double) findUniqueByProperty(UniqueOperation.sum("amortizacion + extra + interes + iva"), "id.operaciones.idOper", idOper, Amortizaciones.class);
			
			FmatfTPpa fmatfTPpa = new FmatfTPpa(idOper, new Operaciones(idOper), numeroContrato, ppa);			
			guardar(fmatfTPpa);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "al guardar PPA");
		}
		
	}

	private void mkPolizaAuto(ActivacionForm bean,String fechaFirma) throws CotizadorException, FinanMadridException {
		try {
			// Cambio para obetener fecha firma en la emision de la poliza de auto.
			if(fechaFirma != null){
				bean.getOper().getOperDB().setFechaFirma(Parser.mkDate(fechaFirma));
			}
			
			if(TipoBroker.MAPFRE.getId().equals(bean.getIdTipoBroker())){
				if (bean.getOper().getOperDB().getPoliza() != null && !bean.getOper().getOperDB().getPoliza().equals("0"))
					return;
				if (!bean.getPolizaSeguro().equals("") && !bean.getPolizaSeguro().equals("0"))
					bean.getOper().getOperDB().setPoliza(bean.getPolizaSeguro());
				if (!isCotable(bean)) {
					throw new CotizadorException("Caduco monto de cotizacion");
				}
			}
			

			String poliza = "";
			
			if(bean.getOper()!=null){
				if(bean.getOper().getSol()!=null){
					if(bean.getOper().getSol().getOperBean()!=null){
						if(bean.getOper().getSol().getOperBean().getProsOper().getProsOper()!= null){
							if(bean.getOper().getSol().getOperBean().getProsOper().getProsOper().getFmatfTCatTipoPoliza()!= null){
								if(bean.getOper().getSol().getOperBean().getProsOper().getProsOper().getFmatfTCatTipoPoliza().getIdTipoPoliza()!=null){
									ProspectoOperaciones prospectoOperaciones =(ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ?", Parser.mkLong(bean.getIdProsOper()));
									bean.getOper().getSol().getOperBean().getProsOper().getProsOper().getFmatfTCatTipoPoliza().setIdTipoPoliza(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza());
									if(TipoPolizaCotizador.ANUAL.getId().equals(bean.getOper().getSol().getOperBean().getProsOper().getProsOper().getFmatfTCatTipoPoliza().getIdTipoPoliza())){
										poliza = TipoPolizaCotizador.ANUAL.getDescripcion();
									}else if(TipoPolizaCotizador.MULTIANUAL.getId().equals(bean.getOper().getSol().getOperBean().getProsOper().getProsOper().getFmatfTCatTipoPoliza().getIdTipoPoliza())){
										poliza = TipoPolizaCotizador.MULTIANUAL.getDescripcion();
									}else if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(bean.getOper().getSol().getOperBean().getProsOper().getProsOper().getFmatfTCatTipoPoliza().getIdTipoPoliza())){
										poliza = TipoPolizaCotizador.ANUAL_NIVELADO.getDescripcion();
									}
									
								}
							}
						}
					}
				}
			}
			
			if (bean.getPolizaSeguro().equals("") || bean.getPolizaSeguro().equals("0") || bean.getPolizaSeguro().equals(null)) {
				ServiciosManejador serMan = new ServiciosManejador();
				try {
					if(TipoBroker.MAPFRE.getId().equals(bean.getIdTipoBroker())){
						bean.getOper().getOperDB().setPoliza(serMan.mkPoliza(bean.getOper(),poliza,bean.getOper().getSol().getOperBean().getCot().getCot().getPlazo()));
					}else{
						bean.getOper().getOperDB().setPoliza(bean.getPolizaAuto());
					}
				} catch (Exception e) {
					e.printStackTrace();
					throw new CotizadorException("Poliza Error de servicio. Comunicarse al area comercial");
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e);
		}

	}

	private boolean isCotable(ActivacionForm bean) throws FinanMadridException {
		try {
			Double monto = mkCotiza(bean.getOper().getOperDB().getProspectoOperaciones());
			if (monto == null)
				return false;
			ResidenciaMovtosCotizacion insCar = bean.getOper().getSol().getOperBean().getAccTp(3).getRsMovtoCot();
			ResidenciaMovtosCotizacion insCarEsp = bean.getOper().getSol().getOperBean().getAccTp(8).getRsMovtoCot();
			if (monto.equals(insCar.getMonto()) || monto.equals(insCarEsp.getMonto()))
				return true;
			return false;
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}

	}

	
	
	private Double mkCotiza(ProspectoOperaciones prosOper) throws FinanMadridException {
		try {
			if (prosOper != null) {
				CotizadorManejador manage = new CotizadorManejador();
				CotizadorForm bean = new CotizadorForm();
				bean.setProspectoOperacion(prosOper);
				manage.setContext(bean);
				manage.mkBean(bean);
				
				String tipoPoliza = "";
				if(bean.getProspectoOperacion().getFmatfTCatTipoPoliza() != null){
					if(bean.getProspectoOperacion().getFmatfTCatTipoPoliza().getDescripcion() != null){
						tipoPoliza = bean.getProspectoOperacion().getFmatfTCatTipoPoliza().getDescripcion();
						bean.setIsTipoSeguro(tipoPoliza);
					}
				}
				
				manage.setCotiza(bean,bean.getCotiza().getPlazo());
				List<AccesorioFinanciableBean> accs = bean.getListAccFinan();
				if (accs != null) {
					for (AccesorioFinanciableBean acc : accs) {
						if (acc == null)
							continue;
						if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == 3)
							if (Parser.mkDouble(acc.getMonto()) > 0)
								return Parser.mkDouble(acc.getMonto());
						if (acc.getCatAccesoriosFinanciados().getIdAccesorioFinanciado() == 8)
							return Parser.mkDouble(acc.getMonto());
					}
				}
			}
			return null;
		} catch (Exception e) {
			throw new FinanMadridException(e);
		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.activacion.ImpresionService#mkListOperAct(finanmadrid
	 * .forms.activacion.ActivacionForm)
	 */
	public List<VwMenuActiva> mkListOperAct(ActivacionForm bean) {
		VwMenuActiva act = new VwMenuActiva();
		if (Parser.isCad(bean.getIdProsOper()))
			act.setIdProsOper(Parser.mkLong(bean.getIdProsOper()));
		if (Parser.isCad(bean.getTxtNombre()))
			act.setNombre(bean.getTxtNombre());
		if (Parser.isCad(bean.getTxtPaterno()))
			act.setPaterno(bean.getTxtPaterno());
		if (Parser.isCad(bean.getTxtMaterno()))
			act.setMaterno(bean.getTxtMaterno());
		return vwMenActDAO.findByEdo(act, getStrSts(sts), bean.getOper().getDatos());
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * finanmadrid.dominio.activacion.ImpresionService#mkDateSign(finanmadrid
	 * .forms.activacion.ActivacionForm)
	 */
	public void mkDateSign(ActivacionForm bean) {
		if (!Parser.isCad(bean.getIdProsOper()))
			return;
		Operaciones oper = (Operaciones) findUniqueByProperty("prospectoOperaciones.idProsOper", Parser.mkLong(bean.getIdProsOper()), Operaciones.class);
		if (oper == null)
			return;
		bean.setFecFirma(Parser.shDate(oper.getFechaFirma()));
		
		ProspectoOperaciones prospectoOperaciones = new ProspectoOperaciones();
		ProspectoOperacionesDAO prospectoOperacionesDAO= new ProspectoOperacionesDAO();
		prospectoOperaciones = (ProspectoOperaciones)prospectoOperacionesDAO.findById(Parser.mkLong(bean.getIdProsOper()));
		
		if(prospectoOperaciones.getFmatfTCatTipoPoliza() != null){
				if(prospectoOperaciones.getFmatfTCatTipoPoliza() == null){//poliza externa 
					bean.setFechaVigenciaPoliza(Parser.shDate(oper.getFechaVencimientoPoliza()));
				}
				if(prospectoOperaciones.getFmatfTCatTipoPoliza() != null){
					if(TipoPolizaCotizador.ANUAL.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){ // poliza anual mapfre
						bean.setFechaVigenciaPoliza(Parser.shDate(agregarAnioFecha(oper.getFechaFirma())));
					}else if(TipoPolizaCotizador.MULTIANUAL.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){ // poliza multianual mapfre
						bean.setFechaVigenciaPoliza(Parser.shDate(oper.getFechaVencimientoPoliza()));
					}else if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){ // poliza multianual mapfre
						bean.setFechaVigenciaPoliza(Parser.shDate(agregarAnioFecha(oper.getFechaFirma())));
					}
				}
		}
		System.out.println("fecha firma: "+oper.getFechaFirma());
		System.out.println("fecha venci: "+oper.getFechaVencimientoPoliza());
	}
	
	
	/**
	 * 
	 * @param fechaFirma
	 * @return
	 */
	private Date agregarAnioFecha(Date fechaFirma){
		Calendar cal = Calendar.getInstance();
		cal.setTime(fechaFirma);
		cal.add(Calendar.MONTH, 12);
		return cal.getTime();
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @param tipoPersona
	 * @return
	 */
	private Long obtenerTipoCartera(Long idProsOper) {
		VwClientesProspecto cliente = (VwClientesProspecto) findById(idProsOper, VwClientesProspecto.class);
		Long tipoCartera = TipoCartera.COMERCIAL.getId();
		if(TipoPersona.FISICA.getId().equals(cliente.getTp())) {
			Fisicas fisica = (Fisicas) findById(cliente.getIdPersona(),Fisicas.class);
			
			if(fisica != null){
				if(fisica.getActividad()==null){
					tipoCartera = TipoCartera.CONSUMO.getId();
				}else{
					if (TipoPersonaFisica.PF.getId().equals(fisica.getActividad())){
						tipoCartera = TipoCartera.CONSUMO.getId();
					}
				}
			}
		}
		return tipoCartera;
	} 
	
//	private Long obtenerTipoCartera(Long idProsOper){
//		ProspectoExtDAO dao = new ProspectoExtDAO();
//		return dao.obtenerTipoPersona(idProsOper).longValue();
//	} 
	
	/**
	 * genera negocio para poliza y aseguradora
	 * @param idProsOper
	 * @param forma
	 */
	private void setearPolizaYaseguradora(Long idProsOper, ActivacionForm forma){
		try {
			// Es poliza de auto externo
			OperacionesExtDAO daoOperaciones= new OperacionesExtDAO();
			ProspectoOperacionesExtDAO prospectoOperacionesExtDAO = new ProspectoOperacionesExtDAO();
			ProspectoOperacionesDAO prospectoOperacionesDAO = new ProspectoOperacionesDAO(); 
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones)prospectoOperacionesDAO.findById(idProsOper);
			if(prospectoOperaciones.getFmatfTCatTipoPoliza() != null){
				if(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza()!=null){
					forma.getOper().getSol().getOperBean().getProsOper().getProsOper().setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza()));
				}
			}
			if(daoOperaciones.obtenerSeguroAutoExterno(idProsOper)!= null){
					if(forma.getFecFirma() != null){
						if(!"".equals(forma.getFecFirma())){
							forma.getOper().getOperDB().setFechaVencimientoPoliza(Parser.mkDate(forma.getFechaVigenciaPoliza()));
						}
					}
					
					//Tipo Aseguradora
					if(forma.getComboAseguradoras() != null){
						forma.getOper().getOperDB().setFmatfTCatAseguradoras(new FmatfTCatAseguradoras(forma.getComboAseguradoras()));
					}
					
					
			// ES poliza de auto interno		
			}else{
			
						if(forma.getFecFirma() != null){
							if(!"".equals(forma.getFecFirma())){
								
								if(TipoPolizaCotizador.ANUAL.getId().equals(forma.getOper().getSol().getOperBean().getProsOper().getProsOper().getFmatfTCatTipoPoliza().getIdTipoPoliza()) ){
									forma.getOper().getOperDB().setFechaVencimientoPoliza(Parser.obtenerFechaSumandoMes(Parser.mkDate(forma.getFecFirma()),12L));
									forma.setFechaVigenciaPoliza(Parser.shDate(Parser.obtenerFechaSumandoMes(Parser.mkDate(forma.getFecFirma()),12L)));
								
								}else if(TipoPolizaCotizador.MULTIANUAL.getId().equals(forma.getOper().getSol().getOperBean().getProsOper().getProsOper().getFmatfTCatTipoPoliza().getIdTipoPoliza())){
									forma.getOper().getOperDB().setFechaVencimientoPoliza(Parser.obtenerFechaSumandoMes(Parser.mkDate(forma.getFecFirma()),prospectoOperacionesExtDAO.obtenerSeguroAutoExterno(new Long(forma.getIdProsOper())).longValue()));
									forma.setFechaVigenciaPoliza(Parser.shDate(Parser.obtenerFechaSumandoMes(Parser.mkDate(forma.getFecFirma()),prospectoOperacionesExtDAO.obtenerSeguroAutoExterno(new Long(forma.getIdProsOper())).longValue())));
								
								}else if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(forma.getOper().getSol().getOperBean().getProsOper().getProsOper().getFmatfTCatTipoPoliza().getIdTipoPoliza()) ){
									forma.getOper().getOperDB().setFechaVencimientoPoliza(Parser.obtenerFechaSumandoMes(Parser.mkDate(forma.getFecFirma()),12L));
									forma.setFechaVigenciaPoliza(Parser.shDate(Parser.obtenerFechaSumandoMes(Parser.mkDate(forma.getFecFirma()),12L)));
								
								}
								
								if(forma.getComboAseguradoras() != null){
									forma.getOper().getOperDB().setFmatfTCatAseguradoras(new FmatfTCatAseguradoras(Aseguradoras.OTROS.getId()));
								}
								
								
							}
						}
			}				
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * 
	 * @param fechaFirma
	 * @return
	 */
	public void generarReferencia(Long idOper){
		String referencia = referenciaPagosSTPManejador.generarReferencia();
		if(referencia.length()==18) {
			
			Integer institucion=new Integer(referencia.substring(0,3));
			Integer plaza=new Integer(referencia.substring(3,6));
			Integer cuenta1=new Integer(referencia.substring(6,13));
			Integer cuenta2=new Integer(referencia.substring(13,17));
			
			Integer dv=new Integer(referencia.substring(referencia.length()-1));
			
			System.out.println("Referencia:" + referencia);
			FmatfTReferenciasPagosStp referenciaStp = new FmatfTReferenciasPagosStp(idOper, institucion, plaza, cuenta1, cuenta2, dv,referencia);
			guardar(referenciaStp);
		}
	}

	public void setCat2015Manejador(Cat2015Service cat2015Manejador) {
		this.cat2015Manejador = cat2015Manejador;
	}

	public void setActivacionesManejador(ActivacionesService activacionesManejador) {
		this.activacionesManejador = activacionesManejador;
	}

	public void setAmortizacionDetalleManejador(AmortizacionDetalleService amortizacionDetalleManejador) {
		this.amortizacionDetalleManejador = amortizacionDetalleManejador;
	}

	public void setConsultaDetalleOperacionManejador(ConsultaDetalleOperacionService consultaDetalleOperacionManejador) {
		this.consultaDetalleOperacionManejador = consultaDetalleOperacionManejador;
	}

	public void setReferenciaPagosSTPManejador(ReferenciaPagosSTPService referenciaPagosSTPManejador) {
		this.referenciaPagosSTPManejador = referenciaPagosSTPManejador;
	}

}