/**
 * 
 */
package finanmadrid.dominio.catalogos.tarifas;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.exceptions.FinanMadridException;

/**
 * @author AMARROQUIN
 *
 */
public interface CanalesService {
	
	/**
	 * 
	 * @param cveTarifa
	 * @param existe
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarCanalesTarifa(final Long cveTarifa, final Boolean existe) throws FinanMadridException;
	
	/**
	 * 
	 * @param cveCanal
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ClaveDescripcion> consultarTarifas(final Long cveCanal, final Boolean existe) throws FinanMadridException;
	
	
	/**
	 * 
	 * @param cveCanal
	 * @param cveTarifas
	 * @throws FinanMadridException
	 */
	public void guardarTarifas(final Long cveCanal, final Long... cveTarifas) throws FinanMadridException;
	
	
}
