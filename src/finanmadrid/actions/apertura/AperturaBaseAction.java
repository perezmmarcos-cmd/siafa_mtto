package finanmadrid.actions.apertura;

import hildebrando.framework.logging.Logger;

import java.io.IOException;

import javax.servlet.ServletException;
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

import finanmadrid.actions.apertura.consultas.AperturaConsultaAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.operaciones.StatusOperManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.UserException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.forms.apertura.AperturaBaseForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

public abstract class AperturaBaseAction extends Action {	
	private static final Log logBase = LogFactory.getLog(AperturaConsultaAction.class);
	protected StatusOperManejador estatusOperManejador = new StatusOperManejador();
	
	public ActionForward execute(ActionMapping mapping, ActionForm form,HttpServletRequest request, HttpServletResponse response) 
	throws IOException, ServletException {
		HttpSession session = request.getSession(true);
		AperturaBaseForm aperturaBaseForm = (AperturaBaseForm) form;
		aperturaBaseForm.setForward(SiafaConstantes.EXITO);		
				
		try {
			obtenerUsuario(aperturaBaseForm, session);
			
			ActionMessages mensajes = new ActionMessages();
			ActionErrors errores = new ActionErrors();
			try {
				preOperacion(aperturaBaseForm, session, request, response);
				try {
					ejecutarOperacion(aperturaBaseForm, session, request, response);
				} catch (ValidationException ve) {
					if (ve.isExito()){
						mensajes.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(ve.getKey(),ve.getArgs()));
					} else  {
						errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(ve.getKey(),ve.getArgs()));
					}
				}
				postOperacion(aperturaBaseForm, session, request, response);
			} catch (FinanMadridException e) {
				Logger.log(Logger.ERROR, "USUARIO: " + aperturaBaseForm.getUser().getUsuario() + " ERROR:" + "Error general en Apertura.");			
				e.printStackTrace();
				errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(e.getKey(),e.getArgs()));
			} catch (Exception e) {
				Logger.log(Logger.ERROR, "USUARIO: " + aperturaBaseForm.getUser().getUsuario() + " ERROR:" + e.getMessage());
				errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.general"));				
			}
			if (!mensajes.isEmpty()){
				saveMessages(request, mensajes);			
			}
			if (!errores.isEmpty()){
				saveErrors(request, errores);			
			}
			
		} catch (UserException ue) {			
			Logger.log(Logger.ERROR,"Error en Usuario: " + ue.getMessage());
			aperturaBaseForm.setForward(SiafaConstantes.NOSES);
		}
		
		return mapping.findForward(aperturaBaseForm.getForward());
	}		
	
	/**
	 * Obtiene al usuario de una variable en sesion de struts llamada "ctUsr"
	 * 
	 * @param aperturaBaseForm
	 * @param session
	 * @throws UserException
	 */
	private void obtenerUsuario(AperturaBaseForm aperturaBaseForm, HttpSession session) throws UserException {
		try {
			aperturaBaseForm.setUser((CatUsuarios) session.getAttribute("ctUsr"));
			logBase.info("USUARIO: " + aperturaBaseForm.getUser().getUsuario());
		} catch (Exception e) {
			throw new UserException("error.user.noses","Caduco la sesión del usuario");
		}
	}
	
	/**
	 * Instrucciones requeridas para preparar el ambiénte de la operación a ejecutar 
	 * 
	 * @param aperturaform
	 * @param session
	 * @param request
	 * @param response
	 * @throws FinanMadridException
	 * @throws Exception
	 */
	protected abstract void preOperacion(AperturaBaseForm aperturaform, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception;
	
	/**
	 * Configura un conjunto de operaciones a seleccionar mediante el atributo op del objecto aperturaform 
	 * 
	 * @param aperturaform
	 * @param session
	 * @param request
	 * @param response
	 * @throws ValidationException
	 * @throws FinanMadridException
	 * @throws Exception
	 */
	protected abstract void ejecutarOperacion(AperturaBaseForm aperturaform, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws ValidationException, FinanMadridException, Exception;
	
	/**
	 * Instrucciones que cirran la ejecución de la operación 
	 * 
	 * @param aperturaform
	 * @param session
	 * @param request
	 * @param response
	 * @throws FinanMadridException
	 * @throws Exception
	 */
	protected abstract void postOperacion(AperturaBaseForm aperturaform, HttpSession session, HttpServletRequest request, HttpServletResponse response) throws FinanMadridException, Exception;
	
	
}
