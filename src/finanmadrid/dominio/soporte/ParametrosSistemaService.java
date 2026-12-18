/**
 * 
 */
package finanmadrid.dominio.soporte;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatParametros;


/**
 * @author AMARROQUIN
 *
 */
public interface ParametrosSistemaService {

	/**
	 * Consulta parametros del sistema
	 * 
	 * @param clave
	 * @param valor
	 * @param descripcion
	 * @return
	 * @throws FinanMadridException
	 */
	public List<CatParametros> consultarParametros(final Long idParametro, final String valor, final String descripcion) throws FinanMadridException;
	
	/**
	 * 
	 * @param descripcion
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerValorParametro(String descripcion) throws FinanMadridException;
	
	/**
	 * 
	 * Guarda parametro del sistema
	 * 
	 * @param valor
	 * @param descripcion
	 * @throws FinanMadridException
	 */
	public void guardarParametro(final Long idParametro, final String valor, final String descripcion) throws FinanMadridException, ValidationException;
	
	
	/**
	 * Elimina parametro del sistema
	 * 
	 * @param clave
	 * @throws FinanMadridException
	 */
	public void eliminarParametro(final Long idParametro) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void actualizarSingleton() throws FinanMadridException;
	
}
