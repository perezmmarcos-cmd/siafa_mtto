package finanmadrid.actions.activacion;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.fmm.archivos.ArchivoUtil;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.beans.activacion.DocumentPdfBean;
import finanmadrid.beans.activacion.EmisionDatosBean;
import finanmadrid.beans.activacion.OperacionBean;
import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.contabilidad.ImpuestosService;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.AccesoriosFinanciados;
import finanmadrid.constantes.AperturaConstantes.TipoBroker;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCadenasRegimenMoral;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.activacion.ActivaManejador;
import finanmadrid.dominio.activacion.ActivacionCenterService;
import finanmadrid.dominio.activacion.ActivacionService;
import finanmadrid.dominio.activacion.DatosVehiculoActivacionService;
import finanmadrid.dominio.activacion.ImpresionService;
import finanmadrid.dominio.activacion.PagoOperacionesService;
import finanmadrid.dominio.expedientes.ExpedientesService;
import finanmadrid.dominio.expedientes.ValidacionExpedienteService;
import finanmadrid.dominio.seguros.SegurosService;
import finanmadrid.dominio.servicios.EmisionWsManejador;
import finanmadrid.dominio.servicios.MultiCotizadorWsMurguiaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.activacion.ActivacionForm;
import finanmadrid.forms.menu.MenuForm;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.pld.ConsultaAccionistasPldSqlFilter;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatFtControlSubprime;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.FmatfCatBrokerSeguroExterno;
import finanmadrid.persistencia.pojo.FmatfCatOrigenSeguroExterno;
import finanmadrid.persistencia.pojo.FmatfTFormatoUnicoMoral;
import finanmadrid.persistencia.pojo.FmatfTPldApertura;
import finanmadrid.persistencia.pojo.FmatfTRefPolizas;
import finanmadrid.persistencia.pojo.FmatfTSeguroExterno;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;
import finanmadrid.persistencia.pojo.SqlAccionistasPld;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwConsultaAvales;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatAseguradoras;
import finanmadrid.persistencia.pojo.seguros.FmatfTCotizacionSeguro;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.logging.Logger;

public class ActivaAction extends SiafaBaseAction {

	private ActivacionCenterService activaManejador;
	private ImpresionService impresionManejador;
	private PagoOperacionesService pagoOperacionManejador;
	private DatosVehiculoActivacionService datosVehiculoManejador;
	private CatalogosService catalogosManejador;
	private EmisionWsManejador emisionWsManejador;
	private ExpedientesService expedientesManejador;
	private ActivacionService activacionManejador;
	private MultiCotizadorWsMurguiaService multiCotizadorWsMurguiaManejador;
	private SegurosService segurosManejador;
	private FilterService filterService; 
	private ImpuestosService impuestosManejador;
	private ValidacionExpedienteService validacionExpedienteManejador;


	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ActivacionForm forma = (ActivacionForm) baseForm;
		cargarCombos(forma);
		forma.setTxtCombinacionValidaPrimaNeta("11");
	}
	
	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm form, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ActivacionForm forma = (ActivacionForm) form;
		
		MenuForm menu = new MenuForm();
		menu.setUser(forma.getUser());

		forma.setOper(new OperacionBean());
		forma.getOper().setUser(forma.getUser());
		forma.getOper().setDatos(usuarioManejador.getDatosPerNivelByUsuario(forma.getUser()));
			
		forma.setPdf(new ArrayList<DocumentPdfBean>());
		session.removeAttribute("bean");
		session.removeAttribute("pagos");
		
		if (forma.getOp() == null) {
			forma.setOp("");
		}
		
		if("emitirPolizasMultiple".equals(forma.getOp())) {
			Logger.log(Logger.INFO, getClass().getName() + " usr: " + menu.getUser().getUsuario() + " solicitud: " + forma.getIdProsOper()+ " op: emitirPolizasMultiple");
			
			Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
			if(operaciones == null){
		    	  throw new ValidationException("error.validacion","ERROR, PARA OPERAR POLIZAS SE REQUIERE GENERAR UN CONTRATO.", "");
			}
			
			forma.setFecFirma(Parser.shDate(operaciones.getFechaFirma()));
			
			EmisionDatosBean emisionDatosBean = new EmisionDatosBean();
			
			if(consultaPersonaMoralSinAccesorioVehiculo(new Long(forma.getIdProsOper()))){
		    	  throw new ValidationException("error.validacion","ERROR, NO SE EMITE POLIZA POR SER SEGURO EXTERNO/GRATIS DE PERSONA MORAL.", "");

			}else{
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones ) siafaManejador.findUniqueByProperties(ProspectoOperaciones .class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
				VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
				ResidenciaMovtosCotizacion residenciaMovtosCotizacion3 = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = 3 ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

				
				emisionDatosBean.setPolizaVida(new Long(forma.getIdProsOper())+"");
				if(TipoBroker.BROKER_LORANT.getId().equals(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker())){
					if(residenciaMovtosCotizacion3 !=null){
						emisionDatosBean = emisionWsManejador.consumirEmision(new Long(forma.getIdProsOper()), forma.getFecFirma() );
					}else{
						emisionDatosBean.setPolizaVida(new Long(forma.getIdProsOper())+"");
					}
					
					System.out.println("lorant consumo...");
					
				}else if(TipoBroker.BROKER_MURGUIA.getId().equals(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker())){
					if(residenciaMovtosCotizacion3 !=null){
						emisionDatosBean = multiCotizadorWsMurguiaManejador.consumirEmision(new Long(forma.getIdProsOper()), forma.getFecFirma());
					}else{
						emisionDatosBean.setPolizaVida(new Long(forma.getIdProsOper())+"");
					}	
					
					System.out.println("murguia consumo...");
				}
			}
			
			forma.setPermiteEmisionMultiple("");
			if(emisionDatosBean.getPolizaAuto()!=null){
				 forma.setPolizaAuto(emisionDatosBean.getPolizaAuto());
			}else{
				 forma.setPolizaAuto("0");
			}
			if(emisionDatosBean.getUrlPolizaAuto()!=null){
				 forma.setUrlEmisionPolizaAuto(emisionDatosBean.getUrlPolizaAuto());
			}else{
				 forma.setUrlEmisionPolizaAuto("");
			}
			forma.setPolizaVida(emisionDatosBean.getPolizaVida()==null?"NO_POLIZA":emisionDatosBean.getPolizaVida());
			forma.getOper().setPolizaVidaBean(emisionDatosBean.getPolizaVida()==null?"NO_POLIZA":emisionDatosBean.getPolizaVida());
			forma.setUrlEmisionPolizaVida(emisionDatosBean.getUrlPolizaVida()==null?"NO_POLIZA":emisionDatosBean.getUrlPolizaVida());	
			segurosManejador.guardarEmisionLorant(new Long(forma.getIdProsOper()), forma.getPolizaAuto(), forma.getPolizaVida(), forma.getUrlEmisionPolizaAuto(), forma.getUrlEmisionPolizaVida());
		}
		
		
		if (Mensajes.messages.getMessage("Accion.clean").equals(forma.getOp())) {
				rmBean(forma);
		} else if ("activa".equals(forma.getOpera())) {
				RegistroTiempos tiempo = new RegistroTiempos("ACTIVACIONES_ACTIVACION","CONSULTAR");
				
				if(!validacionExpedienteManejador.validarSolicitudConLocalizador(Parser.mkLong(forma.getIdProsOper()),"ACTIVACIONES")){
					CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_NO_ACTIVAR_HASTA_ALCANZAR_FECHA_FIRMA);
					if("ACTIVO".equals(catParametros.getValor())) {
						Boolean determinaProcesoActivacion = false;
						if(!"".equals(forma.getFecFirma())) {
								if(forma.getIdProsOper() != null) {
									if(!"".equals(forma.getIdProsOper())) {
										Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", Parser.mkLong(forma.getIdProsOper()));
										if(operaciones != null) {
											if(operaciones.getFechaFirma() != null) {
												if(forma.getFecFirma() != null) {
													if(!"".equals(forma.getFecFirma())) {
														Date fechaActivacionFirma = Parser.mkDate(forma.getFecFirma());
														Date fechaFirmaBd = Parser.mkDate(Parser.shDate(operaciones.getFechaFirma()));
														if(fechaFirmaBd.before(fechaActivacionFirma) || fechaFirmaBd.equals(fechaActivacionFirma)) {
															determinaProcesoActivacion = true;
														}
													}
												}
											}
										}
									}
								}
								if(determinaProcesoActivacion == true ) {
									if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.activaOpera"))) {
										guardarPolizasAutoVida(new Long(forma.getIdProsOper()), forma.getPolizaSeguro());	
									}
									activacionManejador.center(forma);
								}else {
										forma.setMensajeCandadosApertura("no se activa hasta que fecha activacion sea mayor o igual a fecha firma...");
								}
						}else {
							if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.activaOpera"))) {
								guardarPolizasAutoVida(new Long(forma.getIdProsOper()), forma.getPolizaSeguro());	
							}
							activacionManejador.center(forma);
						}
					}else {
						
						if (forma.getOp().equals(Mensajes.messages.getMessage("Accion.activaOpera"))) {
							guardarPolizasAutoVida(new Long(forma.getIdProsOper()), forma.getPolizaSeguro());	
						}
						activacionManejador.center(forma);
					}
					
				}else {
					forma.setMensajeCandadosApertura("No se envia hasta que se capture la instalacion del localizador...");
				}
		
				tiempo.imprimir();
				
		}else if("doctos".equals(forma.getOpera()) && "poliz".equals(forma.getOp())){
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
			if(TipoBroker.BROKER_MAPFRE.getId().equals(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker())){
				impresionManejador.center(forma);
			}
			//aqui para pantalla de generacion de contrato
		}else if ("doctos".equals(forma.getOpera())) {//SE SETEA EL ID_COTIZACION Y EL ID_TIPO_BROKER A LA FORMA ====>>>>>>>[GENERACION DE CONTRATO]
		    	Logger.log(Logger.INFO, getClass().getName() + " usr: " + menu.getUser().getUsuario() + " solicitud: " + forma.getIdProsOper()+ " op: doctos");
		 	    RegistroTiempos tiempo = new RegistroTiempos("ACTIVACIONES_IMPRESION","CONSULTAR");
				tiempo.start();
				
				Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
				if(operaciones!=null){
					forma.setFecFirma(Parser.shDate(operaciones.getFechaFirma()));
					forma.setFechaVigenciaPoliza(Parser.shDate(operaciones.getFechaFirma()));
				}
				
				if(!"".equals(forma.getIdProsOper())){
					setearTipoBroker(forma, new Long(forma.getIdProsOper()));
					setearIdCotizacion(forma, new Long(forma.getIdProsOper()));
				}
				ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
				//GENERA CONTRATO
				if(EstatusOperacion.APROBADO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ){
					
					if(!"emitirPolizasMultiple".equals(forma.getOp())){
						forma.setPolizaAuto("NO_POLIZA");
						forma.setUrlEmisionPolizaAuto("NO_POLIZA");
						forma.setPolizaVida("NO_POLIZA");
						forma.getOper().setPolizaVidaBean("NO_POLIZA");
						forma.setUrlEmisionPolizaVida("NO_POLIZA");
					}
					
					if(!validarMoralesPropietarioReal(new Long(forma.getIdProsOper()))){
					if(!validarMoralesFormularioPropietarioReal(new Long(forma.getIdProsOper()))){
						
						if(!validarPldApertura(new Long(forma.getIdProsOper()))){

							if(!getValidaAseguradora(new Long(forma.getIdProsOper()))){
								if(!validarFisicasBeneficiarioVida(new Long(forma.getIdProsOper()))){
									if(!validarSeguroExterno(new Long(forma.getIdProsOper()), forma)){
										if(!validarDatosPrima(new Long(forma.getIdProsOper()), forma)){
											if(!getValidarIdentificacion(new Long(forma.getIdProsOper()))){
													if(!validarTipoComprobanteDomicilio(new Long(forma.getIdProsOper()))){
														if(!validarIvaHomologado(new Long(forma.getIdProsOper()))){
																if(!validarDatosVehiculo(Parser.mkLong(forma.getIdProsOper()))){
																	if(!validarTraspasoSubprime(Parser.mkLong(forma.getIdProsOper()))){
																		if(!validarEdadParaSeguroVida(Parser.mkLong(forma.getIdProsOper()))){
																			if(!validarNivelFacultado(Parser.mkLong(forma.getIdProsOper()))){
																				
																				guardarDatosSeguroExterno(new Long(forma.getIdProsOper()), forma);
																				impresionManejador.center(forma);
																				impresionManejador.guardarCarteraFisicosActividadEmpresarial(Parser.mkLong(forma.getIdProsOper()));
//																				if(!"".equals(forma.getTxtContrato())) {
//																					Operaciones operacionesReferencia= (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
//																					if(operacionesReferencia != null){
//																						impresionManejador.generarReferencia(operacionesReferencia.getIdOper());	
//																					}
//																				}
																	
//																	Long tipoCartera = null;
//																	VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ",Parser.mkLong(forma.getIdProsOper()));
//																	Fisicas fisicas = (Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ? ",vwClientesProspecto.getIdPersona());
//																	if(fisicas!=null){
//																		if(fisicas.getActividad() == null){
//																			tipoCartera = TipoCartera.CONSUMO.getId();
//																		}else{
//																			if(new Integer(2).equals(fisicas.getActividad())){
//																				tipoCartera = TipoCartera.CONSUMO.getId();
//																			}else if(new Integer(1).equals(fisicas.getActividad())){
//																				tipoCartera = TipoCartera.COMERCIAL.getId();
//																			}
//																		}
//																	}else{
//																		tipoCartera = TipoCartera.COMERCIAL.getId();
//																	}
//																	
//																	Operaciones operacionesTipoCartera = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
//																	if(operacionesTipoCartera != null){
//																		operacionesTipoCartera.setFmatfTCatTiposCartera(new FmatfTCatTiposCartera(tipoCartera));
//																		siafaManejador.guardar(operacionesTipoCartera);
//																	}
																			}else{
																				forma.setMensajeCandadosApertura("solicita el visto bueno de nivel facultado a analisis ...");
																			}
																		}else{
																			forma.setMensajeCandadosApertura("El cliente ha rebasado el limite de edad respecto al seguro de vida; debe volver a cotizar ...");
																		}
																	}else{
																		forma.setMensajeCandadosApertura("Revisa cp titular, cp laboral y vehiculo; esta sol es subprime ...");
																	}
																}else{
																	forma.setMensajeCandadosApertura("Ingresa el numero de serie y motor antes de generar contrato ...");
																}
														}
													}else{
													forma.setMensajeCandadosApertura("Regresa a la apertura de credito en Datos de la Operacion, para ingresar Tipo de Comprobante de Domicilio ...");
												}
											}else{
												forma.setMensajeCandadosApertura("Regresa a la apertura de credito en Datos de la Operacion, para ingresar datos de Documentos en el tipo de Identificacion ...");
											}
										}else{
											forma.setMensajeValidaSeguroExterno("Solo se permite capturar datos de prima para Origen Finanmadrid y broker Murguia ...");
										}
										
									}else{
										forma.setMensajeValidaSeguroExterno("Para seguro externo captura todos los combos ...");
									}
									
								}else{
									forma.setMensajeCandadosApertura("Regresa a la Apertura de Credito para agregar Beneficiario de vida...");
								}
							}else{
								forma.setMensajeCandadosApertura("Regresa a la cotizacion ya que no se guardo la ASEGURADORA ...");
							}	
							
						}else{
							forma.setMensajeCandadosApertura("Regresa a datos generales para guardar el PLD Apertura ...");

						}
						

						
						setearMensualidad(new Long(forma.getIdProsOper()));
						
					}else{
						forma.setMensajeCandadosApertura("Ingresar datos en formularios de accionistas");
					}
					}else{
						forma.setMensajeCandadosApertura("Actualizar En Apertura el Propietario Real en todos los accionistas ");
					}
					
				}
				if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus()) ){
					if("contra".equals(forma.getOp()) || "anexos".equals(forma.getOp()) || "anexos2".equals(forma.getOp()) ||
                    "anexo".equals(forma.getOp()) || "beneficia".equals(forma.getOp()) || "avisoPrivacidad".equals(forma.getOp()) || "preceptos".equals(forma.getOp())  ){
						impresionManejador.center(forma);					
					}
				}
				
				VwClientesProspecto vwclientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",new Long(forma.getIdProsOper()));
				if(vwclientesProspecto!=null){
					forma.setTpPersona( vwclientesProspecto.getTp());
				}else
					forma.setTpPersona( 1L);//fisica por default
				
				
				tiempo.detener();
				tiempo.imprimir();
			
		}else if ("upload".equals(forma.getOpera())) {
				RegistroTiempos tiempo = new RegistroTiempos("ACTIVACIONES_PAGO_OPERACIONES","CONSULTAR");					
				
				if(forma.getPago() != null && forma.getOp().equals("svPag")) {
					VwClientesProspecto client = (VwClientesProspecto) siafaManejador.findById(Long.valueOf(forma.getIdProsOper()), VwClientesProspecto.class);
					
					if(forma.getPago() != null) {
							
						if(forma.getPago().getFileName() != null && Parser.validarNombreArchivo(forma.getPago().getFileName())){
							
							
							
							CatParametros catParametros = (CatParametros)  siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EXPEDIENTES_CIBANCO);
							if("ACTIVO".equals(catParametros.getValor())){
								List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoLista = (List<FmatFtExpedienteCibanco>) siafaManejador.findByProperties(FmatFtExpedienteCibanco.class
										, "prospectoOperaciones.idProsOper = ? ",client.getIdProsOper());
								
								if(!fmatFtExpedienteCibancoLista.isEmpty()) {
									expedientesManejador.guardarExpedienteCibanco(client.getIdProsOper()+"", client.getRfc(), forma.getPago().getFileName(), forma.getPago().getInputStream(),AperturaConstantes.CATEGORIA_DOCUMENTO_L, menu.getUser(), forma.getPago().getFileSize());
						
								}else {
									expedientesManejador.guardarExpediente(client.getIdProsOper()+"", client.getRfc(), forma.getPago().getFileName(), forma.getPago().getInputStream(),AperturaConstantes.CATEGORIA_DOCUMENTO_L, menu.getUser(), forma.getPago().getFileSize());
						
								}
							}else{
								expedientesManejador.guardarExpediente(client.getIdProsOper()+"", client.getRfc(), forma.getPago().getFileName(), forma.getPago().getInputStream(),AperturaConstantes.CATEGORIA_DOCUMENTO_L, menu.getUser(), forma.getPago().getFileSize());
						
							}
							
							
							
							
							
							forma.setMensajeGuardadoArchivo("");
						} else {
							forma.setMensajeGuardadoArchivo("El archivo tiene nombre con caracteres invalidos");
						}
					}
				}
				pagoOperacionManejador.center(forma);			
				tiempo.imprimir();
				
		} else if ("series".equals(forma.getOpera())) {//datos de vehiculos
				RegistroTiempos tiempo = new RegistroTiempos("ACTIVACIONES_DATOS_VEHICULO","CONSULTAR");
				datosVehiculoManejador.center(forma);
				tiempo.imprimir();
		} else if ("descargaPago".equals(forma.getOpera())) {//datos de vehiculos
		
			byte[] fileByteArray = ArchivoUtil.obtenerArregloDeBytes(SiafaConstantes.PATH_SIAFA_PAGOS,forma.getNombrePdfPago());
			subirResponsePDF(forma.getNombrePdfPago(), fileByteArray, response);
			forma.setForward(null);
			
		} else {//consulta
			if(forma.getIdProsOper() != null) {
				forma.setIdProsOper(forma.getIdProsOper().trim());
			}
			
			activaManejador.center(forma);
		}
	
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.actions.SiafaBaseAction#postOperacion(finanmadrid.forms.BaseForm, javax.servlet.http.HttpSession, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse)
	 */
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ActivacionForm forma = (ActivacionForm) baseForm;
		String nombreAseguradora = "";
		forma.setPermiteEmisionMultiple("");

		if(!"".equals(forma.getIdProsOper())){
			VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
			if(vwProsAccesoriosFinanciados != null){
				if(!new Double(0).equals(vwProsAccesoriosFinanciados.getSeguroAuto())){
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", new Long(forma.getIdProsOper()));
					if(prospectoOperaciones.getNombreAseguradora()!= null){
						nombreAseguradora = prospectoOperaciones.getNombreAseguradora();
					}
				}
			}
		}
		forma.setNombreAseguradoraTxt(nombreAseguradora);
		
		session.setAttribute("bean", forma.getOper());
		request.setAttribute("lstDatos", activaManejador.creaVista(forma.getLisOperaActBean()));
		seteoCombos(forma);
	}
	
	
	/**
	 * Corrije error en diferencia de cotizacion vs tabla de amortizacion definitiva
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void setearMensualidad(Long idProsOper) throws FinanMadridException{
		
		 Operaciones operacionesFinal =(Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
		 if(operacionesFinal!=null){
			 	 VwProsVehiculoCotizacion vwProsVehiculoCotizacion =(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ?", idProsOper);

				 //List<VariantesExtra> variantesExtraLista = (List<VariantesExtra>) siafaManejador.findByProperties(VariantesExtra.class, "id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
				 //if(!variantesExtraLista.isEmpty()){
						Double mensualidadAmortizacion = 0.0;
						List<Amortizaciones> consultalist = (List<Amortizaciones>) siafaManejador.findByProperties(Amortizaciones.class, "id.operaciones.idOper = ? order by id.numeroRecibo asc  ",operacionesFinal.getIdOper());
						for (Amortizaciones element : consultalist) {
							if(!SiafaConstantes.UNO_LONG.equals(element.getNumeroRecibo())  ){
								if(!new Long(consultalist.size()).equals(element.getNumeroRecibo()) ){
									if(new Double(0.0).equals(element.getExtra())){
										mensualidadAmortizacion = element.getAmortizacion()+element.getExtra()+element.getInteres()+element.getIva();
										break;
									}
								}
						    }
						}
						  //Operaciones operaciones =(Operaciones) findUniqueByProperties(Operaciones.class, "idOper = ?", idOper);
						  operacionesFinal.setMensualidad(mensualidadAmortizacion);
						  siafaManejador.guardar(operacionesFinal);
						  
						  Cotizaciones cotizaciones =(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ?", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
						  cotizaciones.setMensualidad(mensualidadAmortizacion);
						  siafaManejador.guardar(cotizaciones);
				 //}
				
		 }
		
	}
	
	
	
	private void rmBean(ActivacionForm bean) {
		bean.setIdProsOper("");
		bean.setTxtNombre("");
		bean.setTxtPaterno("");
		bean.setTxtMaterno("");
		bean.setTxtContrato("");

		bean.setTxtSerie("");
		bean.setTxtMotor("");
		bean.setTxtPlaca("");
		bean.setFecFirma("");
		bean.setTxtFactura("");
		bean.setFechaVigenciaPoliza("");
		bean.setOpera("");
	}

	private void cargarCombos(ActivacionForm forma)throws FinanMadridException{
		try {
			forma.setListaAseguradoras(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfTCatAseguradoras.class, "idAseguradora", "descripcion"));
			forma.setListaOrigenExterno(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfCatOrigenSeguroExterno.class, "idOrigenSeguroExterno", "descripcion"));
			forma.setListaBrokerExterno(catalogosManejador.getCatalogoComoClaveDescripcion(FmatfCatBrokerSeguroExterno.class, "idBrokerSeguroExterno", "descripcion"));
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setearTipoBroker(ActivacionForm forma, Long idProsOper)throws FinanMadridException{
		try {
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", idProsOper);
			forma.setIdTipoBroker(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setearIdCotizacion(ActivacionForm forma, Long idProsOper)throws FinanMadridException{
		try {
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			forma.setIdCotizacion(vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void seteoCombos(ActivacionForm forma)throws FinanMadridException{
		try {
			if(!forma.getIdProsOper().equals("")){
				Operaciones operacion= (Operaciones)siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
				if(operacion != null){
					if(operacion.getFmatfTCatAseguradoras() != null){
						if(operacion.getFmatfTCatAseguradoras().getIdAseguradora()!= null){
							forma.setComboAseguradoras(operacion.getFmatfTCatAseguradoras().getIdAseguradora());
						}
					}
				}
			}

			if(!"".equals(forma.getIdProsOper()) ){
				Operaciones operacion= (Operaciones)siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
				if(operacion != null){
					if(operacion.getPoliza()!=null){
						forma.setPolizaSeguro(operacion.getPoliza());
					}
				}
			}

			
			if(!"".equals(forma.getIdProsOper()) ){
				FmatfTSeguroExterno fmatfTSeguroExterno= (FmatfTSeguroExterno)siafaManejador.findUniqueByProperties(FmatfTSeguroExterno.class, "prospectoOperaciones.idProsOper = ? ", new Long(forma.getIdProsOper()));
				
				if(fmatfTSeguroExterno != null ){
					if(fmatfTSeguroExterno.getFmatfTCatAseguradoras()!=null){
						forma.setComboAseguradoras(fmatfTSeguroExterno.getFmatfTCatAseguradoras().getIdAseguradora());
					}
					if(fmatfTSeguroExterno.getFmatfCatBrokerSeguroExterno()!=null){
						forma.setComboBrokerExterno(fmatfTSeguroExterno.getFmatfCatBrokerSeguroExterno().getIdBrokerSeguroExterno());
					}
					if(fmatfTSeguroExterno.getFmatfCatOrigenSeguroExterno()!=null){
						forma.setComboOrigenExterno(fmatfTSeguroExterno.getFmatfCatOrigenSeguroExterno().getIdOrigenSeguroExterno());
					}
				}
				
				FmatfTCotizacionSeguro fmatfTCotizacionSeguro = segurosManejador.obtenerUltimaCotizacionSeguro(new Long(forma.getIdProsOper()), 1L);
				if (fmatfTCotizacionSeguro != null){
					forma.setDerechoPolExterno(fmatfTCotizacionSeguro.getDerechoPoliza()==null?0.0:fmatfTCotizacionSeguro.getDerechoPoliza());
					forma.setPrimaNetaExterno(fmatfTCotizacionSeguro.getPrimaNeta()==null?0.0:fmatfTCotizacionSeguro.getPrimaNeta());
					forma.setIvaPrimaExterno(fmatfTCotizacionSeguro.getIva()==null?00.0:fmatfTCotizacionSeguro.getIva());
				}else{
					forma.setDerechoPolExterno(0.0);
					forma.setPrimaNetaExterno(0.0);
					forma.setIvaPrimaExterno(0.0);
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	/**
	 * En caso de ser verdadero[no emitimos poliza; debido a que las personas morales no tienen poliza de vida y si es externa la cotizacion, tampoco poliza de auto]
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	private boolean consultaPersonaMoralSinAccesorioVehiculo(Long idProsOper)throws FinanMadridException{
		VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
		ResidenciaMovtosCotizacion residenciaMovtosCotizacion3 = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = 3 ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
			if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
				if(residenciaMovtosCotizacion3 == null){
					return true;
				}
			}
		return false;
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @param poliza
	 */
	private void guardarPolizasAutoVida(Long idProsOper, String poliza){
		try {
			Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ",idProsOper );
			operaciones.setPoliza(poliza);
			siafaManejador.guardar(operaciones);
			
			VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			if(vwProsVehiculoCotizacion!=null){
				if(vwProsVehiculoCotizacion.getCotizaciones()!=null){
					FmatfTRefPolizas fmatfTRefPolizas= (FmatfTRefPolizas) siafaManejador.findUniqueByProperties(FmatfTRefPolizas.class, "id.cotizaciones.idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					fmatfTRefPolizas.setRefPoliza(idProsOper.toString());
					siafaManejador.guardar(fmatfTRefPolizas);
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	
	/**
	 * Valida que las solicitudes fisicas tengan capturada el tipo identificacion en titulares y avales
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	public boolean getValidarIdentificacion(Long idProsOper) throws FinanMadridException {
		try {
			boolean banderaValida = false;
			
		  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, 
				  "idProsOper = ? ",idProsOper);
			
		  if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
			  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
					  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 10 " +
					  "and statusActivo = 'S' and id.idAccesorio in (1,2,3,4,343,344,345,347,348,12) and id.idPersona = ? ", idProsOper,vwClientesProspecto.getIdPersona());
			  
			  	     if(prospecto != null){
						  banderaValida = false;
					  }else{
						  return banderaValida = true;
					  }
				  
					List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
							, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
					if(!vwAvalesProspectoList.isEmpty()){
						for (VwConsultaAvales element : vwAvalesProspectoList) {
							if(element.getId().getIdPersona() != null){
								
							  Prospecto prospectoAval = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
									  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 10 " +
									  "and statusActivo = 'S' and id.idAccesorio in (1,2,3,4,343,344,345,347,348,12) and id.idPersona = ? ", 
									  idProsOper,element.getId().getIdPersona());
							  
							  	     if(prospectoAval != null){
										  banderaValida = false;
									  }else{
										  return banderaValida = true;
									  }
							}
						}
					}		  
		  }else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
			  
			  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
					  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 10 " +
					  "and statusActivo = 'S' and id.idAccesorio in (1,2,3,4,343,344,345,347,348,12) and id.idPersona = ? ", idProsOper,vwClientesProspecto.getIdPersona());
			  
			  	     if(prospecto != null){
						  banderaValida = false;
					  }else{
						  return banderaValida = true;
					  }
				  
					List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
							, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
					if(!vwAvalesProspectoList.isEmpty()){
						for (VwConsultaAvales element : vwAvalesProspectoList) {
							if(element.getId().getIdPersona() != null){
								
							  Prospecto prospectoAval = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
									  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 10 " +
									  "and statusActivo = 'S' and id.idAccesorio in (1,2,3,4,343,344,345,347,348,12) and id.idPersona = ? ", 
									  idProsOper,element.getId().getIdPersona());
							  
							  	     if(prospectoAval != null){
										  banderaValida = false;
									  }else{
										  return banderaValida = true;
									  }
							}
						}
					}		
			  
		  }
			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	/**
	 * valida la captura obligatoria de propietario real en cada accionista
	 * @param idProsOper
	 * @return
	 */
	@SuppressWarnings({"unchecked" })
	private boolean validarMoralesPropietarioReal(Long idProsOper){
		try {
			boolean banderaValida = false;
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, 
					"prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(SiafaConstantes.DOS_LONG.equals(vwClientesProspecto.getTp())){
				ConsultaAccionistasPldSqlFilter consultaAccionistasPldSqlFilter =new ConsultaAccionistasPldSqlFilter(idProsOper,TipoCadenasRegimenMoral.FULL_LOTE.getDescripcion());
				List <SqlAccionistasPld> listaAccionistas = (List <SqlAccionistasPld>) filterService.findBySqlFilter(consultaAccionistasPldSqlFilter);
				if(!listaAccionistas.isEmpty()){
						for (SqlAccionistasPld element : listaAccionistas) {
							if(element.getTipoPropietarioReal() == null){
								banderaValida = true;
								break;
							}
						}
				}
			}

			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private boolean validarMoralesFormularioPropietarioReal(Long idProsOper){
		try {
			boolean banderaValida = false;
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, 
					"prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(SiafaConstantes.DOS_LONG.equals(vwClientesProspecto.getTp())){
				ConsultaAccionistasPldSqlFilter consultaAccionistasLoteUnoPldSqlFilter =new ConsultaAccionistasPldSqlFilter(idProsOper,TipoCadenasRegimenMoral.PRIMER_LOTE.getDescripcion());
				List <SqlAccionistasPld> listaAccionistasLoteUno = (List <SqlAccionistasPld>) filterService.findBySqlFilter(consultaAccionistasLoteUnoPldSqlFilter);
				if(!listaAccionistasLoteUno.isEmpty()){
						for (SqlAccionistasPld element : listaAccionistasLoteUno) {
							if(element!=null){
									FmatfTFormatoUnicoMoral fmatfTFormatoUnicoMoral = (FmatfTFormatoUnicoMoral)siafaManejador.findUniqueByProperties(FmatfTFormatoUnicoMoral.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? ",idProsOper,element.getIdPersona());
									if(fmatfTFormatoUnicoMoral == null){
										banderaValida = true;
										break;
									}
							}
						}
				}else{
					
					ConsultaAccionistasPldSqlFilter consultaAccionistasLoteDosPldSqlFilter = new ConsultaAccionistasPldSqlFilter(idProsOper,TipoCadenasRegimenMoral.SEGUNDO_LOTE.getDescripcion());
					List <SqlAccionistasPld> listaAccionistasLoteDos = (List <SqlAccionistasPld>) filterService.findBySqlFilter(consultaAccionistasLoteDosPldSqlFilter);
					if(!listaAccionistasLoteDos.isEmpty()){
						for (SqlAccionistasPld element : listaAccionistasLoteDos) {
							if(element!=null){
								if(element.getParticipacionPorcentaje() >= 25){
									FmatfTFormatoUnicoMoral fmatfTFormatoUnicoMoral = (FmatfTFormatoUnicoMoral)siafaManejador.findUniqueByProperties(FmatfTFormatoUnicoMoral.class, "prospectoOperaciones.idProsOper = ? and fisicas.idPersona = ? ",idProsOper,element.getIdPersona());
									if(fmatfTFormatoUnicoMoral == null){
										banderaValida = true;
										break;
									}
								}
							}							
						}
					}
					
					
					
				}
				
				
				
			}

			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	/**
	 * valida que se elija un seguro interno de auto con el nombre de la aseguradora en la cotizacion
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean getValidaAseguradora(Long idProsOper) throws FinanMadridException {
		boolean bandera = false;
		
		ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones)siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",idProsOper);

		VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion)siafaManejador.findUniqueByProperties
		(VwProsVehiculoCotizacion.class, "idProsOper = ? ",idProsOper);
		
		ResidenciaMovtosCotizacion residenciaMovtosCotizacion = (ResidenciaMovtosCotizacion)siafaManejador.findUniqueByProperties
		(ResidenciaMovtosCotizacion.class, "id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(), SiafaConstantes.TRES_LONG);
		
		if(residenciaMovtosCotizacion !=null){
			if(residenciaMovtosCotizacion.getId() !=null){
				if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios() !=null){
					if(residenciaMovtosCotizacion.getId().getCatOpcionesAccesorios().getIdOpcionAccesorio() !=null){
						if(prospectoOperaciones!= null){
							if(prospectoOperaciones.getNombreAseguradora()==null){
								return true;
							}
						}
					}
				}
			}
		}

		return bandera;
	}
	
	/**
	 * valida al menos 1 beneficiario en la apertura para personas fisicas
	 * @param idProsOper
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private boolean validarFisicasBeneficiarioVida(Long idProsOper){
		try {
			boolean banderaValida = false;
			
			VwClientesProspecto vwclientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",idProsOper);
			if(SiafaConstantes.UNO_LONG.equals(vwclientesProspecto.getTp())){
				List<Prospecto> prospectoNuevoLista = (List<Prospecto>) siafaManejador.
				findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio in (19) and statusActivo = 'S' ", idProsOper);
				if(prospectoNuevoLista.isEmpty()){
					banderaValida = true;
				}
			}
			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * valida la existencia de la captura de pld apertura, con respecto al minimo de lo requerido
	 * @param idProsOper
	 * @return
	 */
	private boolean validarPldApertura(Long idProsOper){
		try {
			boolean banderaValida = false;
			
			VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ",idProsOper);

			if(SiafaConstantes.UNO_LONG.equals(vwClientesProspecto.getTp())){
				FmatfTPldApertura fmatfTPldApertura = (FmatfTPldApertura) siafaManejador.findUniqueByProperties(FmatfTPldApertura.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
				if(fmatfTPldApertura == null){
					banderaValida = true;
				}
				
			}
			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	
	/**
	 * valida la captura del tipo de comprobante de domicilio para personas fisicas
	 * 
	 * @param idProsOper
	 * @return
	 */
	@SuppressWarnings("unchecked")
	private boolean validarTipoComprobanteDomicilio(Long idProsOper){
		try {
			boolean banderaValida = false;
			
		  VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, 
				  "idProsOper = ? ",idProsOper);
			
		  if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
			  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
					  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 10 " +
					  "and statusActivo = 'S' and id.idAccesorio in (700,701,702,703,704,705,13,14) and id.idPersona = ? ", idProsOper,vwClientesProspecto.getIdPersona());
			  
			  	     if(prospecto != null){
						  banderaValida = false;
					  }else{
						  return banderaValida = true;
					  }
				  
					List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
							, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
					if(!vwAvalesProspectoList.isEmpty()){
						for (VwConsultaAvales element : vwAvalesProspectoList) {
							if(element.getId().getIdPersona() != null){
								
							  Prospecto prospectoAval = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
									  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 10 " +
									  "and statusActivo = 'S' and id.idAccesorio in (700,701,702,703,704,705) and id.idPersona = ? ", 
									  idProsOper,element.getId().getIdPersona());
							  
							  	     if(prospectoAval != null){
										  banderaValida = false;
									  }else{
										  return banderaValida = true;
									  }
							}
						}
					}		  
		  }else if(TipoPersona.MORAL.getId().equals(vwClientesProspecto.getTp())){
			  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
					  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 10 " +
					  "and statusActivo = 'S' and id.idAccesorio in (700,701,702,703,704,705,13,14) and id.idPersona = ? ", idProsOper,vwClientesProspecto.getIdPersona());
			  
			  	     if(prospecto != null){
						  banderaValida = false;
					  }else{
						  return banderaValida = true;
					  }
				  
					List<VwConsultaAvales> vwAvalesProspectoList = (List<VwConsultaAvales>) siafaManejador.findByProperties(VwConsultaAvales.class 
							, "id.idProsOper = ? and id.statusActivo = 'S' order by id.idPersona asc  ",idProsOper);
					if(!vwAvalesProspectoList.isEmpty()){
						for (VwConsultaAvales element : vwAvalesProspectoList) {
							if(element.getId().getIdPersona() != null){
								
							  Prospecto prospectoAval = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, 
									  "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 10 " +
									  "and statusActivo = 'S' and id.idAccesorio in (700,701,702,703,704,705,13,14) and id.idPersona = ? ", 
									  idProsOper,element.getId().getIdPersona());
							  
							  	     if(prospectoAval != null){
										  banderaValida = false;
									  }else{
										  return banderaValida = true;
									  }
							}
						}
					}
		  }
			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	/**
	 * valida los 4 campos de la forma para que se llenen en caso de tener un seguro externo
	 * @param idProsOper
	 * @param forma
	 * @return
	 */
	private boolean validarSeguroExterno(Long idProsOper, ActivacionForm forma){
		try {
			boolean banderaValida = false;
			
			if("doctos".equals(forma.getOpera())){
				if("saveSign".equals(forma.getOp())){
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class,"idProsOper = ? ",idProsOper);
					ResidenciaMovtosCotizacion residenciaMovtosCotizacion = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class,"id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(),AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc());
					if(residenciaMovtosCotizacion != null){
						if(SiafaConstantes.CERO_LONG.equals(forma.getComboAseguradoras()) || 
								SiafaConstantes.CERO_LONG.equals(forma.getComboBrokerExterno())  ||  
								SiafaConstantes.CERO_LONG.equals(forma.getComboOrigenExterno()) ||
								"".equals(forma.getFechaVigenciaPoliza())    ){
							banderaValida = true;

						}
					}
					
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
					if(prospectoOperaciones != null){
						if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
							if(SiafaConstantes.CERO_LONG.equals(forma.getComboAseguradoras()) || 
									SiafaConstantes.CERO_LONG.equals(forma.getComboBrokerExterno())  ||  
										SiafaConstantes.CERO_LONG.equals(forma.getComboOrigenExterno()) ||
											"".equals(forma.getFechaVigenciaPoliza())    ){
								banderaValida = true;

							}							
						}
					}
					
					
				}
			}
			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	/**
	 * valida los 4 campos de la forma para que se llenen en caso de tener un seguro externo
	 * @param idProsOper
	 * @param forma
	 * @return
	 */
	private boolean validarDatosPrima(Long idProsOper, ActivacionForm forma){
		try {
			boolean banderaValida = false;
			
			if("doctos".equals(forma.getOpera())){
				if("saveSign".equals(forma.getOp())){
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
					if(prospectoOperaciones != null){
						if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
							if(SiafaConstantes.CERO_LONG.equals(forma.getComboAseguradoras()) || 
									SiafaConstantes.CERO_LONG.equals(forma.getComboBrokerExterno())  ||  
										SiafaConstantes.CERO_LONG.equals(forma.getComboOrigenExterno()) ||
											"".equals(forma.getFechaVigenciaPoliza())    ){
								banderaValida = true;

							}							
						}
					}
					//si es distinto  de origen 1 - Externo 
					// o si es distinto de broker 1- Murguia
					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class,"idProsOper = ? ",idProsOper);
					ResidenciaMovtosCotizacion residenciaMovtosCotizacion = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class,"id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(),AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc());
					if(residenciaMovtosCotizacion != null){
						if((forma.getPrimaNetaExterno()!=0.0 || forma.getDerechoPolExterno()!=0.0 || forma.getIvaPrimaExterno() !=0.0)){ //si tiene monto capturado 
								if(!"11".equals(forma.getComboOrigenExterno().toString()+forma.getComboBrokerExterno().toString()))
								banderaValida = true;

						}
						if(forma.getPrimaNetaExterno()==0.0 && forma.getDerechoPolExterno()==0.0 && forma.getIvaPrimaExterno()==0.0)//si prima neta viene vacio
							if("11".equals(forma.getComboOrigenExterno().toString()+forma.getComboBrokerExterno().toString()))
								banderaValida = true;
					}
					

					
					
				}
			}
			return banderaValida;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	/**
	 * guarda la nueva entidad de seguro externo
	 * @param idProsOper
	 * @param forma
	 */
	private void guardarDatosSeguroExterno(Long idProsOper, ActivacionForm forma){
		try {
			
			if("doctos".equals(forma.getOpera())){
				if("saveSign".equals(forma.getOp())){

					VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class,"idProsOper = ? ",idProsOper);
					ResidenciaMovtosCotizacion residenciaMovtosCotizacion = (ResidenciaMovtosCotizacion) siafaManejador.findUniqueByProperties(ResidenciaMovtosCotizacion.class,"id.cotizaciones.idCotizacion = ? and id.catOpcionesAccesorios.idOpcionAccesorio = ? ",vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion(),AccesoriosFinanciados.SEGURO_ESPECIAL.getIdAcc());
					if(residenciaMovtosCotizacion != null){
						
							FmatfTSeguroExterno fmatfTSeguroExterno= (FmatfTSeguroExterno)siafaManejador.findUniqueByProperties(FmatfTSeguroExterno.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
							if(fmatfTSeguroExterno != null){
								fmatfTSeguroExterno.setFmatfTCatAseguradoras(new FmatfTCatAseguradoras(forma.getComboAseguradoras()));
								fmatfTSeguroExterno.setFmatfCatBrokerSeguroExterno(new FmatfCatBrokerSeguroExterno(forma.getComboBrokerExterno()));
								fmatfTSeguroExterno.setFmatfCatOrigenSeguroExterno(new FmatfCatOrigenSeguroExterno(forma.getComboOrigenExterno()));
								fmatfTSeguroExterno.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
								fmatfTSeguroExterno.setCatUsuarios(new CatUsuarios(forma.getUser().getIdUsuario()));
								fmatfTSeguroExterno.setFecha(new Date());
								siafaManejador.guardar(fmatfTSeguroExterno);
							}else{
								FmatfTSeguroExterno fmatfTSeguroExternoVacio = new FmatfTSeguroExterno();
								fmatfTSeguroExternoVacio.setFmatfTCatAseguradoras(new FmatfTCatAseguradoras(forma.getComboAseguradoras()));
								fmatfTSeguroExternoVacio.setFmatfCatBrokerSeguroExterno(new FmatfCatBrokerSeguroExterno(forma.getComboBrokerExterno()));
								fmatfTSeguroExternoVacio.setFmatfCatOrigenSeguroExterno(new FmatfCatOrigenSeguroExterno(forma.getComboOrigenExterno()));
								fmatfTSeguroExternoVacio.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
								fmatfTSeguroExternoVacio.setCatUsuarios(new CatUsuarios(forma.getUser().getIdUsuario()));
								fmatfTSeguroExternoVacio.setFecha(new Date());
								siafaManejador.guardar(fmatfTSeguroExternoVacio);
							}
							
							FmatfTCotizacionSeguro fmatfTCotizacionSeguro = segurosManejador.obtenerUltimaCotizacionSeguro(idProsOper, 1L);
							if (fmatfTCotizacionSeguro != null){
								fmatfTCotizacionSeguro.setPrimaNeta(forma.getPrimaNetaExterno());
								fmatfTCotizacionSeguro.setDerechoPoliza(forma.getDerechoPolExterno());
								fmatfTCotizacionSeguro.setIva(forma.getIvaPrimaExterno());
								siafaManejador.guardar(fmatfTCotizacionSeguro);
							}else{
								
							}
							
							
					}
						
					
					ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class,"idProsOper = ? ",idProsOper);
					if(prospectoOperaciones != null){
						if(AperturaConstantes.SEGURO_GRATIS.equals(prospectoOperaciones.getSeguroGratis())){
						
							FmatfTSeguroExterno fmatfTSeguroExterno= (FmatfTSeguroExterno)siafaManejador.findUniqueByProperties(FmatfTSeguroExterno.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
							if(fmatfTSeguroExterno != null){
								fmatfTSeguroExterno.setFmatfTCatAseguradoras(new FmatfTCatAseguradoras(forma.getComboAseguradoras()));
								fmatfTSeguroExterno.setFmatfCatBrokerSeguroExterno(new FmatfCatBrokerSeguroExterno(forma.getComboBrokerExterno()));
								fmatfTSeguroExterno.setFmatfCatOrigenSeguroExterno(new FmatfCatOrigenSeguroExterno(forma.getComboOrigenExterno()));
								fmatfTSeguroExterno.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
								fmatfTSeguroExterno.setCatUsuarios(new CatUsuarios(forma.getUser().getIdUsuario()));
								fmatfTSeguroExterno.setFecha(new Date());
								siafaManejador.guardar(fmatfTSeguroExterno);
							}else{
								FmatfTSeguroExterno fmatfTSeguroExternoVacio = new FmatfTSeguroExterno();
								fmatfTSeguroExternoVacio.setFmatfTCatAseguradoras(new FmatfTCatAseguradoras(forma.getComboAseguradoras()));
								fmatfTSeguroExternoVacio.setFmatfCatBrokerSeguroExterno(new FmatfCatBrokerSeguroExterno(forma.getComboBrokerExterno()));
								fmatfTSeguroExternoVacio.setFmatfCatOrigenSeguroExterno(new FmatfCatOrigenSeguroExterno(forma.getComboOrigenExterno()));
								fmatfTSeguroExternoVacio.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
								fmatfTSeguroExternoVacio.setCatUsuarios(new CatUsuarios(forma.getUser().getIdUsuario()));
								fmatfTSeguroExternoVacio.setFecha(new Date());
								siafaManejador.guardar(fmatfTSeguroExternoVacio);
							}
							
						}
					}
					
					
					
			
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	/**
	 * determina si la cotizacion tiene un iva differente al configurado en la tabla de iva historico
	 * @param idProsOper
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private boolean validarIvaHomologado(Long idProsOper)throws FinanMadridException, ValidationException{
		try {
			
			VwProsVehiculoCotizacion vehiculoCotizacion = (VwProsVehiculoCotizacion)siafaManejador.findById(idProsOper, VwProsVehiculoCotizacion.class);
			Long cveIva = (Long) siafaManejador.findUniqueByProperties(Cotizaciones.class, UniqueOperation.max("catIva.cveIva"), "idCotizacion = ?", vehiculoCotizacion.getCotizaciones().getIdCotizacion());
			impuestosManejador.validarVigenciaIVA(cveIva, new Date());
			return false;
			
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","Al activar operacion");
		}
	}
	
	/**
	 * determina si existe el numero de serie y motor
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	private boolean validarDatosVehiculo(Long idProsOper)throws FinanMadridException, ValidationException{
		boolean banderaValida = false;
		try {
			VwProsVehiculoCotizacion vehiculoCotizacion = (VwProsVehiculoCotizacion)siafaManejador.findById(idProsOper, VwProsVehiculoCotizacion.class);
			Vehiculos vehiculos = (Vehiculos)siafaManejador.findById(vehiculoCotizacion.getVehiculos().getIdVehiculo() ,  Vehiculos.class);
			if(vehiculos != null){
				
				if("".equals(vehiculos.getSerie())){
					banderaValida = true;
				}
				if(vehiculos.getSerie() == null){
					banderaValida = true;
				}
				
				if("".equals(vehiculos.getNumMotor())){
					banderaValida = true;
				}
				if(vehiculos.getNumMotor() == null){
					banderaValida = true;
				}
				
				
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","validarDatosVehiculo");
		}
		return banderaValida;
	}
	
	
	private boolean validarTraspasoSubprime(Long idProsOper)throws FinanMadridException, ValidationException{
		boolean banderaValida = false;
		try {
			
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_TRASPASAR_SOLICITUDES_SUBPRIME);
			if("ACTIVO".equals(catParametros.getValor())) {
				FmatFtControlSubprime fmatFtControlSubprime = (FmatFtControlSubprime) siafaManejador.findUniqueByProperties(FmatFtControlSubprime.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);

				if(fmatFtControlSubprime != null) {
					
					Prospecto prospectoDomicilio =(Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and "
							+ "id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S' and id.catRoles.idRol = 1 ", idProsOper);
					if(prospectoDomicilio!= null) {
						
						Domicilios domicilios =(Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", prospectoDomicilio.getId().getIdAccesorio());
						if(domicilios != null) {
							if(domicilios.getColonia() == null || domicilios.getCp() == null || domicilios.getCatEstados() == null || domicilios.getCatCiudades() == null ) {
								banderaValida = true;
							}
						}else {
							banderaValida = true;
						}
						
					}else {
						banderaValida = true;
					}
					
					
					Prospecto prospectoEmpleos =(Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and "
							+ "id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S'  and id.catRoles.idRol = 1 ", idProsOper);
					if(prospectoEmpleos != null) {
						
						Prospecto prospectoDomicilioEmpleos =(Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and "
								+ "id.catAccesorios.tipoAccesorio = 1 and id.catRoles.idRol = 6 and id.idPersona = ? and statusActivo = 'S'",idProsOper, prospectoEmpleos.getId().getIdAccesorio());
						if(prospectoDomicilioEmpleos != null) {
							
							Domicilios domiciliosEmpleo =(Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", prospectoDomicilioEmpleos.getId().getIdAccesorio());
							if(domiciliosEmpleo != null) {
								if(domiciliosEmpleo.getColonia() == null || domiciliosEmpleo.getCp() == null || domiciliosEmpleo.getCatEstados() == null || domiciliosEmpleo.getCatCiudades() == null ) {
									banderaValida = true;
								}
							}else {
								banderaValida = true;
							}
						}else {
							banderaValida = true;
						}
					
					}else {
						banderaValida = true;
					}
					

					Prospecto prospectoProspectosVehiculos =(Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and "
							+ "id.catAccesorios.tipoAccesorio = 14 and statusActivo = 'S'", idProsOper);
					if(prospectoProspectosVehiculos != null) {
						Vehiculos vehiculos =(Vehiculos) siafaManejador.findUniqueByProperties(Vehiculos.class, "idVehiculo = ? ", prospectoProspectosVehiculos.getId().getIdAccesorio());
						if(vehiculos == null) {
							banderaValida = true;
						}
						
					}else {
						banderaValida = true;
					}
				}
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","validarTraspasoSubprime");
		}
		return banderaValida;
	}
	
	
	private boolean validarEdadParaSeguroVida(Long idProsOper)throws FinanMadridException, ValidationException{
		boolean banderaValida = false;
		try {
			CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_EDAD_SEGURO_VIDA);
			if("ACTIVO".equals(catParametros.getValor())) {
				if(segurosManejador.validarEdadParaSeguroVida(idProsOper)) {
					banderaValida = true;
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","validarEdadParaSeguroVida");
		}
		return banderaValida;
	}
	
	private boolean validarNivelFacultado(Long idProsOper)throws FinanMadridException, ValidationException{
		boolean banderaValida = false;
		try {
		CatParametros catParametrosAprobacion = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);
		if("ACTIVO".equals(catParametrosAprobacion.getValor())) {
			if(idProsOper != null) {
				VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ? ", idProsOper);
				if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {

					FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) 
					siafaManejador.findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
					
				    VwProsVehiculoCotizacion vwProsVehiculoCotizacion = 
						(VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", idProsOper);
					Cotizaciones cotizaciones = 
						(Cotizaciones) siafaManejador.findUniqueByProperties(Cotizaciones.class, "idCotizacion = ? ", vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());
					CondicionesTarifa condicionesTarifa = 
						(CondicionesTarifa) siafaManejador.findUniqueByProperties(CondicionesTarifa.class, "idCondicion = ? ", cotizaciones.getCondicionesTarifa().getIdCondicion());
					@SuppressWarnings("unchecked")
					List<RelTarifaVariante> relTarifaVarianteList = (List<RelTarifaVariante>) siafaManejador.findByProperties(RelTarifaVariante.class
							, "id.cveTarifa = ? and id.catVariantes.idVariante = 4  ",condicionesTarifa.getCatTarifas().getCveTarifa());
					if(!relTarifaVarianteList.isEmpty()){
						if(fmatFtScoringTripartito != null) {
							if(fmatFtScoringTripartito.getVoBoNivelFacultado() == null) {
									banderaValida = true;
							}
						}
					}
				}	
			}
		}

		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general","validarNivelFacultado");
		}
		return banderaValida;
	}
	
	public void setEmisionWsManejador(EmisionWsManejador emisionWsManejador) {
		this.emisionWsManejador = emisionWsManejador;
	}
	public void setActivaManejador(ActivaManejador activaManejador) {
		this.activaManejador = activaManejador;
	}
	public void setImpresionManejador(ImpresionService impresionManejador) {
		this.impresionManejador = impresionManejador;
	}
	public void setPagoOperacionManejador(PagoOperacionesService pagoOperacionManejador) {
		this.pagoOperacionManejador = pagoOperacionManejador;
	}
	public void setDatosVehiculoManejador(DatosVehiculoActivacionService datosVehiculoManejador) {
		this.datosVehiculoManejador = datosVehiculoManejador;
	}
	public void setCatalogosManejador(CatalogosService catalogosManejador) {
		this.catalogosManejador = catalogosManejador;
	}

	public void setExpedientesManejador(ExpedientesService expedientesManejador) {
		this.expedientesManejador = expedientesManejador;
	}

	public void setActivacionManejador(ActivacionService activacionManejador) {
		this.activacionManejador = activacionManejador;
	}

	public void setMultiCotizadorWsMurguiaManejador(
			MultiCotizadorWsMurguiaService multiCotizadorWsMurguiaManejador) {
		this.multiCotizadorWsMurguiaManejador = multiCotizadorWsMurguiaManejador;
	}

	public void setSegurosManejador(SegurosService segurosManejador) {
		this.segurosManejador = segurosManejador;
	}
	public FilterService getFilterService() {
		return filterService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setImpuestosManejador(ImpuestosService impuestosManejador) {
		this.impuestosManejador = impuestosManejador;
	}

	public void setValidacionExpedienteManejador(ValidacionExpedienteService validacionExpedienteManejador) {
		this.validacionExpedienteManejador = validacionExpedienteManejador;
	}
	
}
