package finanmadrid.dominio.procesos.reportes;
/**
 * @author jeanvega
 */
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteDetalleConta;

public interface ReporteDetalleContaService {

	/**
	 * obtiene la informacion correspondiente para el reporte de detalles contables.
	 * 
	 * @author jeanvega
	 * @param bimestre
	 * @param idOperacioness
	 * @return List<ReporteDetalleConta>
	 * @throws FinanMadridException
	 */
	public List<ReporteDetalleConta> generaReporte(String bimestre, String idOperaciones) throws FinanMadridException;

}
