/**
 * CatalogaErrorStruts.java  1.0	26/05/2005
 *
 * Copyright 2004 Hildebrando S.A. Todos los derechos reservados.
 */
package finanmadrid.comun.dominio;

import java.sql.SQLException;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.util.MessageResources;

import finanmadrid.exceptions.FinanMadridException;


/**
 * Clase generica para el manejo de errores
 *
 * @author Oliver Murillo Cornejo
 * @version 1.0 Sep 28, 2004
 */
public class CatalogaErrorStruts implements ICatalogaError 
{
    /**
     * Errores
     */
    protected ActionErrors errores = null;

    /**
     * propiedad log4j rastreo de información de DEBUG
     */
    //private static final Logger log = Logger.getLogger(CatalogaErrorStruts.class);

    /**
     * Mensajes usados por la aplicacion
     */
    protected static final MessageResources messages = MessageResources.getMessageResources("finanmadrid.ApplicationResources");

    /**
     * Asignar el valor
     *
     * @param errores Valor
     */
    public void setErrores(Object errores) {
        this.errores = (ActionErrors) errores;
    }

    /**
     * Obtener los errores generados
     *
     * @return Documentar
     */
    public Object getErrores() {
    	if(errores == null)
    		errores = new ActionErrors();
        return errores;
    }

    /**
     * Cataloga los errores ocurridos dentro del proceso
     *
     * @param e Excepcion a catalogar
     * @param nombreCampo Nombre del campo proporcionado por el recurso
     */
    public void catalogaError(Exception e, String nombreCampo) {
        //log.warn("Excepcion->" + e.toString() + "<--nombreCampo-->" + nombreCampo);
		if(errores == null)
    		return;
        if (e instanceof SQLException) {
            //log.warn("Error SQL->" + ((SQLException) e).getErrorCode() + "<--" + e);

            if (
                (((SQLException) e).getErrorCode() < -10000)
                    || (((SQLException) e).getErrorCode() == 0)) {
                errores.add(
                    ActionErrors.GLOBAL_MESSAGE,
                    new ActionMessage("error.comunicacion"));
            } else {
                errores.add(
                    ActionErrors.GLOBAL_MESSAGE,
                    new ActionMessage("error.query"));
            }
        } else if (e instanceof FinanMadridException) {
        	catalogaFinanMadridException((FinanMadridException) e, nombreCampo);
        } else {
            errores.add(ActionErrors.GLOBAL_MESSAGE,new ActionMessage(nombreCampo));
        }
    }

    /**
     * Cataloga los errores ocurridos dentro del proceso
     *
     * @param e Excepcion a catalogar
     * @param valores Nombres de los campos proporcionado por el recurso
     */
    public void catalogaError(Exception e, String[] valores) 
    {
		if(errores == null)
    		return;
        if (e instanceof FinanMadridException) 
        {
//            ActionMessage mensaje = null;

//            switch (((FinanMadridException) e).getId()) 
//            {
//	            case ConstantesException.FECHA_INVALIDA:
//	                mensaje = new ActionMessage("errors.date.before", messages.getMessage(valores[0]), messages.getMessage(valores[1]));
//	                errores.add(ActionErrors.GLOBAL_MESSAGE, mensaje);
//	                break;
//	
//	            default:
//	                catalogaError(e, valores[0]);
//            }
        }
    }

    public void catalogaSiafaErrorParam(Exception e, String...params) 
    {
        ActionMessage mensaje = null;
        switch (params.length) 
        {
        	case 0:
        		mensaje = new ActionMessage("msg.error",e.getMessage());
        		break;
	        case 1:
	            mensaje = new ActionMessage(params[0], e.getMessage());
	            break;
	        case 2:
	            mensaje = new ActionMessage(params[0],params[1], e.getMessage());
	            break;
	        case 3:
	        	mensaje = new ActionMessage(params[0],params[1],params[2], e.getMessage());
	            break;
	        case 4:
	        	mensaje = new ActionMessage(params[0],params[1],params[2],params[3], e.getMessage());
	            break;
	        default:
        		mensaje = new ActionMessage("msg.error",e.getMessage());
	        	break;
        }
		if(errores == null)
    		return;
        errores.add(ActionErrors.GLOBAL_MESSAGE, mensaje);
    }
    /**
     * Catalogar los errores de FinanMadrid Exception
     *
     * @param e
     * @param nombreCampo
     */
    private void catalogaFinanMadridException(FinanMadridException e, String nombreCampo) 
    {
        ActionMessage mensaje = null;

//        switch (e.getId()) 
//        {
//	        case ConstantesException.DATOS_ASOCIADOS:
//	            mensaje = new ActionMessage("error.datosAsociados", messages.getMessage(nombreCampo));
//	            break;
//	
//	        case ConstantesException.REGISTRO_INEXISTENTE:
//	            mensaje = new ActionMessage("error.registroInexistente",messages.getMessage(nombreCampo) );
//	            break;
//	
//	        case ConstantesException.INSERCION_INVALIDA:
//	            mensaje = new ActionMessage("error.insercionInvalida", messages.getMessage(nombreCampo));
//	            break;
//	
//	        case ConstantesException.VALOR_INVALIDO:
//	            mensaje = new ActionMessage("error.valorInvalido", messages.getMessage(nombreCampo));
//	            break;
//	
//	        case ConstantesException.REGISTRO_DUPLICADO:
//	            mensaje = new ActionMessage("error.registroDuplicado");
//	            break;
//	
//	
//	        case ConstantesException.ERROR_PARSER:
//	            mensaje = new ActionMessage("error.parser");
//	            break;
//	
//	
//	        case ConstantesException.NO_DATOS:
//	            mensaje = new ActionMessage("mensaje.consulta.nodatos");
//	            break;
//	
//	        case ConstantesException.USUARIO_INVALIDO:
//	            mensaje = new ActionMessage("error.usuarioInvalido");
//	            break;        	
//	       		
//	        default:
//	            mensaje = new ActionMessage(nombreCampo);
//	            break;
//        }
		if(errores == null)
    		return;
        errores.add(ActionErrors.GLOBAL_MESSAGE, mensaje);
    }
    
    public boolean isError()
    {
    	return errores==null?false:!errores.isEmpty();
    }
}
