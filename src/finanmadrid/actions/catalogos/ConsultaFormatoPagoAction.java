package finanmadrid.actions.catalogos;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.RegistroTiempos;

import finanmadrid.actions.SiafaBaseAction;
import finanmadrid.actions.SiafaMessageFactory;
import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.NumeracionControlExpedientes;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.archivos.ArchivoConstantes.Archivos;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.catalogos.ConsultaFormatoPagoService;
import finanmadrid.dominio.pucbuc.PucBucWsManejador;
import finanmadrid.dominio.serverClients.ws.ServerClientLocator;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.catalogos.ConsultaFormatoPagoForm;
import finanmadrid.persistencia.pojo.CatCompanias;
import finanmadrid.persistencia.pojo.CatNivel1;
import finanmadrid.persistencia.pojo.CatNivel1Id;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTBitacoraFormatopago;
import finanmadrid.persistencia.pojo.FmatfTCatRechazos;
import finanmadrid.persistencia.pojo.FmatfTPr;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlFormatoPago;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.pucBuc.DatosClienteAltaPucResp;
import finanmadrid.persistencia.pojo.pucBuc.TokenPucRes;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.logging.Logger;
import hildebrando.framework.util.mail.SMTPTempAN;

public class ConsultaFormatoPagoAction extends SiafaBaseAction {
	private static final Log log = LogFactory.getLog(ConsultaFormatoPagoAction.class);
	
	private ConsultaFormatoPagoService formatoPagoManejador;
	private ObservacionesService observacionesManejador;
	private PucBucWsManejador  pucBucWsManejador;
	private ServerClientLocator serverClientLocator;
	private FilterService filterService;	

	
	/**
	 * 
	 * @param forma
	 * @return
	 * @throws FinanMadridException
	 */
	private boolean validacionPerfil(ConsultaFormatoPagoForm forma)throws FinanMadridException{

		if(formatoPagoManejador.getActualizarPerfilAnalista(forma.getUser().getIdUsuario())){
			return true;
		}else{
			return false;
		}
		
	}
	
	/** 
	 * carga el combo de oficinas
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void cargarCombo(ConsultaFormatoPagoForm forma)throws FinanMadridException{
		try {
			//List<CatNivel1> lista = (List<CatNivel1>) siafaManejador.findAll(CatNivel1.class);
			//List<CatNivel1> lista = (List<CatNivel1>) siafaManejador.findByWhere("id.idNivel1 in (99,1,2,3,4,115,166)", CatNivel1.class);
			List<CatNivel1> lista = (List<CatNivel1>) siafaManejador.findByWhere("visible = 'S'", CatNivel1.class);
			forma.getLstOficina().add(new CatNivel1( new CatNivel1Id(0L, new CatCompanias()), "  --- Seleccionar ---  "));
			forma.getLstOficina().addAll((List<CatNivel1>)lista);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/** 
	 * carga el combo de rechazos
	 * @param forma
	 * @throws FinanMadridException
	 */
	@SuppressWarnings("unchecked")
	private void cargarComboRechazos(ConsultaFormatoPagoForm forma)throws FinanMadridException{
		try {
			List<FmatfTCatRechazos> lista = (List<FmatfTCatRechazos>) siafaManejador.findAll(FmatfTCatRechazos.class);
			forma.getLstRechazos().add(new FmatfTCatRechazos(0L,"  --- Seleccionar ---  "));
			forma.getLstRechazos().addAll((List<FmatfTCatRechazos>)lista);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setFormatoPagoManejador(ConsultaFormatoPagoService formatoPagoManejador) {
		this.formatoPagoManejador = formatoPagoManejador;
	}



	@Override
	protected void preOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
		ConsultaFormatoPagoForm forma = (ConsultaFormatoPagoForm) baseForm;
		forma.setMostrarRepetitivos("");
		CatParametros catParametros = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_CLIENTES_REPETITIVOS);
		if("ACTIVO".equals(catParametros.getValor())) {
			forma.setMostrarRepetitivos(catParametros.getValor());
		}
	}


	@SuppressWarnings("unchecked")
	@Override
	protected void ejecutarOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception {
		ConsultaFormatoPagoForm forma = (ConsultaFormatoPagoForm) baseForm;
		
		List<SqlFormatoPago> list = new ArrayList<SqlFormatoPago>();
		Long perfil = null;
		
		Set<CatPerfiles> set = forma.getPerfilesUser();
		for(CatPerfiles s : set){
			perfil = s.getCvePerfil();
		}
		if(perfil.equals(SiafaConstantes.PERFIL_FORMALIZADOR))
			forma.setMostrarBotonSeg(true);
		else
			forma.setMostrarBotonSeg(false);
		

		forma.setMostrarAsesor("ACTIVO");
		if(forma.getUser() != null) {
			if(forma.getUser().getIdUsuario() != null) {
				RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) siafaManejador.findUniqueByProperties(RelUsuarioPerfiles.class, "id.catUsuarios.idUsuario = ?  ", forma.getUser().getIdUsuario());
				if(relUsuarioPerfiles != null) {
					if(relUsuarioPerfiles.getId() != null) {
						if(relUsuarioPerfiles.getId().getCatPerfiles() != null) {
							if(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil() != null) {
								if(SiafaConstantes.ASESOR_FMM.equals(relUsuarioPerfiles.getId().getCatPerfiles().getCvePerfil())) {
									forma.setMostrarAsesor("INACTIVO");
								}								
							}	
						}	
					}					
				}
			}
		}
	
		if (forma.getOp() != null) {
			Logger.log(Logger.INFO, getClass().getName() + " user: " + forma.getUsr() + " op: " + forma.getOp());
			if (forma.getOp().equals("Consultar")){
				log.info("-Usuario: "+forma.getUsr()+"- Consultar datos en  Formato Pago...");
//				SiafaConstantes.PERFILES_MESA_DE_CONTROL; SiafaConstantes.PERFILES_MESA_DE_CONTROL_SEG;
				if(perfil.equals(SiafaConstantes.SUPERVISOR_CREDITO) || perfil.equals(SiafaConstantes.PERFIL_ANALISTA) || perfil.equals(SiafaConstantes.PERFIL_DIRECTOR_CREDITO) || perfil.equals(SiafaConstantes.PERFIL_GERENTE_CREDITO)
						||perfil.equals(SiafaConstantes.PERFIL_DIRECTOR_COMERCIAL)){
					forma.setLstConsultaUsuarios(formatoPagoManejador.lstTodasSolicitudes());
				}else{
					//list = formatoPagoManejador.lstSolicitudes(formatoPagoManejador.validarUsuarioRevisaMorales(forma.getIdUsr()));
					//si esta en el grupo de perfiles que solo ven operaciones de personas morales restringe
					if(formatoPagoManejador.validarUsuarioRevisaMorales(forma.getIdUsr())){
						list = formatoPagoManejador.lstSolicitudes(true );	
					}else{//si esta en el grupo de perfiles que solo ven operaciones de personas fisicas restringe
						if(perfil.equals(SiafaConstantes.PERFIL_FORMALIZADOR))//SOLO ATIENDE solicitudes para p FISICAS
							list = formatoPagoManejador.lstSolicitudes(false );
						else//de lo contrario puede consultar sin restriccion
							list = formatoPagoManejador.lstSolicitudes(null);
					}
					
					for(int i = 0; i < list.size(); i++){
						if(formatoPagoManejador.tieneRechazo(list.get(i).getIdProsOper())){
							list.get(i).setRechazo("1");							
						}
					}
					forma.setLstConsultaUsuarios(list);
				}
				
			} else if (forma.getOp().equals("Oficina")){
				log.info(forma.getUsr()+": Consultar datos en Formato Pago...");
				RegistroTiempos tiempo = new RegistroTiempos("CONSULTAR_OFICINAS","CONSULTAR");
				
				if(perfil.equals(SiafaConstantes.SUPERVISOR_CREDITO) || perfil.equals(SiafaConstantes.PERFIL_ANALISTA) || perfil.equals(SiafaConstantes.PERFIL_DIRECTOR_CREDITO) || perfil.equals(SiafaConstantes.PERFIL_GERENTE_CREDITO)
						||perfil.equals(SiafaConstantes.PERFIL_DIRECTOR_COMERCIAL) ){
					forma.setLstConsultaUsuarios(formatoPagoManejador.lstTodasSolicitudesOficina(forma.getCboOficina()));
				}else{
					//si esta en el grupo de perfiles que solo ven operaciones de personas morales restringe
					if(formatoPagoManejador.validarUsuarioRevisaMorales(forma.getIdUsr())){
						list = formatoPagoManejador.lstSolicitudesOficina(forma.getCboOficina(),true );	
					}else{//si esta en el grupo de perfiles que solo ven operaciones de personas fisicas restringe
						if(perfil.equals(SiafaConstantes.PERFIL_FORMALIZADOR))//SOLO ATIENDE solicitudes para p FISICAS
							list = formatoPagoManejador.lstSolicitudesOficina(forma.getCboOficina(),false );
						else//de lo contrario puede consultar sin restriccion
							list = formatoPagoManejador.lstSolicitudesOficina(forma.getCboOficina(),null);
					}
						
					
//					list = formatoPagoManejador.lstSolicitudesOficina(forma.getCboOficina(),
//							formatoPagoManejador.validarUsuarioRevisaMorales(forma.getIdUsr())
//							);
					
					for(int i = 0; i < list.size(); i++){
						if(formatoPagoManejador.tieneRechazo(list.get(i).getIdProsOper())){
							list.get(i).setRechazo("1");							
						}

					}
					
					forma.setLstConsultaUsuarios(list);
				}
				tiempo.imprimirConTiempos();
				
			} else if (forma.getOp().equals("Excel")){
				log.info("-Usuario: "+forma.getUsr()+"- Generando Excel para idProsOper "+forma.getIdProsOper()+"...");
//					list = formatoPagoManejador.lstSolicitudes(forma.getIdProsOper(),
//							formatoPagoManejador.validarUsuarioRevisaMorales(forma.getIdUsr()));
				
				//si esta en el grupo de perfiles que solo ven operaciones de personas morales restringe
				if(formatoPagoManejador.validarUsuarioRevisaMorales(forma.getIdUsr())){
					list = formatoPagoManejador.lstSolicitudes(forma.getIdProsOper(),true );	
				}else{//si esta en el grupo de perfiles que solo ven operaciones de personas fisicas restringe
					if(perfil.equals(SiafaConstantes.PERFIL_FORMALIZADOR))//SOLO ATIENDE solicitudes para p FISICAS
						list = formatoPagoManejador.lstSolicitudes(forma.getIdProsOper(),false );
					else//de lo contrario puede consultar sin restriccion
						list = formatoPagoManejador.lstSolicitudes(forma.getIdProsOper(),null);
				}
					
					generadorExcel.generarArchivo(Archivos.PENDIENTES_MESA, response, list);
					forma.setForward(null);
				
			} else if(forma.getOp().equals("Enviar")){
				Long contadorErrores = SiafaConstantes.CERO_LONG;
				CatParametros catParametrosA = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CANDADO_SWITCH_PUC_BUC);
				if("ACTIVO".equals(catParametrosA.getValor())){
					//////////////////////////////////////////PUC_BUC
					VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?  ", forma.getIdProsOper());
					Fisicas fisicas = (Fisicas) siafaManejador.findUniqueByProperties(Fisicas.class, "idPersona = ?  ", vwClientesProspecto.getIdPersona());
					if(fisicas != null){
						if(fisicas.getIdPuc() != null){
							
							CatParametros catParametrosB = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.USUARIO_PUC_BUC_ASESOR);
							
							
								if(catParametrosB.getValor() != null){
										TokenPucRes token=null;
										token = pucBucWsManejador.generarToken();
										if(token == null){
											contadorErrores++;
										}
										if(token.getToken() == null){
											contadorErrores++;
										}
										if(token!= null /*&& token.getCodigo().intValue()==0 */ && token.getToken() != null){
											DatosClienteAltaPucResp resultadoAlta=pucBucWsManejador.guardarCliente(token.getToken(),new Long(forma.getIdProsOper()).toString(),"CLIENTE");
											if(resultadoAlta.getError()!=null&&resultadoAlta.getError().getCode().intValue()!=0){
												if(new Integer(101).equals(resultadoAlta.getError().getCode())){
													contadorErrores++;
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}else if(new Integer(500).equals(resultadoAlta.getError().getCode())){
													
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}else if(new Integer(153).equals(resultadoAlta.getError().getCode())){
													contadorErrores++;
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}else if(new Integer(501).equals(resultadoAlta.getError().getCode())){
													
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}else if(new Integer(404).equals(resultadoAlta.getError().getCode())){
													
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}else if(new Integer(0).equals(resultadoAlta.getError().getCode())){
													contadorErrores++;
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}else if(new Integer(301).equals(resultadoAlta.getError().getCode())){
													contadorErrores++;
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}else if(new Integer(100).equals(resultadoAlta.getError().getCode())){
													contadorErrores++;
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}else if(new Integer(203).equals(resultadoAlta.getError().getCode())){
													contadorErrores++;
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}else if(new Integer(151).equals(resultadoAlta.getError().getCode())){
													contadorErrores++;
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}else if(new Integer(407).equals(resultadoAlta.getError().getCode())){
													contadorErrores++;
													forma.setMensajePuc(resultadoAlta.getError().getMessage());
												}
											}
										}
								}else{
									contadorErrores++;
									forma.setMensajePuc("Favor de ingresar credenciales de la PUC_BUC en el Menu SIAFA/Personas/Credenciales Puc Buc");
								}
								//////////////////////////////////////////PUC_BUC	
								if(contadorErrores >= SiafaConstantes.UNO_LONG ){
									forma.setMensajePr("El contrato Fisico no pudo comunicarse con la PUC BUC, intentar nuevamente...");
									return;
								} 
						}
					}
			    }
				forma.setMensajePr(forma.getMensajePuc());

				
				if(forma.getIdProsOper()!= null){
					if(!"".equals(forma.getIdProsOper())){
						
						
						FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
						if(reestructuradosActualizar!= null){
							forma.setMensajePr("El contrato es reestructurado por lo que la activacion se realiza en el boton de Reestructura");
							return;
						} 
						
						
						CatParametros parammetroPr = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.VALIDAR_PR);
						if("ACTIVO".equals(parammetroPr.getValor())){
							FmatfTPr fmatfTPr =(FmatfTPr) siafaManejador.findUniqueByProperties(FmatfTPr.class , "prospectoOperaciones.idProsOper = ? ", forma.getIdProsOper());
							if(fmatfTPr!=null){
								VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?  ", forma.getIdProsOper());
								ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(forma.getIdProsOper(), ProspectoOperaciones.class);
								Prospecto prospecto = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
										SiafaConstantes.ACTIVO);
								CatUsuarios catUsuarios = (CatUsuarios) siafaManejador.findUniqueByProperties(CatUsuarios.class, "idUsuario = ?  ", forma.getIdUsr());
								ObservacionOperaciones observacionOperaciones = observacion(
										"VOBO FORMALIZACION", catUsuarios, "", "", "", "", "", "");
								observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
								
								List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",forma.getIdUsr());
								for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
									if(SiafaConstantes.SUPERVISOR_CREDITO.equals(element.getId().getCatPerfiles().getCvePerfil()) || SiafaConstantes.GERENTE_CREDITO.equals(element.getId().getCatPerfiles().getCvePerfil()) ||
											SiafaConstantes.DIRECTOR_CREDITO.equals(element.getId().getCatPerfiles().getCvePerfil()) ||
												SiafaConstantes.FORMALIZADOR.equals(element.getId().getCatPerfiles().getCvePerfil())){
													Operaciones operaciones =(Operaciones)siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", forma.getIdProsOper());
													operaciones.getFmatfTCatControlExpediente().setIdControlExpedientes(NumeracionControlExpedientes.CONTROLADO.getId());
													siafaManejador.guardar(operaciones);
									}
								}
								RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
								formatoPagoManejador.guardarRegistroBitacora(forma, forma.getIdProsOper());
								//si esta en el grupo de perfiles que solo ven operaciones de personas morales restringe
								if(formatoPagoManejador.validarUsuarioRevisaMorales(forma.getIdUsr())){
									list = formatoPagoManejador.lstSolicitudes(true );	
								}else{//si esta en el grupo de perfiles que solo ven operaciones de personas fisicas restringe
									if(perfil.equals(SiafaConstantes.PERFIL_FORMALIZADOR))//SOLO ATIENDE solicitudes para p FISICAS
										list = formatoPagoManejador.lstSolicitudes(false );
									else//de lo contrario puede consultar sin restriccion
										list = formatoPagoManejador.lstSolicitudes(null);
								}
								for(int i = 0; i < list.size(); i++){
									if(formatoPagoManejador.tieneRechazo(list.get(i).getIdProsOper())){
										list.get(i).setRechazo("1");							
									}

								}
								forma.setLstConsultaUsuarios(list);
								actualizaUsuarioAtiende(forma);
								tiempo.imprimirConTiempos();
								
								
							}else{
								forma.setMensajePr("FALTA CAPTURAR EL PR...");
								forma.setLstConsultaUsuarios(list);
								//throw new ValidationException("error.validacion", "Falta capturar el PR..." + " ");
							}
						}else{
							
								VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?  ", forma.getIdProsOper());

								ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) siafaManejador.findById(forma.getIdProsOper(), ProspectoOperaciones.class);
								Prospecto prospecto = new Prospecto(prospectoOperacion, vwClientesProspecto.getIdPersona(), TipoPersona.FISICA.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
										SiafaConstantes.ACTIVO);
								CatUsuarios catUsuarios = (CatUsuarios) siafaManejador.findUniqueByProperties(CatUsuarios.class, "idUsuario = ?  ", forma.getIdUsr());
								
								ObservacionOperaciones observacionOperaciones = observacion(
										"VOBO FORMALIZACION", catUsuarios, "", "", "", "", "", "");
							    observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);	
							    
								List<RelUsuarioPerfiles> relUsuarioPerfiles = (List<RelUsuarioPerfiles>) siafaManejador.findByProperties(RelUsuarioPerfiles.class,"id.catUsuarios.idUsuario = ? ",forma.getIdUsr());
								for (RelUsuarioPerfiles element : relUsuarioPerfiles) {
									if( SiafaConstantes.SUPERVISOR_CREDITO.equals(element.getId().getCatPerfiles().getCvePerfil()) || SiafaConstantes.GERENTE_CREDITO.equals(element.getId().getCatPerfiles().getCvePerfil()) ||
											SiafaConstantes.DIRECTOR_CREDITO.equals(element.getId().getCatPerfiles().getCvePerfil()) ||
												SiafaConstantes.FORMALIZADOR.equals(element.getId().getCatPerfiles().getCvePerfil())){
													Operaciones operaciones =(Operaciones)siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", forma.getIdProsOper());
													operaciones.getFmatfTCatControlExpediente().setIdControlExpedientes(NumeracionControlExpedientes.CONTROLADO.getId());
													siafaManejador.guardar(operaciones);
									}
								}
								RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
								formatoPagoManejador.guardarRegistroBitacora(forma, forma.getIdProsOper());
								//si esta en el grupo de perfiles que solo ven operaciones de personas morales restringe
								if(formatoPagoManejador.validarUsuarioRevisaMorales(forma.getIdUsr())){
									list = formatoPagoManejador.lstSolicitudes(true );	
								}else{//si esta en el grupo de perfiles que solo ven operaciones de personas fisicas restringe
									if(perfil.equals(SiafaConstantes.PERFIL_FORMALIZADOR))//SOLO ATIENDE solicitudes para p FISICAS
										list = formatoPagoManejador.lstSolicitudes(false );
									else//de lo contrario puede consultar sin restriccion
										list = formatoPagoManejador.lstSolicitudes(null);
								}
								for(int i = 0; i < list.size(); i++){
									if(formatoPagoManejador.tieneRechazo(list.get(i).getIdProsOper())){
										list.get(i).setRechazo("1");							
									}

								}
								CatParametros catParametros2 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", SiafaConstantes.CORREO_CLIENTE_FORMALIZACION);
								if("ACTIVO".equals(catParametros2.getValor())){
									Operaciones operaciones = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ? ", forma.getIdProsOper());
									formatoPagoManejador.enviarCorreoContrato(  operaciones.getIdOper(),forma.getUser().getUsuario());		
								
						}
								forma.setLstConsultaUsuarios(list);
								actualizaUsuarioAtiende(forma);
								tiempo.imprimirConTiempos();
							    
							    
						}
						
						
						
					}
				}
				
			} else if(forma.getOp().equals("Regresar")){
					RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
					
					//cambiarEstatusSolicitud(forma,forma.getIdProsOper());
					//consultarSolicitudes(list, forma);
					forma.setForward("REGRESAR");
					cargarComboRechazos(forma);
					
					actualizaUsuarioAtiende(forma);
					tiempo.imprimirConTiempos();
			} else if(forma.getOp().equals("Mostrar")){
					RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
					
					FmatfTCatRechazos rechazo = (FmatfTCatRechazos) formatoPagoManejador.obtenerRechazo(forma.getIdProsOper());
					String observacion = (String) formatoPagoManejador.obtenerObservacion(forma.getIdProsOper());
					if(rechazo.getIdRechazo() != null){
						if(rechazo.getIdRechazo().equals(SiafaConstantes.ESTATUS_RECHAZADO) && !observacion.equals("")){
							forma.setMotivo(rechazo.getDescripcion());
							forma.setObservacionMotivo(observacion);
						}
					}

					List<FmatfTBitacoraFormatopago> lstRechazos = (List<FmatfTBitacoraFormatopago>) formatoPagoManejador.obtenerHistorialRechazos(forma.getIdProsOper()); 
					forma.setLstRechazosObs(lstRechazos);
					
					//cambiarEstatusSolicitud(forma,forma.getIdProsOper());
					//consultarSolicitudes(list, forma);
					forma.setForward("MOSTRAR");
					//cargarComboRechazos(forma);
				
					tiempo.imprimirConTiempos();
			}else if(forma.getOp().equals("RegresarCredito")){
					RegistroTiempos tiempo = new RegistroTiempos("CAMBIO_ESTATUS","ACTUALIZAR");
					
					ProspectoOperaciones po =(ProspectoOperaciones) siafaManejador.findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ", Parser.mkLong(forma.getIdProsOper().toString()));
					Operaciones op = (Operaciones) siafaManejador.findUniqueByProperties(Operaciones.class, "prospectoOperaciones.idProsOper = ?", Parser.mkLong(forma.getIdProsOper().toString()));
					VwClientesProspecto vcp = (VwClientesProspecto) siafaManejador.findUniqueByProperties(VwClientesProspecto.class, "idProsOper = ?", Parser.mkLong(forma.getIdProsOper().toString()));
					DatosPerNiveles dpn = (DatosPerNiveles) siafaManejador.findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", po.getDatosPerNiveles().getIdDatosPerNivel());
					CatNivel1 cn = new CatNivel1();
					if(dpn != null){
						cn = (CatNivel1) siafaManejador.findUniqueByProperties(CatNivel1.class, "id.idNivel1 = ?", dpn.getCatNivel1().getId().getIdNivel1());
					}
					
					RelUsuarioNivel relUsuarioNivel = (RelUsuarioNivel) siafaManejador.findUniqueByProperties(RelUsuarioNivel.class, "catUsuarios.idUsuario = ?", forma.getUser().getIdUsuario());
					DatosPerNiveles dpn2 = (DatosPerNiveles) siafaManejador.findUniqueByProperties(DatosPerNiveles.class, "idDatosPerNivel = ?", relUsuarioNivel.getDatosPerNiveles().getIdDatosPerNivel());

					formatoPagoManejador.guardarRegistroBitacora(forma, forma.getIdProsOper());
					
					FmatFtRelReestructurados reestructuradosActualizar = (FmatFtRelReestructurados)siafaManejador.findUniqueByProperties(FmatFtRelReestructurados.class, "prospectoOperaciones.idProsOper = ? ",forma.getIdProsOper());
					if(reestructuradosActualizar!= null){
						enviarCorreoReestructura(op.getNumeroContrato(), cn.getDescripcion(), vcp.getNombreCompletoN(), dpn2.getNombreCompletoN(), forma.getCboRechazo(), forma.getObservacion());
					}else{  
						enviarCorreo(op.getNumeroContrato(), cn.getDescripcion(), vcp.getNombreCompletoN(), dpn2.getNombreCompletoN(), forma.getCboRechazo(), forma.getObservacion());
					}
					
					//formatoPagoManejador.guardarRegistroBitacora(forma.getIdProsOper(), forma.getCboRechazo(), forma.getObservacion(), forma.getOp());
					//consultarSolicitudes(list, forma);
					registrarMensajes(request, SiafaMessageFactory.createActionMessages("rechazo.operacion.guardar"));
					forma.setMensaje(SiafaConstantes.FORMATOPAGO_AREA1);
					forma.setForward("REGRESARCREDITO");
					cargarComboRechazos(forma);
					tiempo.imprimirConTiempos();
			} 
			else if(forma.getOp().equals("Actualizar")) {
				if(perfil.equals(SiafaConstantes.SUPERVISOR_CREDITO) || perfil.equals(SiafaConstantes.PERFIL_ANALISTA) || perfil.equals(SiafaConstantes.PERFIL_DIRECTOR_CREDITO) || perfil.equals(SiafaConstantes.PERFIL_GERENTE_CREDITO)
						||perfil.equals(SiafaConstantes.PERFIL_DIRECTOR_COMERCIAL)){
					
					if(!forma.getCboOficina().equals(0L)){
						forma.setLstConsultaUsuarios(formatoPagoManejador.lstTodasSolicitudesOficina(forma.getCboOficina()));
					}else{
						forma.setLstConsultaUsuarios(formatoPagoManejador.lstTodasSolicitudes());
					}
				}else{
					
//					list = formatoPagoManejador.lstSolicitudes(formatoPagoManejador.validarUsuarioRevisaMorales(forma.getIdUsr()));
					
					//si esta en el grupo de perfiles que solo ven operaciones de personas morales restringe
					if(formatoPagoManejador.validarUsuarioRevisaMorales(forma.getIdUsr())){
						list = formatoPagoManejador.lstSolicitudes(true );	
					}else{//si esta en el grupo de perfiles que solo ven operaciones de personas fisicas restringe
						if(perfil.equals(SiafaConstantes.PERFIL_FORMALIZADOR))//SOLO ATIENDE solicitudes para p FISICAS
							list = formatoPagoManejador.lstSolicitudes(false );
						else//de lo contrario puede consultar sin restriccion
							list = formatoPagoManejador.lstSolicitudes(null);
					}
					for(int i = 0; i < list.size(); i++){
						if(formatoPagoManejador.tieneRechazo(list.get(i).getIdProsOper())){
							list.get(i).setRechazo("1");							
						}

					}
					
					forma.setLstConsultaUsuarios(list);
				}
			}
			else if(forma.getOp().equals("DetalleOp")) {
				actualizaUsuarioAtiende(forma);
				forma.setForward("DETALLEOPERA");
			}else if(forma.getOp().equals("Seguimiento")){
				forma.setOp("Consultar");
				forma.setForward("SEGUIMIENTO");
			}
			cargarCombo(forma);
		}
		
		if(validacionPerfil(forma)){
			forma.setVerPerfil("NO_MOSTRAR_COLUMNAS");
		} else {
			forma.setVerPerfil("MOSTRAR_COLUMNAS");
		}
	}

	/**
	 * Envía un correo electrónico al Analista de Crédito indicando que tiene 
	 * una solicitud rechazada. 
	 * PASO: De Mesa de Control a Analista de Crédito
	 * @author MCHAVEZ
	 * @param idProsOper
	 * @throws FinanMadridException
	 */
	private void enviarCorreo(String mkLong, String oficina, String cliente, String usuario, Long idRechazo, String observacion) throws FinanMadridException,Exception {
		SMTPTempAN smtpan = new SMTPTempAN();

		String[] cc ={""};
		String direccion= "";
		String rechazo = "";
		cc = recuperaCorreosCC("EMAIL_CC_RECH_GENERAL", oficina, mkLong);
		
		FmatfTCatRechazos rechazos = new FmatfTCatRechazos();
		rechazos = (FmatfTCatRechazos) siafaManejador.findById(idRechazo, FmatfTCatRechazos.class);
		
		if(rechazos != null){
			rechazo = rechazos.getDescripcion();
		}
		if(oficina.equals(SiafaConstantes.OFICINA_CENTRO)){
			direccion=recuperaCorreo("EMAIL_RECH_ACENTRO");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch 
			(Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_NORTE)){
			direccion=recuperaCorreo("EMAIL_RECH_NORTE");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}else if(oficina.equals(SiafaConstantes.OFICINA_SUR)){
			direccion=recuperaCorreo("EMAIL_RECH_SUR");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}			
		}else if(oficina.equals(SiafaConstantes.OFICINA_SANTAFE)){
			direccion=recuperaCorreo("EMAIL_RECH_SANTA_FE");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}else if(oficina.equals(SiafaConstantes.OFICINA_GUADALAJARA)){
			direccion=recuperaCorreo("EMAIL_RECH_GDLJR");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_PUEBLA)){
			direccion=recuperaCorreo("EMAIL_RECH_PUEBLA");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}			
		}else if(oficina.equals(SiafaConstantes.OFICINA_CANCUN)){
			direccion=recuperaCorreo("EMAIL_RECH_CANCUN");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_BAJIO)){
			direccion=recuperaCorreo("EMAIL_RECH_BAJIO");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_METRO1)){
			direccion=recuperaCorreo("EMAIL_RECH_METRO1");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_METRO2)){
			direccion=recuperaCorreo("EMAIL_RECH_METRO2");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_NORESTE)){
			direccion=recuperaCorreo("EMAIL_RECH_NORESTE");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_OCCIDENTE)){
			direccion=recuperaCorreo("EMAIL_RECH_OCCIDENTE");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OF_MULTIMARCA)){
			direccion=recuperaCorreo("EMAIL_RECH_MULTIOF");
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	private void enviarCorreoReestructura(String mkLong, String oficina, String cliente, String usuario, Long idRechazo, String observacion) throws FinanMadridException,Exception {
		SMTPTempAN smtpan = new SMTPTempAN();

		String cc[] = new String[4];
		cc[0] = "eledezma@cibanco.com";
		cc[1] = "csantiago@cibanco.com";
		cc[2] = "dhernandez@finanmadrid.com.mx";
		cc[3] = "cobranza@cibanco.com";
		
		String direccion= "";
		String rechazo = "";
		
		FmatfTCatRechazos rechazos = new FmatfTCatRechazos();
		rechazos = (FmatfTCatRechazos) siafaManejador.findById(idRechazo, FmatfTCatRechazos.class);
		
		if(rechazos != null){
			rechazo = rechazos.getDescripcion();
		}
		if(oficina.equals(SiafaConstantes.OFICINA_CENTRO)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch 
			(Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_NORTE)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}else if(oficina.equals(SiafaConstantes.OFICINA_SUR)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}			
		}else if(oficina.equals(SiafaConstantes.OFICINA_SANTAFE)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		}else if(oficina.equals(SiafaConstantes.OFICINA_GUADALAJARA)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_PUEBLA)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}			
		}else if(oficina.equals(SiafaConstantes.OFICINA_CANCUN)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_BAJIO)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_METRO1)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_METRO2)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_NORESTE)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OFICINA_OCCIDENTE)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}else if(oficina.equals(SiafaConstantes.OF_MULTIMARCA)){
			direccion="saguirre@finanmadrid.com.mx";
			try {
				smtpan.send("El contrato "+ mkLong.toString() +" ha sido devuelto", direccion , null, cc, null, false, null, null, mkLong, oficina, cliente, usuario, rechazo, observacion);
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	@SuppressWarnings("unchecked")
	private String recuperaCorreo(String identificador) throws FinanMadridException,Exception {
		String direccion = "";
		
		List <CatParametros> lista = new ArrayList<CatParametros>();
		String msgError ="NO SE ENCUENTRA EMAIL PARA ENVIO DE NOTIFICACION";
		
		//RECUPERA EMAIL PARA
		lista =(List <CatParametros> )super.siafaManejador.findByProperty("descripcion", identificador, CatParametros.class);
		if(lista.size() >0){
			direccion =lista.get(0).getValor(); 
		}else{
			throw new FinanMadridException("error.general",msgError);
		}
		return direccion;
	}
	@SuppressWarnings("unchecked")
	private String[] recuperaCorreosCC(String identificador,String oficina, String mkLong) throws FinanMadridException,Exception {
		String [] ccp ={""};
		
		String correoAsesor = "";
		correoAsesor = formatoPagoManejador.obtenerCorreoAsesor(mkLong);
		
		List <CatParametros> lista = new ArrayList<CatParametros>();
		String msgError ="NO SE ENCUENTRA EMAIL PARA ENVIO DE NOTIFICACION";
		
		//RECUPERA EMAIL PARA
		lista =(List <CatParametros> )super.siafaManejador.findByProperty("descripcion",identificador, CatParametros.class);
		
		if(lista.size() >0){
			String Copia = lista.get(0).getValor();
			
			CatParametros catParametrosCentro = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_CENTRO");
			CatParametros catParametrosNorte = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_NORTE");
			CatParametros catParametrosSur = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_SUR");
			CatParametros catParametrosSantaFe = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_SANTA_FE");
			CatParametros catParametrosGuada = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_GDLJR");
			CatParametros catParametrosPuebla = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_PUEBLA");
			CatParametros catParametrosCancun = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_CANCUN");
			
			CatParametros catParametrosBajio = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_BAJIO");
			CatParametros catParametrosMetro1 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_METRO1");
			CatParametros catParametrosMetro2 = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_METRO2");
			CatParametros catParametrosNoreste = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_NORESTE");
			CatParametros catParametrosOccidente = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_OCCIDENTE");
			CatParametros catParametrosMultiof = (CatParametros) siafaManejador.findUniqueByProperties(CatParametros.class, "descripcion = ? ", "EMAIL_EXTRA_CORDINACION_MULTIOF");
			
			String extras = "";
			
			if(oficina.equals(SiafaConstantes.OFICINA_CENTRO)){
				extras = ","+catParametrosCentro.getValor();
				
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}

			}
			else if(oficina.equals(SiafaConstantes.OFICINA_NORTE)){
				extras = ","+catParametrosNorte.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			else if(oficina.equals(SiafaConstantes.OFICINA_SUR)){
				extras = ","+catParametrosSur.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			else if(oficina.equals(SiafaConstantes.OFICINA_SANTAFE)){
				extras = ","+catParametrosSantaFe.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			else if(oficina.equals(SiafaConstantes.OFICINA_GUADALAJARA)){
				extras = ","+catParametrosGuada.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			else if(oficina.equals(SiafaConstantes.OFICINA_PUEBLA)){
				extras = ","+catParametrosPuebla.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}			
			}
			else if(oficina.equals(SiafaConstantes.OFICINA_CANCUN)){
				extras = ","+catParametrosCancun.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			else if(oficina.equals(SiafaConstantes.OFICINA_BAJIO)){
				extras = ","+catParametrosBajio.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			else if(oficina.equals(SiafaConstantes.OFICINA_METRO1)){
				extras = ","+catParametrosMetro1.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			else if(oficina.equals(SiafaConstantes.OFICINA_METRO2)){
				extras = ","+catParametrosMetro2.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			else if(oficina.equals(SiafaConstantes.OFICINA_NORESTE)){
				extras = ","+catParametrosNoreste.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			else if(oficina.equals(SiafaConstantes.OFICINA_OCCIDENTE)){
				extras = ","+catParametrosOccidente.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			else if(oficina.equals(SiafaConstantes.OF_MULTIMARCA)){
				extras = ","+catParametrosMultiof.getValor();
				if(correoAsesor != null){
					extras = "," + correoAsesor + extras;
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(",");
				}else{
					String concatenacion = Copia+extras;
					ccp =  concatenacion.split(","); 					
				}
			}
			//String prueba = correoAsesor+","+"amarroquin@finanmadrid.com"; 
			//ccp = prueba.split(",");
			
		}else{
			throw new FinanMadridException("error.general",msgError);
		}
		return ccp;
	}
	
	
	@Override
	protected void postOperacion(BaseForm baseForm, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception {
	}
	
	private void actualizaUsuarioAtiende(ConsultaFormatoPagoForm forma)throws ValidationException, FinanMadridException, Exception {
		if(formatoPagoManejador.validarObservacionMesaDcontrol(forma.getIdUsr())){
			//guarda en bitacora
			
			formatoPagoManejador.guardarBitacoraAsignado(forma.getIdProsOper(),forma.getIdUsr());					
		}
	}

	
	private ObservacionOperaciones observacion(String observacion, final CatUsuarios usuario,String referenciasPersonales, String referenciasLaborales, String referenciasAval, String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral) throws FinanMadridException{
		log.debug("Construyendo una observación según la naturaleza de la calificación...");
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			observacionOperaciones.setUsuario(usuario.getUsuario());
			StringBuffer stringBuffer = new StringBuffer();

			if (StringUtils.isNotEmpty(observacion)){
				stringBuffer.append(""+observacion);
			}
			observacionOperaciones.setObservacion(stringBuffer.toString());
			observacionOperaciones.setReferenciasPersonales(referenciasPersonales);
			observacionOperaciones.setReferenciasLaborales(referenciasLaborales);
			observacionOperaciones.setReferenciasAval(referenciasAval);
			observacionOperaciones.setResultadoEstudioSocio(referenciasEstudio);
			observacionOperaciones.setResultadoBuroMoral(resultadoBuroMoral);
			observacionOperaciones.setResultadoTelefonicoMoral(resultadoTelefonicoMoral);
			
			return observacionOperaciones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al construir la observación de la calificación.");
		}
	}

	public void setObservacionesManejador(
			ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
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
	
	
	
	
}
