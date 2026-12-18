package finanmadrid.dominio.procesos.factura;

import finanmadrid.exceptions.FinanMadridException;

/**
 * @author MCHAVEZ
 * @version 1.0
 */

public interface BatchFacturacionService {

	/**
	 * 
	 * @param idUsuario
	 * @throws FinanMadridException
	 */
	public void generarFacturacion(Long idUsuario) throws FinanMadridException;
	
}
