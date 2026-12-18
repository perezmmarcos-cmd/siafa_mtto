package finanmadrid.dominio.regulatorios.cargaInfoCarteraConsumo;

import finanmadrid.beans.regulatorios.CalificaBean;
import finanmadrid.exceptions.FinanMadridException;

/**
 * @author MCHAVEZ
 * @version 1.0.0 19/05/2017 
 */

public interface InfoCarteraConsumoService {

	/**
	 * 
	 * @param idPeriodo
	 * @param idUsuario
	 * @param calificaBean
	 * @throws FinanMadridException
	 */
	public void guardarCalificaBuro(Long idPeriodo, Long idUsuario, CalificaBean calificaBuroBean) throws FinanMadridException;
	
}
