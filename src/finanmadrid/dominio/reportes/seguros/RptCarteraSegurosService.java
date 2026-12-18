/**
 * 
 */
package finanmadrid.dominio.reportes.seguros;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCarteraSeguros;

/**
 * @version 1.0
 * @author MCHAVEZ
 */
public interface RptCarteraSegurosService {

	/**
	 * 
	 * @return lista con toda la cartera viva
	 * @throws FinanMadridException
	 */
	public List<SqlReporteCarteraSeguros> listaCarteraViva() throws FinanMadridException;
	
	/**
	 * 
	 * @return lista con la cartera viva por mes
	 * @throws FinanMadridException
	 */
	public List<SqlReporteCarteraSeguros> listaCarteraVivaMes(String fechaInicio, String fechaFin) throws FinanMadridException;	

	
	/**
	 * 
	 * @return lista con toda la cartera viva
	 * @throws FinanMadridException
	 */
	public List<SqlReporteCarteraSeguros> nvaListaCarteraViva() throws FinanMadridException;
	
	/**
	 * 
	 * @return lista con la cartera viva por mes
	 * @throws FinanMadridException
	 */
	public List<SqlReporteCarteraSeguros> nvaListaCarteraVivaMes(String fechaInicio, String fechaFin) throws FinanMadridException;
}
