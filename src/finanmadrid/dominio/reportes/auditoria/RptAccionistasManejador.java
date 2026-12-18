package finanmadrid.dominio.reportes.auditoria;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteAccionistasSqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteAccionistas;
import finanmadrid.persistencia.servicios.FilterService;

public class RptAccionistasManejador extends SiafaManejador implements RptAccionistasService {

	private FilterService filterService;
	
	@Override
	public List<SqlReporteAccionistas> listaAccionistas(String fechaInicio,	String fechaFin) throws FinanMadridException {
		List<SqlReporteAccionistas> reporteAccionistas = new ArrayList<SqlReporteAccionistas>();
		ReporteAccionistasSqlFilter sqlFilter = new ReporteAccionistasSqlFilter(fechaInicio, fechaFin);
		
		reporteAccionistas = (List<SqlReporteAccionistas>)filterService.findBySqlFilter(sqlFilter);
		
		return reporteAccionistas;
	}

	@Override
	public List<SqlReporteAccionistas> listaAccionistas() throws FinanMadridException {
		List<SqlReporteAccionistas> reporteAccionistas = new ArrayList<SqlReporteAccionistas>();
		ReporteAccionistasSqlFilter sqlFilter = new ReporteAccionistasSqlFilter();
		
		reporteAccionistas = (List<SqlReporteAccionistas>)filterService.findBySqlFilter(sqlFilter);
		
		return reporteAccionistas;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	
}
