/**
 * 
 */
package finanmadrid.dominio.contabilidad.cierre;

import finanmadrid.exceptions.FinanMadridException;

/**
 * @author AMARROQUIN
 *
 */
public interface SaneamientoService {

	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void ejecutarSaneamientoGeneral() throws FinanMadridException;
	
	
}
