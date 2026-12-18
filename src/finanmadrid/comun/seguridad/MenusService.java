/**
 * 
 */
package finanmadrid.comun.seguridad;

import java.util.List;

import finanmadrid.comun.seguridad.MenusManejador.OrdenamientoMenu;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.menu.Menu;
import finanmadrid.persistencia.pojo.SqlMenus;

/**
 * @author amarroqu
 *
 */
public interface MenusService {

	/**
	 * 
	 * @param idPantalla
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerTituloPantalla(Long idPantalla) throws FinanMadridException;
	
	/**
	 * Regresa los elementos de menu a los que el usuario tiene permiso acceder
	 * 
	 * @param idPantalla
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlMenus> obtenerElementosMenu(Long idPantalla, Long idUsuario) throws FinanMadridException;

	/**
	 * 
	 * @param idPantalla
	 * @param idUsuario
	 * @param ordenamientoMenu
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlMenus> obtenerElementosMenu(Long idPantalla, Long idUsuario, OrdenamientoMenu ordenamientoMenu) throws FinanMadridException;

	/**
	 * 
	 * @param idPantalla
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlMenus> obtenerElementosSubMenu(Long idPantalla, Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param idScr
	 * @param cveObjeto
	 * @param path
	 * @return
	 * @throws FinanMadridException
	 */
	public Menu obtenerElementoMenu(final Long idScr, final Long cveObjeto, final String path ) throws FinanMadridException;
	
	/**
	 * 
	 * @param idScr
	 * @param cveObjeto
	 * @param path
	 * @return
	 * @throws FinanMadridException
	 */
	public Menu obtenerElementoSubMenu(final Long idScr, final Long cveObjeto, final String path ) throws FinanMadridException;
}
