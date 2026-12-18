package finanmadrid.actions;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.Globals;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionMessages;
import org.apache.struts.util.PropertyMessageResources;

/**
 * Fabrica de mensajes. Auxiliar para la creación de mensajes nativos de struts 1.1 
 * 
 * 
 * @author amarroqu - Versión inicial
 * @since 18/01/2010
 * @version 1.0
 */
public class SiafaMessageFactory {
	private static Log log = LogFactory.getLog(SiafaMessageFactory.class);
		
	/**
	 * 
	 * @param request
	 * @param key
	 * @param args
	 * @return
	 */
	public static String getMessageResource(final HttpServletRequest request, final String key, final String... args){
		String mensaje = null;
		PropertyMessageResources p = (PropertyMessageResources)request.getAttribute(Globals.MESSAGES_KEY);
		if (args != null && args.length > 0) {
			mensaje = p.getMessage(key, args);
		} else {
			mensaje = p.getMessage(key);
		}
		return mensaje;
	}
	
	/**
	 * 
	 * @param request
	 * @param locale
	 * @param key
	 * @param args
	 * @return
	 */
	public static String getMessageResource(final HttpServletRequest request, final Locale locale, final String key, final String... args){
		String mensaje = null;
		PropertyMessageResources p = (PropertyMessageResources)request.getAttribute(Globals.MESSAGES_KEY);
		if (args != null && args.length > 0) {
			mensaje = p.getMessage(locale, key, args);	
		} else {
			mensaje = p.getMessage(locale, key);
		}
		return mensaje;
	}
	
	/**
	 * Regresa un ActionMessages. Genera un solo ActionMessage
	 * 
	 * @param key - Llave en ApplicationResources.properties
	 * @return ActionMessages
	 */
	public static ActionMessages createActionMessages(final String key){
		log.debug("Generando ActionMessages...");
		ActionMessages mensajes = new ActionMessages();
		mensajes.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(key));
		return mensajes;
	}
	
	/**
	 * Regresa un ActionMessages. Genera un solo ActionMessage
	 * 
	 * @param key - Llave en ApplicationResources.properties
	 * @param args - Argumentos en ApplicationResources.properties
	 * @return ActionMessages
	 */
	public static ActionMessages createActionMessages(final String key, final String... args){
		log.debug("Generando ActionMessages...");
		ActionMessages mensajes = new ActionMessages();
		mensajes.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(key, args));
		return mensajes;
	}
	
	
	/**
	 * Regresa un ActionMessages. Genera tantos ActionMessages como cantidad de elementos tenga la lista.
	 * 
	 * @param keys - Lista de llaves en ApplicationResources.properties
	 * @return ActionMessages
	 */
	public static ActionMessages createActionMessages(final List<String> keys){
		log.debug("Generando ActionMessages...");
		ActionMessages actionMensajes = new ActionMessages();
		for (String key : keys) {
			actionMensajes.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(key));
		}
		return actionMensajes;
	}
	
	/**
	 * Regresa un ActionMessages. Genera tantos ActionMessages como cantidad de elementos tenga el mapa.
	 * 
	 * @param messages
	 * @return ActionMessages
	 */
	public static ActionMessages createActionMessages(final Map<String,String[]> messages){
		log.debug("Generando ActionMessages...");
		ActionMessages actionMensajes = new ActionMessages();
		for (String key : messages.keySet()) {
			actionMensajes.add(ActionErrors.GLOBAL_MESSAGE, new ActionMessage(key, messages.get(key)));
		}
		return actionMensajes;
	}
}
