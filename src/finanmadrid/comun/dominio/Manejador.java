/**
 * Manejador.java  1.0	21/01/2005
 *
 * Copyright 2004 Hildebrando S.A. Todos los derechos reservados.
 */
package finanmadrid.comun.dominio;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import finanmadrid.dominio.SiafaManejador;


/**
 * Clase encargada de proporcionar una base para las clases manejadoras
 *
 * @author Oliver Murillo Cornejo
 * @version 1.0.0, 20/10/2003
 * 		21/12/2009 jbaldera
 */
public class Manejador extends SiafaManejador
{
    /**
     * Cataloga Mensajes
     */
	protected ICatalogaMensaje catMensaje = new CatalogaMensajeStruts();
    /**
     * Cataloga Errores
     */
	protected ICatalogaError catError = new CatalogaErrorStruts();

    /**
     * Log de Datos
     */
	private static  final Logger LOG = LogManager.getLogger(Manejador.class);

    /**
     * Asignar un valor a catError.
     *
     * @param catalogaError Valor a asignar
     */
    public void setCatalogaError(ICatalogaError catalogaError) {
        this.catError = catalogaError;
    }

    /**
     * Obtener el valor de catError
     *
     * @return catError valor asignado
     */
    public ICatalogaError getCatalogaError() {
        return catError;
    }

    /**
     * Cataloga los errores ocurridos dentro del proceso
     *
     * @param e Excepcion a catalogar
     * @param nombreCampo Nombre del campo proporcionado por el recurso
     */
    public void catalogaError(Exception e, String nombreCampo) {
        catError.catalogaError(e, nombreCampo);
    }

    /**
     * Cataloga los errores ocurridos dentro del proceso
     *
     * @param e Excepcion a catalogar
     * @param nombreCampos Nombre de los campos proporcionados por el recurso
     */
    public void catalogaError(Exception e, String[] nombreCampos) {
        catError.catalogaError(e, nombreCampos);
    }
    
    public void catalogaSiafaErrorParam(Exception e, String... params)
    {
    	catError.catalogaSiafaErrorParam(e, params);
    }

    public void catalogaSiafaMsgParam(String... params) 
    {
    	catMensaje.catalogaSiafaMsgParam(params);
    }
    /**
     * Cataloga los errores ocurridos dentro del proceso
     *
     * @param e Excepcion a catalogar
     */
    public void catalogaError(Exception e) {
    	if(e== null)
    		e = new Exception();
        catError.catalogaError(e, (String) null);
        LOG.error(e.getMessage() , e);
    }
    public boolean cataloga(String msg) {
    	//System.out.println("  msg"+msg);
    	if(msg== null)
    		return false;
        LOG.info(msg);
        return true;
    }

	public ICatalogaMensaje getCatMensaje() {
		return catMensaje;
	}

	public void setCatMensaje(ICatalogaMensaje catMensaje) {
		this.catMensaje = catMensaje;
	}

	public ICatalogaError getCatError() {
		return catError;
	}

	public void setCatError(ICatalogaError catError) {
		this.catError = catError;
	}
}
