package org.fmm.archivos.batch;

import finanmadrid.exceptions.FinanMadridException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface LoteableService {

	/**
	 * En este metodo se aplican las reglas de negocio para procesar la información obtenida el archivo. 
	 * 
	 * @return
	 */
	public void procesarObjecto(Long consecutivo, Object... param) throws FinanMadridException;
	
	
	
	
	
}
