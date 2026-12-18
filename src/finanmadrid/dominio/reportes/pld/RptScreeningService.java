package finanmadrid.dominio.reportes.pld;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.SqlReporteScreening;

/**
 * @author MCHAVEZ
 *
 */
public interface RptScreeningService {

	/**
	 * 
	 * @return lista con información general de solicitudes SIAFA
	 * @throws FinanMadridException
	 */
	public List<SqlReporteScreening> listaScreening(String fechaInicio, String fechaFin, Long idEstatus, Long tipoRelacion) throws FinanMadridException;

}
