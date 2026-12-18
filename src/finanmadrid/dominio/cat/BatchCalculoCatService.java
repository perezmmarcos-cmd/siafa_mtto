package finanmadrid.dominio.cat;

import finanmadrid.exceptions.FinanMadridException;


/**
 * 
 * @author AMARROQUIN
 *
 */
public interface BatchCalculoCatService {

	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void generarCalculoCat(Long idUsuario) throws FinanMadridException;
	
}
