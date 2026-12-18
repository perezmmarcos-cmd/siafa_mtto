/**
 * 
 */
package finanmadrid.dominio.operaciones.estadisticas;

import finanmadrid.exceptions.FinanMadridException;

/**
 * @author AMARROQUIN
 *
 */
public interface SaldosCierreService {

	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void actualizarSaldosCierre(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void guardarSaldosCarteras(final Long idPeriodo) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @throws FinanMadridException
	 */
	public void guardarSaldosOperaciones(final Long idPeriodo) throws FinanMadridException;

}