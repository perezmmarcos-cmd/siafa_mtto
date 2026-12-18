package finanmadrid.persistencia.autorizaciones;

import java.util.Set;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * 
 * @version 1.0.0 17-02-2010 
 * @author amarroqu
 */
public interface AutorizacionesDAO {

	/**
	 * 	
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public Set<CatPerfiles> getPerfilesFromUser(final CatUsuarios usuario) throws FinanMadridException;
	
}


