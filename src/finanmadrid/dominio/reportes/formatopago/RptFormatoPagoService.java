/**
 * 
 */
package finanmadrid.dominio.reportes.formatopago;

import java.util.Date;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCierreOperaciones;
import finanmadrid.persistencia.pojo.reportes.SqlReporteRechazos;
import finanmadrid.persistencia.pojo.reportes.SqlReporteTiemposRevision;

/**
 * @author MCHAVEZ
 *
 */
public interface RptFormatoPagoService {

	/**
	 * 
	 * @return lista con bitacora de formato de pago
	 * @throws FinanMadridException
	 */
	public List<SqlReporteTiemposRevision> listaBitacora() throws FinanMadridException;
	
	/**
	 * 
	 * @return lista con bitacora de formato de pago por mes
	 * @throws FinanMadridException
	 */
	public List<SqlReporteTiemposRevision> listaBitacora(Date fechaInicio, Date fechaFin) throws FinanMadridException;	
	
	/**
	 * 
	 * @return lista con bitacora de rechazos de formato de pago
	 * @throws FinanMadridException
	 */
	public List<SqlReporteRechazos> listaBitacoraRechazos() throws FinanMadridException;
	
	/**
	 * 
	 * @return lista con bitacora de rechazos de formato de pago por mes
	 * @throws FinanMadridException
	 */
	public List<SqlReporteRechazos> listaBitacoraRechazos(Date fechaInicio, Date fechaFin) throws FinanMadridException;
	
	/**
	 * 
	 * @return lista con cierre de operaciones por día
	 * @throws FinanMadridException
	 */
	public List<SqlReporteCierreOperaciones> listaCierreOperaciones(String fechaInicio, String fechaFin) throws FinanMadridException;
	
	/**
	 * 
	 * @return lista con cierre de operaciones por día
	 * @throws FinanMadridException
	 */
	public List<SqlReporteCierreOperaciones> listaCierreOperaciones() throws FinanMadridException;
}
