/**
 * 
 */
package finanmadrid.dominio.reportes.riesgos;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.SqlReporteDiasDeAtraso;

/**
 * @author MCHAVEZ
 *
 */
public interface RptDiasDeAtrasoService {

	/**
	 * 
	 * @return lista con bitacora de rechazos de formato de pago por mes
	 * @throws FinanMadridException
	 */
	public List<SqlReporteDiasDeAtraso> listaDiasDeAtraso(String fechaFin, Long tipoCartera) throws FinanMadridException;

}
