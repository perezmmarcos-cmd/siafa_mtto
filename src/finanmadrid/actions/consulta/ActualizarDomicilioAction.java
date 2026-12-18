package finanmadrid.actions.consulta;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessages;
import org.fmm.logger.RegistroTiempos;
import org.hibernate.criterion.Order;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.apertura.consultas.AperturaConsultaService;
import finanmadrid.dominio.consultas.ActualizarDomicilioManejador;
import finanmadrid.dominio.pucbuc.PucBucWsManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.consulta.ActualizarDomicilioForm;
import finanmadrid.persistencia.DAO.DomiciliosDAO;
import finanmadrid.persistencia.ext.dao.DomiciliosExtDAO;
import finanmadrid.persistencia.pojo.CatEstados;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatSituacionVivienda;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Empleos;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTpldValidacion;
import finanmadrid.persistencia.pojo.InfJuridica;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.RelAccFinanProv;
import finanmadrid.persistencia.pojo.RelPagoProveedor;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.VwProsAccesoriosFinanciados;
import finanmadrid.persistencia.pojo.VwProsVehiculoCotizacion;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;
import finanmadrid.persistencia.pojo.pucBuc.DatosClienteAltaPucResp;
import finanmadrid.persistencia.pojo.pucBuc.TokenPucRes;
import finanmadrid.persistencia.servicios.FilterService;

public class ActualizarDomicilioAction extends SiafaBaseAction{
	private static Log log = LogFactory.getLog(ActualizarDomicilioAction.class);
	private ActualizarDomicilioManejador actualizarDomicilioManejador; 
	
	private PucBucWsManejador  pucBucWsManejador;
	@SuppressWarnings("unused")
	private ServerClientLocator serverClientLocator;
	@SuppressWarnings("unused")
	private FilterService filterService;
	private AperturaConsultaService aperturaConsultaManejador;

	
	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm bform, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ActualizarDomicilioForm form = (ActualizarDomicilioForm) bform;	
		log.info("Usuario:"+form.getUser().getUsuario()+" - Ingreso a Pantalla de Actualización de Telefono, Domicilio, Correo ...");		
		
		actualizarDomicilioManejador.getCatalogaError().setErrores(new ActionErrors());
		actualizarDomicilioManejador.getCatMensaje().setMensajes(new ActionMessages());
		
		if (form.getOp() != null) {
			
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", form.getIdProsOper());
			RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ? ", form.getUser().getIdUsuario());
			
			if (form.getOp().equals("ACTUALIZA")){
				
				
				RegistroTiempos tiempo = new RegistroTiempos("DOMICILIO_TELEF_CORREO","ACTUALIZAR");
				tiempo.start();
				
				
				if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
					actualizarDomicilioManejador.validaGuarda(form);
				}else {
					
					if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
						if(validarCambioCpDomiTitular(form.getTxtCp_mod(), form.getIdProsOper())) {
							actualizarDomicilioManejador.validaGuarda(form);
							form.setMensajeExitoProceso("Se guardaron los datos...");
						}else {
							form.setMensajeExitoProceso("No se puede actualizar el domicilio cuando cambias el cp ...");
						}
					}else {
						form.setMensajeExitoProceso("No es un contrato IMPRESO...");

					}
				}
	
				tiempo.detener();
				tiempo.imprimir();
				
				CatParametros catParametrosA = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SWITCH_PUC_BUC);
				if("ACTIVO".equals(catParametrosA.getValor())){
				
						boolean calificaionRiesgo =false;
						List<FmatfTpldValidacion> fmatfTpldValidacionList = (List<FmatfTpldValidacion>) siafaManejador.findByProperties
						(FmatfTpldValidacion.class,"prospectoOperaciones.idProsOper = ? ",form.getIdProsOper());

						if(!fmatfTpldValidacionList.isEmpty()){
							for (FmatfTpldValidacion element : fmatfTpldValidacionList) {
								if(element.getFmatfTcatClasificacionRies()!=null){
									if(element.getFmatfTcatClasificacionRies().getIdClasificacion()!=null){
										calificaionRiesgo =true;
									}
								}
								
							}
						}
						if(calificaionRiesgo==false){
							
							CatParametros catParametrosB = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_PUC_BUC_ASESOR);
							if(catParametrosB.getValor() != null){

								TokenPucRes token=null;
								token = pucBucWsManejador.generarToken();

								if(token!= null && token.getCodigo().intValue()==0){
										DatosClienteAltaPucResp resultadoAlta=pucBucWsManejador.guardarCliente(token.getToken(),form.getIdProsOper().toString(),"PROSPECTO_UPDATE");
										if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
											if(new Integer(101).equals(resultadoAlta.getError().getCode())){
												form.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(500).equals(resultadoAlta.getError().getCode())){
												form.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(153).equals(resultadoAlta.getError().getCode())){
												form.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(501).equals(resultadoAlta.getError().getCode())){
												form.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(0).equals(resultadoAlta.getError().getCode())){
												form.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(301).equals(resultadoAlta.getError().getCode())){
												form.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(100).equals(resultadoAlta.getError().getCode())){
												form.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(203).equals(resultadoAlta.getError().getCode())){
												form.setMensajePuc(resultadoAlta.getError().getMessage());
											}else if(new Integer(407).equals(resultadoAlta.getError().getCode())){
												form.setMensajePuc(resultadoAlta.getError().getMessage());
											}
										}
										
									}
							}else{
								form.setMensajePuc("Favor de ingresar credenciales de la PUC_BUC en el Menu SIAFA/Personas/Credenciales Puc Buc");

							}
					}
				
				}
				
				
				
			}else if(form.getOp().equals("situacionVivienda")){
				
				    log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización de situacionVivienda ...");		

					RegistroTiempos tiempo = new RegistroTiempos("SITUACION_VIVIENDA","ACTUALIZAR");
					tiempo.start();
					
					if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
						aperturaConsultaManejador.guardarSituacionVivienda(form.getIdProsOper(),form.getComboSituacionVivienda(),Rol.TITULAR.getIdLong());
						form.setMensajeExitoProceso("Se ha guardado la situacion de vivienda para titular...");
					}else {
						if(prospectoOperaciones != null){
							if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
								aperturaConsultaManejador.guardarSituacionVivienda(form.getIdProsOper(),form.getComboSituacionVivienda(),Rol.TITULAR.getIdLong());
								form.setMensajeExitoProceso("Se ha guardado la situacion de vivienda para titular...");

							}else{
								form.setMensajeExitoProceso("No es un contrato IMPRESO...");
							}
						}
					}
					
					
					tiempo.detener();
					tiempo.imprimir();
				  
			}else if(form.getOp().equals("situacionViviendaAval")){
				
			    log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización de situacionVivienda ...");		

				RegistroTiempos tiempo = new RegistroTiempos("SITUACION_VIVIENDA","ACTUALIZAR");
				tiempo.start();
				
				if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
					aperturaConsultaManejador.guardarSituacionVivienda(form.getIdProsOper(),form.getComboSituacionViviendaAval(),Rol.AVAL.getIdLong());
					form.setMensajeExitoProceso("Se ha guardado la situacion de vivienda para Aval...");
				}else {
					if(prospectoOperaciones != null){
						if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
							aperturaConsultaManejador.guardarSituacionVivienda(form.getIdProsOper(),form.getComboSituacionViviendaAval(),Rol.AVAL.getIdLong());
							form.setMensajeExitoProceso("Se ha guardado la situacion de vivienda para Aval...");

						}else{
							form.setMensajeExitoProceso("No es un contrato IMPRESO...");
						}
					}
				}
				
				tiempo.detener();
				tiempo.imprimir();
			  
		}else if(form.getOp().equals("antiguedadVivienda")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización de antiguedadVivienda ...");		

				RegistroTiempos tiempo = new RegistroTiempos("ANTIGUEDAD_VIVIENDA_TITULAR","ACTUALIZAR");
				tiempo.start();

				if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
					aperturaConsultaManejador.guardarAntiguedadViviendaTitular(form.getIdProsOper(), form.getAntiguedadViviendaAnios(), form.getAntiguedadViviendaMeses());
					form.setMensajeExitoProceso("Se ha guardado la antiguedad de vivienda titular...");
				}else {
					if(prospectoOperaciones != null){
						if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
							aperturaConsultaManejador.guardarAntiguedadViviendaTitular(form.getIdProsOper(), form.getAntiguedadViviendaAnios(), form.getAntiguedadViviendaMeses());
							form.setMensajeExitoProceso("Se ha guardado la antiguedad de vivienda titular...");
						}else{
							form.setMensajeExitoProceso("No es un contrato IMPRESO...");
						}
					}
				}
				  
				tiempo.detener();
				tiempo.imprimir(); 
				  
			}else if(form.getOp().equals("antiguedadViviendaAval")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización de antiguedadVivienda ...");		

				RegistroTiempos tiempo = new RegistroTiempos("ANTIGUEDAD_VIVIENDA_AVAL","ACTUALIZAR");
				tiempo.start();
				
				if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
					aperturaConsultaManejador.guardarAntiguedadViviendaAval(form.getIdProsOper(), form.getAntiguedadViviendaAniosAval(), form.getAntiguedadViviendaMesesAval());
					form.setMensajeExitoProceso("Se ha guardado la antiguedad de vivienda Aval...");
				}else {
					if(prospectoOperaciones != null){
						if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
							aperturaConsultaManejador.guardarAntiguedadViviendaAval(form.getIdProsOper(), form.getAntiguedadViviendaAniosAval(), form.getAntiguedadViviendaMesesAval());
							form.setMensajeExitoProceso("Se ha guardado la antiguedad de vivienda Aval...");
						}else{
							form.setMensajeExitoProceso("No es un contrato IMPRESO...");
						}
					}
				}
				  
				tiempo.detener();
				tiempo.imprimir(); 
				  
			}else if(form.getOp().equals("regimenFiscal")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización de regimenFiscal ...");		

					RegistroTiempos tiempo = new RegistroTiempos("REGIMEN_FISCAL","ACTUALIZAR");
					tiempo.start();
					
					
					if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
						  if(TipoPersona.FISICA.getId().equals(form.getTp())){
						  	  aperturaConsultaManejador.guardarRegimenFiscalFisicas(form.getIdProsOper(), form.getComboRegimenFiscal());
							  form.setMensajeExitoProceso("Se ha guardado el regimenFiscal Fisico...");
						  }else if(TipoPersona.MORAL.getId().equals(form.getTp())){
						  	  aperturaConsultaManejador.guardarRegimenFiscalMorales(form.getIdProsOper(), form.getComboRegimenFiscal());
							  form.setMensajeExitoProceso("Se ha guardado el regimenFiscal Moral...");
						  }					
					}else {

						  if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
							  if(TipoPersona.FISICA.getId().equals(form.getTp())){
								  	  aperturaConsultaManejador.guardarRegimenFiscalFisicas(form.getIdProsOper(), form.getComboRegimenFiscal());
									  form.setMensajeExitoProceso("Se ha guardado el regimenFiscal Fisico...");
							  }else if(TipoPersona.MORAL.getId().equals(form.getTp())){
								  	  aperturaConsultaManejador.guardarRegimenFiscalMorales(form.getIdProsOper(), form.getComboRegimenFiscal());
									  form.setMensajeExitoProceso("Se ha guardado el regimenFiscal Moral...");
							  }
						  }else{
								form.setMensajeExitoProceso("No es un contrato IMPRESO...");
						  }
						
					}
					
				  tiempo.detener();
				  tiempo.imprimir(); 
				  
				  
			}else if(form.getOp().equals("razonSocialCorta")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización de razonSocialCorta ...");		

				RegistroTiempos tiempo = new RegistroTiempos("RAZON_SOCIAL_CORTA","ACTUALIZAR");
				tiempo.start();
				
				
				if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
					aperturaConsultaManejador.guardarRazonSocialCorta(form.getIdProsOper(), form.getNombreCorto());
					form.setMensajeExitoProceso("Se ha guardado el Nombre Comercial Moral...");
				}else {
					
					if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
						if(SiafaConstantes.DOS_LONG.equals(form.getTp())){
							aperturaConsultaManejador.guardarRazonSocialCorta(form.getIdProsOper(), form.getNombreCorto());
							form.setMensajeExitoProceso("Se ha guardado el Nombre Comercial Moral...");
						}else{
						  form.setMensajeExitoProceso("No es una persona Moral ...");
					   }
					}else{
						  	form.setMensajeExitoProceso("No es un contrato IMPRESO...");
					}
				}
				
				tiempo.detener();
				tiempo.imprimir(); 
				
			}else if(form.getOp().equals("direccionFiscal")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización de direccionFiscal ...");		

					RegistroTiempos tiempo = new RegistroTiempos("DOMICILIO_FISCAL","ACTUALIZAR");
					tiempo.start();
					
					if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
						aperturaConsultaManejador.guardarDireccionFiscal(form.getIdProsOper(), form.getTxtCalleDomiFiscal(), form.getCboCalleDomiFiscal(), form.getCboColoniaDomiFiscal(), form.getTxtCPDomiFiscal(), form.getCboCiudadDomiFiscal(), form.getCboEstadoDomiFiscal(),form.getTxtNoExtDomiFiscal(), form.getTxtNoIntDomiFiscal()   );
						form.setMensajeExitoProceso("Se ha guardado la direccion fiscal...");
					}else {
						if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
							aperturaConsultaManejador.guardarDireccionFiscal(form.getIdProsOper(), form.getTxtCalleDomiFiscal(), form.getCboCalleDomiFiscal(), form.getCboColoniaDomiFiscal(), form.getTxtCPDomiFiscal(), form.getCboCiudadDomiFiscal(), form.getCboEstadoDomiFiscal(),form.getTxtNoExtDomiFiscal(), form.getTxtNoIntDomiFiscal()   );
							form.setMensajeExitoProceso("Se ha guardado la direccion fiscal...");
						}else{
						  	form.setMensajeExitoProceso("No es un contrato IMPRESO...");
						}
					}
					
					tiempo.detener();
					tiempo.imprimir(); 
					
			}else if(form.getOp().equals("direccionAval")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización de direccionAval ...");		

				RegistroTiempos tiempo = new RegistroTiempos("DOMICILIO_PARTICULAR_AVAL","ACTUALIZAR");
				tiempo.start();
				
				if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
					List<Prospecto> listaPros = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S'  ",form.getIdProsOper());
				    if(!listaPros.isEmpty()){
						aperturaConsultaManejador.guardarDireccionParticularAval(form.getIdProsOper(), form.getTxtCalleDomiAval(), form.getCboCalleDomiAval(), form.getCboColoniaDomiAval(), form.getTxtCPDomiAval(), form.getCboCiudadDomiAval(), form.getCboEstadoDomiAval(), form.getTxtNoExtDomiAval(), form.getTxtNoIntDomiAval());
						form.setMensajeExitoProceso("Se guardo la informacion de direccion Aval ...");
				    }else{
				    	form.setMensajeExitoProceso("No existe obligado solidario para este contrato ...");
				    }				
				}else {
				
					if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
						
						List<Prospecto> listaPros = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class , "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S'  ",form.getIdProsOper());
					    if(!listaPros.isEmpty()){
							aperturaConsultaManejador.guardarDireccionParticularAval(form.getIdProsOper(), form.getTxtCalleDomiAval(), form.getCboCalleDomiAval(), form.getCboColoniaDomiAval(), form.getTxtCPDomiAval(), form.getCboCiudadDomiAval(), form.getCboEstadoDomiAval(), form.getTxtNoExtDomiAval(), form.getTxtNoIntDomiAval());
							form.setMensajeExitoProceso("Se guardo la informacion de direccion Aval ...");
					    }else{
					    	form.setMensajeExitoProceso("No existe obligado solidario para este contrato ...");
					    }
					}else{
						form.setMensajeExitoProceso("No es un contrato IMPRESO...");
					}
				
				}
				
				
				tiempo.detener();
				tiempo.imprimir(); 
			  
		}else if(form.getOp().equals("aceptarFacturacion")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización de aceptarFacturacion ...");		

					RegistroTiempos tiempo = new RegistroTiempos("ACEPTAR_FACTURACION","ACTUALIZAR");
					tiempo.start();
					
					
					if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
						aperturaConsultaManejador.eliminarAceptarFacturacion(form.getIdProsOper());
						aperturaConsultaManejador.guardarAceptarFacturacion(form.getIdProsOper(), form.getFacturado());
					}else {
						if(prospectoOperaciones != null){
							if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
								aperturaConsultaManejador.eliminarAceptarFacturacion(form.getIdProsOper());
								aperturaConsultaManejador.guardarAceptarFacturacion(form.getIdProsOper(), form.getFacturado());
								form.setMensajeExitoProceso("Se ha guardado la facturacion...");
							}else{
								form.setMensajeExitoProceso("No es un contrato IMPRESO...");
							}
						}
					}

					tiempo.detener();
					tiempo.imprimir(); 
				  
			}else if(form.getOp().equals("proveedorVehiculo")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización del proveedor de vehiculo AGENCIA ...");	
				
				RegistroTiempos tiempo = new RegistroTiempos("AGENCIA_VEHICULO","ACTUALIZAR");
				tiempo.start();
					if(prospectoOperaciones != null){
						if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
							aperturaConsultaManejador.guardarProveedorVehiculo(form.getIdProsOper(),form.getNomProv());
							form.setMensajeExitoProceso("Se ha guardado el proveedor del vehiculo...");
						}else{
							form.setMensajeExitoProceso("No es un contrato IMPRESO...");
						}
					}
				tiempo.detener();
				tiempo.imprimir(); 
				
			}else if(form.getOp().equals("generoTitular")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización del proveedor de vehiculo AGENCIA ...");	
				
				RegistroTiempos tiempo = new RegistroTiempos("GENERO_TITULAR_FISICO","ACTUALIZAR");
				tiempo.start();
				
				if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
					aperturaConsultaManejador.guardarGeneroFisicasTitular(form.getIdProsOper(),form.getComboGeneroTitular());
					form.setMensajeExitoProceso("Se ha guardado el genero titular...");
				}else {
					if(prospectoOperaciones != null){
						if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
							aperturaConsultaManejador.guardarGeneroFisicasTitular(form.getIdProsOper(),form.getComboGeneroTitular());
							form.setMensajeExitoProceso("Se ha guardado el genero titular...");
						}else{
							form.setMensajeExitoProceso("No es un contrato IMPRESO...");
						}
					}
				}
				
				tiempo.detener();
				tiempo.imprimir(); 
				
			}else if(form.getOp().equals("generoAval")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización del proveedor de vehiculo AGENCIA ...");	
				
				RegistroTiempos tiempo = new RegistroTiempos("GENERO_TITULAR_FISICO","ACTUALIZAR");
				tiempo.start();
				
				if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
					aperturaConsultaManejador.guardarGeneroFisicasAval(form.getIdProsOper(),form.getComboGeneroAval());
					form.setMensajeExitoProceso("Se ha guardado el genero aval...");
				}else {
					if(prospectoOperaciones != null){
						if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
							aperturaConsultaManejador.guardarGeneroFisicasAval(form.getIdProsOper(),form.getComboGeneroAval());
							form.setMensajeExitoProceso("Se ha guardado el genero aval...");
						}else{
							form.setMensajeExitoProceso("No es un contrato IMPRESO...");
						}
					}
				}
				
				tiempo.detener();
				tiempo.imprimir(); 
				
			}else if(form.getOp().equals("lugarNacimientoTitular")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización lugarNacimientoTitular ...");	
				
				RegistroTiempos tiempo = new RegistroTiempos("NACIMIENTO_TITULAR","ACTUALIZAR");
				tiempo.start();
				
				if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
					aperturaConsultaManejador.guardarLugarNacimiento(form.getIdProsOper(),form.getComboLugarNacimiento(),Rol.TITULAR.getIdLong());
					form.setMensajeExitoProceso("Se ha guardado el lugar de nacimiento titular...");
				}else {
					if(prospectoOperaciones != null){
						if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
							aperturaConsultaManejador.guardarLugarNacimiento(form.getIdProsOper(),form.getComboLugarNacimiento(),Rol.TITULAR.getIdLong());
							form.setMensajeExitoProceso("Se ha guardado el lugar de nacimiento titular...");
						}else{
							form.setMensajeExitoProceso("No es un contrato IMPRESO...");
						}
					}
				}
				
				tiempo.detener();
				tiempo.imprimir(); 
				
			}else if(form.getOp().equals("lugarNacimientoAval")){
				log.info("Usuario:"+form.getUser().getUsuario()+" - Actualización lugarNacimientoAval ...");	
				
				RegistroTiempos tiempo = new RegistroTiempos("NACIMIENTO_AVAL","ACTUALIZAR");
				tiempo.start();
				
				if( SiafaConstantes.GERENTE_COBRANZA.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  ||  SiafaConstantes.OPERATIVO_CONTABILIDAD.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_ADMINISTRADOR.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.PERFIL_DIRECTOR_CREDITO.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())  || SiafaConstantes.MESA_DE_CONTROL.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil()) ) {
					aperturaConsultaManejador.guardarLugarNacimiento(form.getIdProsOper(),form.getComboLugarNacimiento(),Rol.AVAL.getIdLong());
					form.setMensajeExitoProceso("Se ha guardado el lugar de nacimiento aval...");
				}else {
					if(prospectoOperaciones != null){
						if(EstatusOperacion.IMPRESO.getClave().equals(prospectoOperaciones.getCatStatusOperacion().getCveStatus())){
							aperturaConsultaManejador.guardarLugarNacimiento(form.getIdProsOper(),form.getComboLugarNacimiento(),Rol.AVAL.getIdLong());
							form.setMensajeExitoProceso("Se ha guardado el lugar de nacimiento aval...");
						}else{
							form.setMensajeExitoProceso("No es un contrato IMPRESO...");
						}
					}
				}
				
				tiempo.detener();
				tiempo.imprimir(); 
				
			}else{
				if (form.getOp().equals("CargarCP")){
					List<NombreValor> list[] = actualizarDomicilioManejador.mkListCp(form.getTxtCp_mod()); // 0 Cd	1 Col	2 Edo
					form.setListCiu(list[0]);
					form.setListCol(list[1]);
					form.setListEdo(list[2]);
				}
			} 
		}else{
		
			form.setIdProsOper(Parser.mkLong((String)request.getParameter("idProsOper")));

			FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados) siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "operaciones.prospectoOperaciones.idProsOper = ? ",new Long(form.getIdProsOper()));
			if(reestructuradosActualizar!= null){
				form.setIdProsOper(reestructuradosActualizar.getProspectoOperaciones().getIdProsOper());
			}
			actualizarDomicilioManejador.mkBean(form);
			actualizarDomicilioManejador.mkBeanDom((Object)form);
		}
		
		if(Parser.isCad(form.getTxtCp_mod())) {			
			List<NombreValor> list[] = actualizarDomicilioManejador.mkListCp(form.getTxtCp_mod()); // 0 Cd	1 Col	2 Edo
			form.setListCiu(list[0]);
			form.setListCol(list[1]);
			form.setListEdo(list[2]);
			if (list[0].size()==0) {
				session.setAttribute("msgCP", "0");
				form.setTxtCp_mod("");
			}else 
				session.setAttribute("msgCP", "1");
		}
		actualizarDomicilioManejador.cargaCombos(form);

		if (!actualizarDomicilioManejador.getCatalogaError().isError()) {
			saveErrors(request, (ActionErrors)actualizarDomicilioManejador.getCatalogaError().getErrores());
			form.setForward("FALLA");
		}
		if (!((ActionMessages)actualizarDomicilioManejador.getCatMensaje().getMensajes()).isEmpty()) {
			saveMessages(request, ((ActionMessages)actualizarDomicilioManejador.getCatMensaje().getMensajes()));
		}

	}
	
	public void setActualizarDomicilioManejador(
			ActualizarDomicilioManejador actualizarDomicilioManejador) {
		this.actualizarDomicilioManejador = actualizarDomicilioManejador;
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	  ActualizarDomicilioForm form = (ActualizarDomicilioForm) baseForm;	
		
	  Prospecto prospectoFactura = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.idAccesorio in (0,1) and id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 24 and statusActivo = 'S' ", new Long (form.getIdProsOper()));
	  if(prospectoFactura != null){
			if(SiafaConstantes.UNO_LONG.equals(prospectoFactura.getId().getIdAccesorio())){
				form.setFacturado("S");

			}else if(SiafaConstantes.CERO_LONG.equals(prospectoFactura.getId().getIdAccesorio())){
				form.setFacturado("N");
			}
	  }
		
	  Prospecto prospecto = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", new Long (form.getIdProsOper()));
	  if(prospecto!=null){
		  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", prospecto.getId().getIdAccesorio());
		  form.setComboSituacionVivienda(prospectosFisicos.getCatSituacionVivienda().getCveVivienda());
		  form.setComboGeneroTitular(prospectosFisicos.getSexo());
	  }

	  Prospecto prospectoAval = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", new Long (form.getIdProsOper()));
	  if(prospectoAval!=null){
		  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ",prospectoAval.getId().getIdAccesorio());
		  form.setComboSituacionViviendaAval(prospectosFisicos.getCatSituacionVivienda().getCveVivienda());
	  }
	  
	  if(SiafaConstantes.UNO_LONG.equals(form.getTp())){
		  Prospecto prospectoFisicas = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 3 and statusActivo = 'S' ", new Long (form.getIdProsOper()));
		  if(prospectoFisicas!=null){
			  Empleos empleos = (Empleos) siafaManejador.findUniqueByProperties(Empleos.class, "idEmpleo = ? ", prospectoFisicas.getId().getIdAccesorio());
			  if(empleos.getFmatfTCatRegimenFiscal() != null){
				  form.setComboRegimenFiscal(empleos.getFmatfTCatRegimenFiscal().getIdRegimenFiscal());
			  }
		  }
	  }else if(SiafaConstantes.DOS_LONG.equals(form.getTp())){
		  Prospecto prospectoMorales = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 12 and statusActivo = 'S' ", new Long (form.getIdProsOper()));
		  if(prospectoMorales!=null){
			  InfJuridica infJuridica = (InfJuridica) siafaManejador.findUniqueByProperties(InfJuridica.class, "idInfJuridica = ? ", prospectoMorales.getId().getIdAccesorio());
			  if(infJuridica.getFmatfTCatRegimenFiscal() != null){
				  form.setComboRegimenFiscal(infJuridica.getFmatfTCatRegimenFiscal().getIdRegimenFiscal());
			  }
			  form.setNombreCorto(infJuridica.getRazonSocialCorta());
		  }
	  }
	  
	  
		
//	  Prospecto prospectoGeneroTitular = (Prospecto) siafaManejador.findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 1 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ", form.getIdProsOper());
//	  if(prospectoGeneroTitular != null){
//		  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico ", prospectoGeneroTitular.getId().getIdAccesorio());
//		  prospectosFisicos.getSexo();
//	  }

		DomiciliosExtDAO domiciliosExtDAO = new DomiciliosExtDAO();
		DomiciliosDAO domiciliosDAO = new DomiciliosDAO();
	  
		List<Domicilios> listaFiscal= domiciliosExtDAO.obtenerDomicilioFiscalInicial(form.getIdProsOper());
		if(!listaFiscal.isEmpty()){
			for (Domicilios element : listaFiscal) {
				Domicilios dato = domiciliosDAO.findById(element.getIdDomicilio());
				form.setTxtCalleDomiFiscal(dato.getCalle()==null?"":dato.getCalle());
				form.setCboCalleDomiFiscal(dato.getCatTiposCalle()==null?"":dato.getCatTiposCalle().getCveTipoCalle().toString());
				form.setCboColoniaDomiFiscal(dato.getColonia()==null?"":dato.getColonia());
				form.setTxtCPDomiFiscal(dato.getCp()==null?"":dato.getCp());
				form.setCboCiudadDomiFiscal(dato.getCatCiudades()==null?"":dato.getCatCiudades().getCveCiudad().toString());
				form.setCboEstadoDomiFiscal(dato.getCatEstados()==null?"":dato.getCatEstados().getCveEstado().toString());
				form.setTxtNoExtDomiFiscal(dato.getNumeroExt()==null?"":dato.getNumeroExt());
				form.setTxtNoIntDomiFiscal(dato.getNumeroInt()==null?"":dato.getNumeroInt());
				
			}			
		}
		
		List<Prospecto> prospectoDomiciAvalList = (List<Prospecto>)siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S'  ",form.getIdProsOper());
		if(prospectoDomiciAvalList!= null) { 
			for (Prospecto elemento : prospectoDomiciAvalList) {
				  Domicilios domicilio = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", elemento.getId().getIdAccesorio());		
					form.setTxtCalleDomiAval(domicilio.getCalle()==null?"":domicilio.getCalle());
					form.setCboCalleDomiAval(domicilio.getCatTiposCalle()==null?"":domicilio.getCatTiposCalle().getCveTipoCalle().toString());
					form.setCboColoniaDomiAval(domicilio.getColonia()==null?"":domicilio.getColonia());
					form.setTxtCPDomiAval(domicilio.getCp()==null?"":domicilio.getCp());
					form.setCboCiudadDomiAval(domicilio.getCatCiudades()==null?"":domicilio.getCatCiudades().getCveCiudad().toString());
					form.setCboEstadoDomiAval(domicilio.getCatEstados()==null?"":domicilio.getCatEstados().getCveEstado().toString());
					form.setTxtNoExtDomiAval(domicilio.getNumeroExt()==null?"":domicilio.getNumeroExt());
					form.setTxtNoIntDomiAval(domicilio.getNumeroInt()==null?"":domicilio.getNumeroInt());
			}
		}
		
		
		form.setListaSituacionVivienda(catalogosService.getCatalogoComoClaveDescripcion(CatSituacionVivienda.class, "cveVivienda", "descripcion"));
		form.setListaSituacionViviendaAval(catalogosService.getCatalogoComoClaveDescripcion(CatSituacionVivienda.class, "cveVivienda", "descripcion"));

		CatalogosManejador cat= new CatalogosManejador(); 
		List<NombreValor> list[] = cat.mkListCp(form.getTxtCPDomiFiscal()); // 0 Cd 1 Col 2 Edo
		form.setListCdFiscal(list[0]);
		form.setListColFiscal(list[1]);
		form.setListEdoFiscal(list[2]);
		form.setListaCallesFiscal(cat.mkCalles());
		

		CatalogosManejador cat2= new CatalogosManejador(); 
		List<NombreValor> list2[] = cat2.mkListCp(form.getTxtCPDomiAval()); // 0 Cd 1 Col 2 Edo
		form.setListCdAval(list2[0]);
		form.setListColAval(list2[1]);
		form.setListEdoAval(list2[2]);
		form.setListaCallesAval(cat2.mkCalles());

		  VwProsVehiculoCotizacion vwProsVehiculoCotizacion = (VwProsVehiculoCotizacion) siafaManejador.findUniqueByProperties(VwProsVehiculoCotizacion.class, "idProsOper = ? ", form.getIdProsOper());
		  RelPagoProveedor relPagoProveedor = (RelPagoProveedor) siafaManejador.findUniqueByProperties(RelPagoProveedor.class, "id.residenciaMovtosCotizacion.id.cotizaciones.idCotizacion = ? and" +
			  		" id.residenciaMovtosCotizacion.id.catOpcionesAccesorios.idOpcionAccesorio = 1 "
					  , vwProsVehiculoCotizacion.getCotizaciones().getIdCotizacion());

		  form.setNomProv(relPagoProveedor.getId().getCatProveedores().getIdProveedor());
		  form.setProvRfc(relPagoProveedor.getId().getCatProveedores().getIdProveedor());
		  
		  if(relPagoProveedor != null) {
			  if(relPagoProveedor.getId() != null) {
				  if(relPagoProveedor.getId().getCatProveedores() != null) {
					  if(relPagoProveedor.getId().getCatProveedores().getIdProveedor() != null) {
						  form.setNombreProveedor(relPagoProveedor.getId().getCatProveedores().getNombre());
					  }
				  }
			  }
		  }
		  
			VwProspectosDomicilio vwProspectosDomicilio = (VwProspectosDomicilio) siafaManejador.findUniqueByProperties(VwProspectosDomicilio.class, "id.prospectoOperaciones.idProsOper = ? ", form.getIdProsOper());
			  if(vwProspectosDomicilio!=null){
				  Domicilios domicilios = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", vwProspectosDomicilio.getId().getDomicilios().getIdDomicilio());
				  form.setAntiguedadViviendaAnios(domicilios.getAniosResidencia());
				  form.setAntiguedadViviendaMeses(domicilios.getMesesResidencia());
			}
			  
			List<Prospecto> prospectoAntiguedadAvallList = (List<Prospecto>)siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 1 and statusActivo = 'S'  ",form.getIdProsOper());
			if(!prospectoAntiguedadAvallList.isEmpty()) {
				for (Prospecto element : prospectoAntiguedadAvallList) {
					  Domicilios domicilios = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", element.getId().getIdAccesorio());
					  form.setAntiguedadViviendaAniosAval(domicilios.getAniosResidencia());
					  form.setAntiguedadViviendaMesesAval(domicilios.getMesesResidencia());
				}
			}
			

			List<Prospecto> prospectoList = (List<Prospecto>)siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = 2 and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ",form.getIdProsOper());
			if(!prospectoList.isEmpty()) {
				for (Prospecto element : prospectoList) {
					if(element != null) {
						  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
						  if(prospectosFisicos != null){
							  form.setComboGeneroAval(prospectosFisicos.getSexo());
						  }
					}
				}
			}
			
			List<Prospecto> prospectoListNacimientoTitular = (List<Prospecto>)siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = "+Rol.TITULAR.getIdLong()+" and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ",form.getIdProsOper());
			if(!prospectoListNacimientoTitular.isEmpty()) {
				for (Prospecto element : prospectoListNacimientoTitular) {
					if(element != null) {
						  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
						  if(prospectosFisicos != null){
							  form.setNacimientoTitular(prospectosFisicos.getCatEstados().getDescripcion());
						  }
					}
				}
			}
			
			
			List<Prospecto> prospectoListNacimientoAval = (List<Prospecto>)siafaManejador.findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = "+Rol.AVAL.getIdLong()+" and id.catAccesorios.tipoAccesorio = 4 and statusActivo = 'S' ",form.getIdProsOper());
			if(!prospectoListNacimientoAval.isEmpty()) {
				for (Prospecto element : prospectoListNacimientoAval) {
					if(element != null) {
						  ProspectosFisicos prospectosFisicos = (ProspectosFisicos) siafaManejador.findUniqueByProperties(ProspectosFisicos.class, "idProsFisico = ? ", element.getId().getIdAccesorio());
						  if(prospectosFisicos != null){
							  form.setNacimientoAval(prospectosFisicos.getCatEstados().getDescripcion());
						  }
					}
				}
			}
			
		  
	}

	@SuppressWarnings("unchecked")
	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ActualizarDomicilioForm form = (ActualizarDomicilioForm) baseForm;	
		
		List<ClaveDescripcion> listaFormateadaA = new ArrayList<ClaveDescripcion>();
		List<ClaveDescripcion> listaFormateadaB = new ArrayList<ClaveDescripcion>();
		
		if("ACTIVO".equals(form.getActivaProveedores())) {
			List<RelAccFinanProv> listaA = (List<RelAccFinanProv>) siafaManejador.findByProperties(RelAccFinanProv.class, "id.catProveedores.activo = 'S' and id.catProveedores.numCuenta is not null and id.catProveedores.idProveedor <> ?",SiafaConstantes.CERO_LONG); 
			if(!listaA.isEmpty()){
				for (RelAccFinanProv element : listaA) {
					ClaveDescripcion claveDesc = new ClaveDescripcion();
					claveDesc.setClave(element.getId().getCatProveedores().getIdProveedor());
					claveDesc.setDescripcion(element.getId().getCatProveedores().getProvRfc());
					listaFormateadaA.add(claveDesc);
				}
			}		
					
			List<RelAccFinanProv> listaB = (List<RelAccFinanProv>) siafaManejador.findByProperties(RelAccFinanProv.class, "id.catProveedores.activo = 'S' and id.catProveedores.numCuenta is not null and id.catProveedores.idProveedor <> ?",SiafaConstantes.CERO_LONG);
			if(!listaB.isEmpty()){
				for (RelAccFinanProv element : listaB) {
					ClaveDescripcion claveDesc = new ClaveDescripcion();
					claveDesc.setClave(element.getId().getCatProveedores().getIdProveedor());
					claveDesc.setDescripcion(element.getId().getCatProveedores().getNombre());
					listaFormateadaB.add(claveDesc);
					
				}
			}		
		}
		
		form.setListaProveedor(listaFormateadaA);	
		Collections.sort(form.getListaProveedor());
		form.setListaDesProveedor(listaFormateadaB);
		Collections.sort(form.getListaDesProveedor());
		
		
		form.setListaEstados(catalogosService.getCatalogoComoClaveDescripcion(CatEstados.class,"cveEstado","descripcion",Order.asc("cveEstado"),false,"cveEstado",SiafaConstantes.CERO_LONG));

		
	}
	
	/**
	 * se valida que el CP sea igual al capturado en apertura para respetar la cotizacion regional
	 * @param cpForma
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	private boolean validarCambioCpDomiTitular(String cpForma, Long idProsOper) throws FinanMadridException {
		
		String codigoPostalBase = ""; 
		String codigoPostalForma = ""; 
		
		codigoPostalForma = cpForma;
		@SuppressWarnings("unchecked")
		List<Prospecto> prospectoLista = (List<Prospecto>) siafaManejador.findByProperties(Prospecto.class, "statusActivo = 'S' and id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol in (1) and id.catAccesorios.tipoAccesorio = 1 ",idProsOper);
		if(!prospectoLista.isEmpty()) {
			for (Prospecto element : prospectoLista) {
				Domicilios domicilios = (Domicilios) siafaManejador.findUniqueByProperties(Domicilios.class, "idDomicilio = ? ", element.getId().getIdAccesorio());
				codigoPostalBase = domicilios.getCp();
			}
		}
		
		
		  VwProsAccesoriosFinanciados vwProsAccesoriosFinanciados = (VwProsAccesoriosFinanciados) siafaManejador.findUniqueByProperties(VwProsAccesoriosFinanciados.class, "idProsOper = ? ", idProsOper);
		  if(vwProsAccesoriosFinanciados.getSeguroAuto() > 0.0) {
				if(codigoPostalForma.equals(codigoPostalBase)) {
					return true;
				}else{
					return false;
				}			  
		  }else {
			  return true;
		  }  
	}
	
	

	public void setPucBucWsManejador(PucBucWsManejador pucBucWsManejador) {
		this.pucBucWsManejador = pucBucWsManejador;
	}

	public void setServerClientLocator(ServerClientLocator serverClientLocator) {
		this.serverClientLocator = serverClientLocator;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setAperturaConsultaManejador(AperturaConsultaService aperturaConsultaManejador) {
		this.aperturaConsultaManejador = aperturaConsultaManejador;
	}
	
	
}
