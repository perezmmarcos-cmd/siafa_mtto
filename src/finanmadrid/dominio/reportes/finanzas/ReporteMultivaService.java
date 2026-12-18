package finanmadrid.dominio.reportes.finanzas;

import java.util.Date;
import java.util.List;
import java.util.Map;

import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.ReporteMultivaPagos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface ReporteMultivaService {

	/**
	 * 
	 * @param hoja
	 * @param idPeriodo
	 * @param fechaInicio
	 * @param fechaFin
	 * @return
	 * @throws FinanMadridException
	 */
	public List<ReporteMultivaPagos>  constularMultivaPagos(ArchivosExcelHoja hoja,final Long idPeriodo, final Date fechaInicio, final Date fechaFin) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPeriodo
	 * @param fechaInicio
	 * @param fechaFin
	 * @return
	 * @throws FinanMadridException
	 */
	public Map<String,List<?>> constularMultivaPagos(final Long idPeriodo, final Date fechaInicio, final Date fechaFin) throws FinanMadridException;
}
