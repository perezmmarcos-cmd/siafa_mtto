/**
 * 
 */
package finanmadrid.comun.seguridad;

import finanmadrid.exceptions.FinanMadridException;

/**
 * @author amarroqu
 *
 */
public interface BotonService {

	/**
	 * 
	 * @param idUsuario
	 * @param idObjeto
	 * @return
	 * @throws FinanMadridException
	 */
	public boolean usuarioTienePermiso(Long idUsuario, Long idObjeto) throws FinanMadridException;
	
	
}
