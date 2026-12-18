/**
 * 
 */
package finanmadrid.dominio.reportes.finanzas;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.reportes.transacciones.SqlFah;

/**
 * @author AMARROQUIN
 *
 */
public interface FahService {

	/**
	 * 
	 * @param idProceso
	 * @return
	 * @throws FinanMadridException
	 */
	public String enviarArchivoTransaccional(final Long idPeriodo, final Long idProceso, final Long idTransaccion, final String numContrato) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param idProceso
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlFah> consultarArchivoTransaccional(final Long idPeriodo, final Long idProceso, final Long idTransaccion, final String numContrato) throws FinanMadridException, ValidationException;
	
}
