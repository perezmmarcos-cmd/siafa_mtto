package org.fmm.archivos.batch;

import org.fmm.archivos.ArchivoException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BatchService {

	/**
	 * En este metodo se aplican las reglas de negocio para procesar la información obtenida el archivo. 
	 * 
	 * @return
	 */
	public String procesarObjecto(Object bean) throws ArchivoException;
	
	
	
	
	
}
