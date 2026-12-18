package finanmadrid.exceptions;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.util.MessageResources;

import finanmadrid.comun.dominio.Str;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.forms.BaseForm;
/**
 * Manejador de excepciones SIAFA para Struts 1.1
 * 
 * @author amarroqu
 * @since 18/01/2011
 *
 */
public class SiafaHandlerException {
	private static Log log = LogFactory.getLog(SiafaHandlerException.class);
	
	
	private static MessageResources messageResources = MessageResources.getMessageResources("finanmadrid.ApplicationResources");
	public static ActionErrors handler(final Exception e){
		ActionErrors errores = new ActionErrors();
		handler(e,errores);
		
		return errores;
	}
	
	public static void handler(final Exception e, final ActionErrors errores){
		try {
			
			throw e;
		} catch (UserException e2) {
			log.warn(e2.toString() + ": " + messageResources.getMessage("error.user"));
			errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.user"));			
		} catch (ValidationException e2) {
			if (Str.esVacio(e2.getKey())){
				log.warn(e2.toString() + ": " + messageResources.getMessage("error.validacion", e2.getArgs()) );
				errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.validacion", e2.getArgs()));
			} else {
				log.warn(e2.toString() + ": " + messageResources.getMessage(e2.getKey(), e2.getArgs()) );
				errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(e2.getKey(), e2.getArgs()));
			}
		} catch (FinanMadridException e2) {
			if (Str.esVacio(e2.getKey())){
				log.error(e2.toString() + ": " + messageResources.getMessage("error.general", e2.getArgs()) );
				errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.general", e2.getArgs()));
			} else {
				log.error(e2.toString() + ": " + messageResources.getMessage(e2.getKey(), e2.getArgs()) );
				errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(e2.getKey(), e2.getArgs()));
			}
			e.printStackTrace();
		} catch (Exception e2) {
			log.error(e2.toString());
			errores.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.general",e.getMessage()));
			e.printStackTrace();
		}
	} 
	
	public static void handler(final Exception e, final BaseForm form){
		try {
			
			form.setForward(SiafaConstantes.FALLA);
			throw e;
		} catch (UserException e2) {
			log.warn(e2.toString() + ": " + messageResources.getMessage("error.user"));
			form.setForward(SiafaConstantes.NOSES);
			form.getErrores().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.user"));			
		} catch (ValidationException e2) {
			if (Str.esVacio(e2.getKey())){
				log.warn(e2.toString() + ": " + messageResources.getMessage("error.validacion", e2.getArgs()) );
				form.getErrores().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.validacion", e2.getArgs()));
			} else {
				log.warn(e2.toString() + ": " + messageResources.getMessage(e2.getKey(), e2.getArgs()) );
				form.getErrores().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(e2.getKey(), e2.getArgs()));
			}
		} catch (FinanMadridException e2) {
			
			
			if (Str.esVacio(e2.getKey())){
				log.error(e2.toString() + ": " + messageResources.getMessage("error.general", e2.getArgs()) );
				form.getErrores().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.general", e2.getArgs()));
			} else {
				log.error(e2.toString() + ": " + messageResources.getMessage(e2.getKey(), e2.getArgs()) );
				form.getErrores().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(e2.getKey(), e2.getArgs()));
			}
			e.printStackTrace();
		} catch (Exception e2) {
			form.getErrores().add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage("error.general",e.getMessage()));
			e.printStackTrace();
		}
	} 
	

	
	public static String obtenerMensaje(Exception e) {
		
		String mensaje = "";
		
		if ( e instanceof ValidationException ) {
			ValidationException v = (ValidationException)e;			
			for(String arg: v.getArgs()){
				mensaje =  " " + arg; 
			}
		} else if ( e instanceof FinanMadridException ) {
			FinanMadridException f = (FinanMadridException) e;			
			for(String arg: f.getArgs()){
				mensaje =  " " + arg; 
			}
		} else {
			mensaje = e.getLocalizedMessage();
			
		}
		
		if (StringUtils.isBlank(mensaje)) {
			mensaje = e.getMessage();
		}
		
		if (StringUtils.isBlank(mensaje)) {
			mensaje = " Error no identificado";
		}
		
		return mensaje;
	}
	
	
}
