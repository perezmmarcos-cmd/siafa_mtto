/**
 * CatalogaErrorStruts.java  1.0	26/05/2005
 *
 * Copyright 2004 Hildebrando S.A. Todos los derechos reservados.
 */
package finanmadrid.comun.dominio;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ActionMessages;
import org.apache.struts.util.MessageResources;



/**
 * Clase generica para el manejo de errores
 *
 * @author jbalderas
 * @version 1.0 dec 21, 2009
 */
public class CatalogaMensajeStruts implements ICatalogaMensaje
{
    /**
     * mensajes
     */
    protected ActionMessages mensajes = null;

    /**
     * propiedad log4j rastreo de información de DEBUG
     */

    /**
     * Mensajes usados por la aplicacion
     */
    protected static final MessageResources messages = MessageResources.getMessageResources("finanmadrid.ApplicationResources");

    /**
     * Asignar el valor
     *
     * @param errores Valor
     */
    public void setMensajes(Object mensajes) {
        this.mensajes = (ActionMessages) mensajes;
    }

    /**
     * Obtener los mensajes generados
     *
     * @return Documentar
     */
	public Object getMensajes()
	{
		if(mensajes == null)
			mensajes = new ActionMessages();
        return mensajes;
    }

    /**
     * Cataloga los errores ocurridos dentro del proceso
     *
     * @param mensaje mensaje
     */
    public void catalogaMensaje(String mensaje) 
    {
    	mensajes.add("msg", new ActionMessage(mensaje));
    	//mensajes.add(ActionMessages.GLOBAL_MESSAGE, new ActionMessage(mensaje));
    }

    public void catalogaSiafaMsgParam(String... params) 
    {
    	if(mensajes == null)
    		return;
        ActionMessage mensaje = null;
        switch (params.length) 
        {
	        case 1:
	            mensaje = new ActionMessage(params[0]);
	            break;
	
	        case 2:
	            mensaje = new ActionMessage(params[0],params[1]);
	            break;
	
	        case 3:
	        	mensaje = new ActionMessage(params[0],params[1],params[2]);
	            break;
	
	        case 4:
	        	mensaje = new ActionMessage(params[0],params[1],params[2],params[3]);
	            break;
	       		
	        case 5:
	        	mensaje = new ActionMessage(params[0],params[1],params[2],params[3],params[4]);
	            break;
	            
	        default:
	        	mensaje = new ActionMessage(params[0]);
            break;
        }
        mensajes.add(ActionErrors.GLOBAL_MESSAGE, mensaje);
    }
}
