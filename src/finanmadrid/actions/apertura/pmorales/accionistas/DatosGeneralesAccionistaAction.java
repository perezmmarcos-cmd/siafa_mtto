package finanmadrid.actions.apertura.pmorales.accionistas;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionMessages;

import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.AperturaOperaciones;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.dominio.apertura.MenuAperturaManejador;
import finanmadrid.dominio.apertura.morales.accionista.DatosGeneralesAccionistasManejador;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.apertura.pmorales.accionistas.DatosGeneralesAccionistaForm;
import finanmadrid.persistencia.DAO.ProspectoOperacionesDAO;
import finanmadrid.persistencia.ext.dao.FmatfTProspectosAccionistasExtDAO;
import finanmadrid.persistencia.ext.dao.ProspectoExtDAO;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Fisicas;
import finanmadrid.persistencia.pojo.FmatfTFormatoUnicoMoral;
import finanmadrid.persistencia.pojo.FmatfTSoliciExtranjero;
import finanmadrid.persistencia.pojo.Morales;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
@SuppressWarnings("unchecked")
public class DatosGeneralesAccionistaAction extends Action {
	private static final Log log = LogFactory.getLog(DatosGeneralesAccionistaAction.class);
	
	private StatusOperManejador statusOperManejador = new StatusOperManejador();
	private DatosGeneralesAccionistasManejador handler;
	private ActionMessages mensajes;
	/**
	 * This is the action called from the Struts framework.
	 * @param mapping The ActionMapping used to select this instance.
	 * @param form The optional ActionForm bean for this request.
	 * @param request The HTTP Request we are processing.
	 * @param response The HTTP Response we are processing.
	 * @throws java.lang.Exception
	 * @return
	 */
	public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		mensajes = new ActionMessages();
		ActionErrors errores = new ActionErrors();
		handler = new DatosGeneralesAccionistasManejador();	
		DatosGeneralesAccionistaForm datosGeneralesForm = (DatosGeneralesAccionistaForm) form;
		handler.getCatalogaError().setErrores(new ActionErrors());
		HttpSession session = request.getSession(true);
		Fisicas fisica = new Fisicas();
		Morales morales = new Morales();
		ProspectoExtDAO prosDAO = new ProspectoExtDAO();
		datosGeneralesForm.setForward(SiafaConstantes.SUCCESS);
		List<Prospecto> listaPros = new ArrayList<Prospecto>();
		try {
			obtenerUsuario(datosGeneralesForm, session);
			ProspectoOperaciones prospectoOperacion = handler.getProspectoOperacionesById(Parser.mkLong(datosGeneralesForm.getIdProsOper()));
			if (Str.tieneValor(datosGeneralesForm.getIdPersonaAccionista())) {
				
				
				if("Guardar".equals(datosGeneralesForm.getOp())){
					if(datosGeneralesForm.getTxtCliRfc() != null ){
						if(datosGeneralesForm.getTxtCliRfc().length() == 13){
							fisica = handler.getPersonaFisicaById(Parser.mkLong(datosGeneralesForm.getIdPersonaAccionista()));	
						}else if(datosGeneralesForm.getTxtCliRfc().length() == 12){
							morales = handler.getPersonaMoralById(Parser.mkLong(datosGeneralesForm.getIdPersonaAccionista()));	
						}					
				    }
				}else{
					
					if(datosGeneralesForm.getIdPersonaAccionista() != null){
						listaPros = prosDAO.getProspectos(1L, 23L,datosGeneralesForm.getIdPersonaAccionista(), null, 11L, "'S'", new Long(datosGeneralesForm.getIdProsOper()));
					}
					
					if(!listaPros.isEmpty() ){
						fisica = handler.getPersonaFisicaById(Parser.mkLong(datosGeneralesForm.getIdPersonaAccionista()));	
					}else if(listaPros.isEmpty() ){
						morales = handler.getPersonaMoralById(Parser.mkLong(datosGeneralesForm.getIdPersonaAccionista()));	
					}					
				}
				
				

			
			}
			
			
			
			try {
				
				
				if("Guardar".equals(datosGeneralesForm.getOp())){
					if(datosGeneralesForm.getTxtCliRfc() != null ){
						if(datosGeneralesForm.getTxtCliRfc().length() == 13){
							ejecutarOperacion(prospectoOperacion, fisica, datosGeneralesForm, session, request);
						}else if(datosGeneralesForm.getTxtCliRfc().length() == 12){
							ejecutarOperacionMorales(prospectoOperacion, morales, datosGeneralesForm, session, request);
						}					
				    }
				}else{
					if(!listaPros.isEmpty() ){
						ejecutarOperacion(prospectoOperacion, fisica, datosGeneralesForm, session, request);
					}else if(listaPros.isEmpty() ){
						ejecutarOperacionMorales(prospectoOperacion, morales, datosGeneralesForm, session, request);
					}					
				}

						
						
			} catch (ValidationException ve) {					
					if (ve.isExito()){
						mensajes.add(ActionErrors.GLOBAL_MESSAGE,new ActionMessage(ve.getKey(),ve.getArgs()));
					} else  {
						errores.add(ActionErrors.GLOBAL_MESSAGE,new ActionMessage(ve.getKey(),ve.getArgs()));
					}
			}
			construirMenus(prospectoOperacion, datosGeneralesForm, session, request);
		} catch (UserException ue) {
			log.info(ue.getMessage());
			datosGeneralesForm.setForward(SiafaConstantes.NOSES);
		} catch (Exception e) {
			log.error("Error en datos generales de Accionistas: " + e.getMessage());
			errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.general"));
			datosGeneralesForm.setForward(SiafaConstantes.FAILED);
		}
		if (!mensajes.isEmpty()){
			saveMessages(request, mensajes);			
		}
		if (!errores.isEmpty()){
			saveErrors(request, errores);			
		}
		
		return mapping.findForward(datosGeneralesForm.getForward());
	}

	/**
	 * Obtiene al usuario de una variable en sesion de struts llamada "user"
	 * 
	 * @param session
	 * @throws Exception
	 */
	private void obtenerUsuario(DatosGeneralesAccionistaForm datosGeneralesForm, HttpSession session) throws UserException {
		try {
			datosGeneralesForm.setUser((CatUsuarios) session.getAttribute("ctUsr"));
			log.info(" user: " + datosGeneralesForm.getUser().getUsuario() + " FECHA: " + new Date());
		} catch (Exception e) {
			throw new UserException("error.user.noses","Caduco la sesión del usuario");
		}
	}
	
	/**
	 * Ejecuta la operacion que corresponda al atributo op de la forma
	 * 
	 * @param session
	 * @param request
	 * @param datosGeneralesForm
	 * @throws Exception
	 */
	private void ejecutarOperacion(ProspectoOperaciones prospectoOperacion, Fisicas fisica, DatosGeneralesAccionistaForm datosGeneralesForm, HttpSession session, HttpServletRequest request) throws ValidationException,Exception {
		datosGeneralesForm.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());
		if (datosGeneralesForm.getOp() != null) {
			switch (AperturaOperaciones.getIdByDescription(datosGeneralesForm.getOp())) {
				case GUARDAR:
					
					handler.validarParticipacionTotal(prospectoOperacion.getIdProsOper(), fisica.getIdPersona(),Parser.mkInteger(datosGeneralesForm.getTxtParticipacionPropor()));
					
					if (fisica.getIdPersona() == null) {
						log.info("[INICIANDO] Alta de Accionista...");
						fisica = handler.insertar(prospectoOperacion, fisica, datosGeneralesForm, Rol.ACCIONISTA);
						List accesoriosList = handler.consultarAccionista(prospectoOperacion, fisica, Rol.ACCIONISTA);
						handler.actualizarForma(fisica, accesoriosList, datosGeneralesForm);
						log.info("Alta de aval [TERMINADA] ");
					} else {
						log.info("[INICIANDO] Modificacion de Accionista...");
						List accesoriosList = handler.consultarAccionista(prospectoOperacion, fisica, Rol.ACCIONISTA);
						fisica = handler.actualizar(prospectoOperacion, fisica, accesoriosList, datosGeneralesForm, Rol.ACCIONISTA);
						
						
//						List<FmatfTSoliciExtranjero> listaEliminar = null;
//						if(datosGeneralesForm.getTxtParticipacionPropor() != null){
//							if(!"".equals(datosGeneralesForm.getTxtParticipacionPropor())){
//								FmatfTProspectosAccionistasExtDAO fmatfTProspectosAccionistasExtDAO = new FmatfTProspectosAccionistasExtDAO();
//								listaEliminar = fmatfTProspectosAccionistasExtDAO.getFormatoUnicoExtranjero(prospectoOperacion.getIdProsOper(), new Long(datosGeneralesForm.getIdPersonaAccionista()));
//								for (FmatfTSoliciExtranjero element : listaEliminar) {
//									fmatfTProspectosAccionistasExtDAO.eliminaDBExtranjeroRegimen(element);
//								}
//							}
//						}
						
						
						if(datosGeneralesForm.getIdPersonaAccionista() != null){
							if(!"".equals(datosGeneralesForm.getIdPersonaAccionista())){
				
								ProspectoOperacionesDAO prospectoOperacionesDAO = new ProspectoOperacionesDAO(); 
								FmatfTProspectosAccionistasExtDAO prospectosAccionistasDAO = new FmatfTProspectosAccionistasExtDAO();
								List<FmatfTFormatoUnicoMoral> listaFmatfTFormatoUnicoMoral = prospectosAccionistasDAO.getFormatoUnico(prospectoOperacion.getIdProsOper(), new Long(datosGeneralesForm.getIdPersonaAccionista()));
								if(!listaFmatfTFormatoUnicoMoral.isEmpty()){
									for (FmatfTFormatoUnicoMoral elemento : listaFmatfTFormatoUnicoMoral) {
										prospectoOperacionesDAO.deleteFmatfTFormatoUnicoMoral(elemento);
									}
								}
								
								
								List<FmatfTSoliciExtranjero> listaFmatfTSoliciExtranjero = prospectosAccionistasDAO.getFormatoUnicoExtranjero(prospectoOperacion.getIdProsOper(), new Long(datosGeneralesForm.getIdPersonaAccionista()));
								if(!listaFmatfTSoliciExtranjero.isEmpty()){
									for (FmatfTSoliciExtranjero element : listaFmatfTSoliciExtranjero) {
										prospectoOperacionesDAO.deleteFmatfTSoliciExtranjero(element);
									}
								}
								
							}
						}
						
						
						accesoriosList = handler.consultarAccionista(prospectoOperacion, fisica, Rol.ACCIONISTA);
						handler.actualizarForma(fisica, accesoriosList, datosGeneralesForm);
						log.info("Modificacion de aval [TERMINADA]");						
					}
					//statusOperManejador.verificaOperacion(prospectoOperacion.getIdProsOper(),datosGeneralesForm.getUser().getIdUsuario());
					mensajes.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","El Accionista"));
					break;
				case MODIFICAR:
					log.info("[INICIANDO] Consulta de aperturas...");
					List accesoriosList = handler.consultarAccionista(prospectoOperacion, fisica, Rol.ACCIONISTA);
					handler.actualizarForma(fisica, accesoriosList, datosGeneralesForm);
					log.info("Consulta de aperturas [TERMINADA] ");
					break;
				case ALTA:
					log.info("[INICIANDO] Iniciando Alta de Accionista...");
					datosGeneralesForm.reset();
					log.info("Alta de Accionista [TERMINADO]");
					break;
			}
		} else {
			log.info("[INICIANDO] Consulta de aperturas...");
			List accesoriosList = handler.consultarAccionista(prospectoOperacion, fisica, Rol.ACCIONISTA);
			handler.actualizarForma(fisica, accesoriosList, datosGeneralesForm);
			log.info("Consulta de aperturas [TERMINADA] ");
		}
	}
	
	
	
	private void ejecutarOperacionMorales(ProspectoOperaciones prospectoOperacion, Morales morales, DatosGeneralesAccionistaForm datosGeneralesForm, HttpSession session, HttpServletRequest request) throws ValidationException,Exception {
		datosGeneralesForm.setIdUsr(((CatUsuarios) session.getAttribute("ctUsr")).getIdUsuario());
		if (datosGeneralesForm.getOp() != null) {
			switch (AperturaOperaciones.getIdByDescription(datosGeneralesForm.getOp())) {
				case GUARDAR:
					
					handler.validarParticipacionTotal(prospectoOperacion.getIdProsOper(), morales.getIdPersona(),Parser.mkInteger(datosGeneralesForm.getTxtParticipacionPropor()));
					
					if (morales.getIdPersona() == null) {
						log.info("[INICIANDO] Alta de Accionista...");
						morales = handler.insertarMoralesAccionista(prospectoOperacion, morales, datosGeneralesForm, Rol.ACCIONISTA);
						List accesoriosList = handler.consultarAccionistaMorales(prospectoOperacion, morales, Rol.ACCIONISTA);
						handler.actualizarFormaMorales(morales, accesoriosList, datosGeneralesForm);
						log.info("Alta de aval [TERMINADA] ");
					} else {
						log.info("[INICIANDO] Modificacion de Accionista...");
						List accesoriosList = handler.consultarAccionistaMorales(prospectoOperacion, morales, Rol.ACCIONISTA);
						morales = handler.actualizarMorales(prospectoOperacion, morales, accesoriosList, datosGeneralesForm, Rol.ACCIONISTA);
						accesoriosList = handler.consultarAccionistaMorales(prospectoOperacion, morales, Rol.ACCIONISTA);
						handler.actualizarFormaMorales(morales, accesoriosList, datosGeneralesForm);
						
						if(datosGeneralesForm.getIdPersonaAccionista() != null){
							if(!"".equals(datosGeneralesForm.getIdPersonaAccionista())){
				
								ProspectoOperacionesDAO prospectoOperacionesDAO = new ProspectoOperacionesDAO(); 
								FmatfTProspectosAccionistasExtDAO prospectosAccionistasDAO = new FmatfTProspectosAccionistasExtDAO();
								List<FmatfTFormatoUnicoMoral> listaFmatfTFormatoUnicoMoral = prospectosAccionistasDAO.getFormatoUnico(prospectoOperacion.getIdProsOper(), new Long(datosGeneralesForm.getIdPersonaAccionista()));
								if(!listaFmatfTFormatoUnicoMoral.isEmpty()){
									for (FmatfTFormatoUnicoMoral elemento : listaFmatfTFormatoUnicoMoral) {
										prospectoOperacionesDAO.deleteFmatfTFormatoUnicoMoral(elemento);
									}
								}
								
								
								List<FmatfTSoliciExtranjero> listaFmatfTSoliciExtranjero = prospectosAccionistasDAO.getFormatoUnicoExtranjero(prospectoOperacion.getIdProsOper(), new Long(datosGeneralesForm.getIdPersonaAccionista()));
								if(!listaFmatfTSoliciExtranjero.isEmpty()){
									for (FmatfTSoliciExtranjero element : listaFmatfTSoliciExtranjero) {
										prospectoOperacionesDAO.deleteFmatfTSoliciExtranjero(element);
									}
								}
								
							}
						}
						

						
						log.info("Modificacion de aval [TERMINADA]");						
					}
					//statusOperManejador.verificaOperacion(prospectoOperacion.getIdProsOper(),datosGeneralesForm.getUser().getIdUsuario());
					mensajes.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("exito.guardardo","El Accionista"));
					break;
				case MODIFICAR:
					log.info("[INICIANDO] Consulta de aperturas...");
					List accesoriosList = handler.consultarAccionistaMorales(prospectoOperacion, morales, Rol.ACCIONISTA);
					handler.actualizarFormaMorales(morales, accesoriosList, datosGeneralesForm);
					log.info("Consulta de aperturas [TERMINADA] ");
					break;
				case ALTA:
					log.info("[INICIANDO] Iniciando Alta de Accionista...");
					datosGeneralesForm.reset();
					log.info("Alta de Accionista [TERMINADO]");
					break;
			}
		} else {
			log.info("[INICIANDO] Consulta de aperturas...");
			List accesoriosList = handler.consultarAccionistaMorales(prospectoOperacion, morales, Rol.ACCIONISTA);
			handler.actualizarFormaMorales(morales, accesoriosList, datosGeneralesForm);
			log.info("Consulta de aperturas [TERMINADA] ");
		}
	}
	
	/**
	 * Construye el menu principal y el submen
	 * 
	 * @param prospectoOperacion
	 * @param datosGeneralesForm
	 * @param session
	 * @param request
	 * @throws Exception
	 */
	private void construirMenus(ProspectoOperaciones prospectoOperacion, DatosGeneralesAccionistaForm datosGeneralesForm, HttpSession session, HttpServletRequest request) throws Exception{
		
		MenuAperturaManejador menuManejador = new MenuAperturaManejador();
		session.setAttribute("menuPrincipal", menuManejador.menuPrincipal(prospectoOperacion.getIdProsOper(), Parser.mkLong(datosGeneralesForm.getIdPersona()), "datoGeneralesAccionistas", request.getContextPath(), datosGeneralesForm.getTipoPersona()));
		session.setAttribute("subMenu", new ArrayList());
		
	}
	
}