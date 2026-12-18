package finanmadrid.dominio.reportes.auditoria;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.SqlReporteAccionistas;

/**
 * @author MCHAVEZ
 * @since 22/12/2015
 *
 */

public interface RptAccionistasService {

	/**
	 * 
	 * @return lista de Accionistas por rango de fechas	
	 * @throws FinanMadridException
	 */
	public List<SqlReporteAccionistas> listaAccionistas(String fechaInicio, String fechaFin) throws FinanMadridException;
	
	
	/**
	 * 
	 * @return lista de Accionistas	
	 * @throws FinanMadridException
	 */
	public List<SqlReporteAccionistas> listaAccionistas() throws FinanMadridException;
}
