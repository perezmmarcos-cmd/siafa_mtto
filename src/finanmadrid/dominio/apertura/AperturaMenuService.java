package finanmadrid.dominio.apertura;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.forms.apertura.menu.Menu;

public interface AperturaMenuService {

	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param pageId
	 * @param path
	 * @param tipo
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Menu> menuPrincipal(Long idProsOper, Long idPersona, String pageId, String path, String tipo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param path
	 * @param pageId
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Menu> subMenuFisica(Long idProsOper, Long idPersona, String path, String pageId) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param path
	 * @param pageId
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Menu> subMenuMoral(Long idProsOper, Long idPersona, String path, String pageId) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param path
	 * @param pageId
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Menu> subMenuOperacion(Long idProsOper, String path, String pageId) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param path
	 * @param pageId
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Menu> subMenuFisicaAval(Long idProsOper, Long idPersona, String path, String pageId) throws FinanMadridException;
	
	/**
	 * 
	 * @param idProsOper
	 * @param idPersona
	 * @param path
	 * @param pageId
	 * @return
	 * @throws FinanMadridException
	 */
	public List<Menu> subMenuMoralAval(Long idProsOper, Long idPersona, String path, String pageId) throws FinanMadridException;
}
