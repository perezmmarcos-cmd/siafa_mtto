package finanmadrid.dominio.procesos.cobros;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * 
 * @author MCHAVEZ
 * @version 1.0
 */

public interface ReversoDetalleCobrosService {

	/**
	 * Reversar un cobro 
	 * @param forma
	 */
	public void ejecutarReverso(Long idOper, Long idReverso, CatUsuarios user, String temp) throws FinanMadridException, ValidationException;

}
