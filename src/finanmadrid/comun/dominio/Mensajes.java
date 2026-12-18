/**
 * Mensajes.java  1.0	Oct 4, 2004
 *
 * Copyright 2004 Hildebrando S.A. Todos los derechos reservados.
 */
package finanmadrid.comun.dominio;

import org.apache.struts.util.MessageResources;


/**
 *  Clase de ayuda para la obtencion de mensajes del archivo properties
 *
 * @author Oliver Murillo Cornejo
 * @version 1.0 Oct 4, 2004
 */
public class Mensajes 
{
    public static final MessageResources messages = MessageResources.getMessageResources("finanmadrid.ApplicationResources");
    //public static final MessageResources parameters = MessageResources.getMessageResources("finanmadrid.ApplicationParameters");
    //public static final MessageResources constants = MessageResources.getMessageResources("finanmadrid.ApplicationConstants");
}