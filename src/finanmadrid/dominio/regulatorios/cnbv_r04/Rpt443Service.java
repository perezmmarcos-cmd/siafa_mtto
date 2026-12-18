package finanmadrid.dominio.regulatorios.cnbv_r04;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.SqlReporte443;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface Rpt443Service {

	/**
	 * Guarda en base de datos el reporte generado
	 * 
	 * @param idPeriodo
	 * @param contenidoList
	 * @throws FinanMadridException
	 */
	public void guardarReporte(final Long idPeriodo, List<SqlReporte443> contenidoList, Long idUsuario) throws FinanMadridException;
}
