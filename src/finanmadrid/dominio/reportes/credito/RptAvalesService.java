/**
 * 
 */
package finanmadrid.dominio.reportes.credito;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.SqlReporteAvales;

/**
 * @author MCHAVEZ
 * @since 30/07/2019
 *
 */
public interface RptAvalesService {

	/**
	 * 
	 * @return Lista de información requerida para el reporte de Avales Vigentes.
	 * @throws FinanMadridException
	 */
	public List<SqlReporteAvales> listaAvales(List<Long> lstSolicitudes, Long idPropietario) throws FinanMadridException;

	/**
	 * 
	 * @return Lista de contratos y solicitudes que cayeron en Liquidación y Fallido
	 * @throws FinanMadridException
	 */
	public List<Long> listaLiqFallidos(Long[] idPropietario, String periodo) throws FinanMadridException;
	
}
