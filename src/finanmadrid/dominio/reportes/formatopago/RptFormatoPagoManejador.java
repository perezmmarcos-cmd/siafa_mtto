package finanmadrid.dominio.reportes.formatopago;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.SiafaDAO;

import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteCierreOperacionesSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteRechazosSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteTiemposRevisionSqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCierreOperaciones;
import finanmadrid.persistencia.pojo.reportes.SqlReporteRechazos;
import finanmadrid.persistencia.pojo.reportes.SqlReporteTiemposRevision;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * @author MCHAVEZ
 *
 */
public class RptFormatoPagoManejador extends SiafaManejador implements RptFormatoPagoService {
	private static Log log = LogFactory.getLog(RptFormatoPagoManejador.class);
	
	private FilterService filterService;
	private SiafaDAO siafaDAO;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteTiemposRevision> listaBitacora() throws FinanMadridException {
		List<SqlReporteTiemposRevision> sqlReporteTiemposRevision = new ArrayList<SqlReporteTiemposRevision>();
		ReporteTiemposRevisionSqlFilter sqlfilter = new ReporteTiemposRevisionSqlFilter();
		
		//fmatfTBitacoraFormatopago = (List<SqlReporteTiemposRevision>)siafaDAO.findAll(SqlReporteTiemposRevision.class);
		sqlReporteTiemposRevision = (List<SqlReporteTiemposRevision>)filterService.findBySqlFilter(sqlfilter);
		
		return sqlReporteTiemposRevision;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteTiemposRevision> listaBitacora(Date fechaInicio, Date fechaFin) throws FinanMadridException {
		List<SqlReporteTiemposRevision> sqlReporteTiemposRevision = new ArrayList<SqlReporteTiemposRevision>();
		ReporteTiemposRevisionSqlFilter sqlfilter = new ReporteTiemposRevisionSqlFilter(fechaInicio, fechaFin);
		
		sqlReporteTiemposRevision = (List<SqlReporteTiemposRevision>)filterService.findBySqlFilter(sqlfilter);
		
		return sqlReporteTiemposRevision;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteRechazos> listaBitacoraRechazos() throws FinanMadridException {
		List<SqlReporteRechazos> sqlReporteRechazos = new ArrayList<SqlReporteRechazos>();
		ReporteRechazosSqlFilter sqlfilter = new ReporteRechazosSqlFilter();
		
		sqlReporteRechazos = (List<SqlReporteRechazos>)filterService.findBySqlFilter(sqlfilter);;
		
		return sqlReporteRechazos;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteRechazos> listaBitacoraRechazos(Date fechaInicio, Date fechaFin) throws FinanMadridException {
		CatParametros catParametros = (CatParametros) siafaDAO.findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.CONSULTA_REPORTE_RECHAZADOS);

		List<SqlReporteRechazos> sqlReporteRechazos = new ArrayList<SqlReporteRechazos>();
		ReporteRechazosSqlFilter sqlfilter = new ReporteRechazosSqlFilter(fechaInicio, fechaFin,catParametros.getValor());
		
		sqlReporteRechazos = (List<SqlReporteRechazos>)filterService.findBySqlFilter(sqlfilter);;
		
		return sqlReporteRechazos;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteCierreOperaciones> listaCierreOperaciones() throws FinanMadridException {
		List<SqlReporteCierreOperaciones> sqlReporteCierreOperaciones = new ArrayList<SqlReporteCierreOperaciones>();
		ReporteCierreOperacionesSqlFilter sqlFilter = new ReporteCierreOperacionesSqlFilter();
		
		sqlReporteCierreOperaciones = (List<SqlReporteCierreOperaciones>)filterService.findBySqlFilter(sqlFilter);
		
		return sqlReporteCierreOperaciones;
	}
	
	@Override
	public List<SqlReporteCierreOperaciones> listaCierreOperaciones(String fechaInicio, String fechaFin) throws FinanMadridException {
		List<SqlReporteCierreOperaciones> sqlReporteCierreOperaciones = new ArrayList<SqlReporteCierreOperaciones>();
		ReporteCierreOperacionesSqlFilter sqlFilter = new ReporteCierreOperacionesSqlFilter(fechaInicio, fechaFin);
		
		sqlReporteCierreOperaciones = (List<SqlReporteCierreOperaciones>)filterService.findBySqlFilter(sqlFilter);
		
		return sqlReporteCierreOperaciones;
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public SiafaDAO getSiafaDAO() {
		return siafaDAO;
	}

	public void setSiafaDAO(SiafaDAO siafaDAO) {
		this.siafaDAO = siafaDAO;
	}
	
}
