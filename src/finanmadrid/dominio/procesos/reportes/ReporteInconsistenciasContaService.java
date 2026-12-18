package finanmadrid.dominio.procesos.reportes;
/**
 * @author jeanvega
 */
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteInconsistenciasConta;

public interface ReporteInconsistenciasContaService {

	/**
	 * obtiene la informacion correspondiente para el reporte de inconsistencias contables.
	 * 
	 * @author jeanvega
	 * @param bimestre
	 * @param idOperacioness
	 * @return List<ReporteDetalleConta>
	 * @throws FinanMadridException
	 */
	public List<ReporteInconsistenciasConta> generaReporte(String bimestre, Long[] propietario) throws FinanMadridException;

}
