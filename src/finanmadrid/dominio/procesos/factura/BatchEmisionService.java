package finanmadrid.dominio.procesos.factura;

import finanmadrid.exceptions.FinanMadridException;

/**
 * @author MCHAVEZ
 * @version 1.0
 */

public interface BatchEmisionService {

	/**
	 * 
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void generarEmision(Long idUsuario, Long idPropietario) throws FinanMadridException;
	
}
