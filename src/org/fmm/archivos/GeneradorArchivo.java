package org.fmm.archivos;

import hildebrando.framework.util.FechaUtil;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
 * 
 * @author AMARROQUIN
 *
 */
public abstract class GeneradorArchivo {
	private static final Log log = LogFactory.getLog(GeneradorArchivo.class);
	
	
	public GeneradorArchivo() {
		super();
	}


	protected String construirNombreArchivo(String titulo) {
		log.debug("Constuyendo nombre de archivo...");
		StringBuilder nombre = new StringBuilder();
		
		nombre.append(titulo);
		nombre.append("_");
		nombre.append(FechaUtil.getFechaFormateada("yyMMddHHmm"));
		
		return nombre.toString();
	}
	
	
	
}
