package finanmadrid.dominio.autorizaciones;


import java.util.Set;

import finanmadrid.dominio.SiafaService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * Comportamiento general del modulo autorizaciones
 *  
 * @author amarroqu
 */
public interface AutorizacionesService extends SiafaService{
	
	/**
	 * Regresa un Set de los perfiles relacionados con el Usuario
	 * 
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public Set<CatPerfiles> getPerfilesFromUser(CatUsuarios usuario) throws FinanMadridException;
	
	/**
	 * Regresa fecha en que se actualizo password de buró de crédito
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public CatParametros getFechaBuro() throws FinanMadridException;
			
}