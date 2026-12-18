package finanmadrid.dominio.reportes.pld;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.SiafaDAO;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteScreening1SqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteScreening2SqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteScreening3SqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteScreening4SqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteScreening5SqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteScreening6SqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteScreening7SqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteScreeningSqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteScreening;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * @author MCHAVEZ
 *
 */
public class RptScreeningManejador extends SiafaManejador implements RptScreeningService {
	private static Log log = LogFactory.getLog(RptScreeningManejador.class);
	
	private FilterService filterService;
	private SiafaDAO siafaDAO;
	
	@Override
	public List<SqlReporteScreening> listaScreening(String fechaInicio, String fechaFin, Long idEstatus, Long tipoRelacion) throws FinanMadridException {
		List<SqlReporteScreening> lstScreening = new ArrayList<SqlReporteScreening>();
		List<SqlReporteScreening> lstScreeningFinal = new ArrayList<SqlReporteScreening>();
		
		if(fechaInicio != null && fechaFin != null && idEstatus.equals(0L) && tipoRelacion.equals(0L)){
			ReporteScreeningSqlFilter sqlFilter = new ReporteScreeningSqlFilter(fechaInicio, fechaFin, idEstatus, tipoRelacion);
			lstScreening = (List<SqlReporteScreening>) filterService.findBySqlFilter(sqlFilter);			
		}else if(fechaInicio != null && fechaFin != null && !idEstatus.equals(0L) && tipoRelacion.equals(0L)){
			ReporteScreening1SqlFilter sqlFilter = new ReporteScreening1SqlFilter(fechaInicio, fechaFin, idEstatus, tipoRelacion);
			lstScreening = (List<SqlReporteScreening>) filterService.findBySqlFilter(sqlFilter);		
		}else if(fechaInicio != null && fechaFin != null && idEstatus.equals(0L) && !tipoRelacion.equals(0L)){
			
			if(tipoRelacion.equals(1L)){
				ReporteScreening2SqlFilter sqlFilter = new ReporteScreening2SqlFilter(fechaInicio, fechaFin, idEstatus, tipoRelacion);
				lstScreening = (List<SqlReporteScreening>) filterService.findBySqlFilter(sqlFilter);
			}else if(tipoRelacion.equals(2L)){
				ReporteScreening3SqlFilter sqlFilter = new ReporteScreening3SqlFilter(fechaInicio, fechaFin, idEstatus, tipoRelacion);
				lstScreening = (List<SqlReporteScreening>) filterService.findBySqlFilter(sqlFilter);
			}else if(tipoRelacion.equals(3L)){
				ReporteScreening4SqlFilter sqlFilter = new ReporteScreening4SqlFilter(fechaInicio, fechaFin, idEstatus, tipoRelacion);
				lstScreening = (List<SqlReporteScreening>) filterService.findBySqlFilter(sqlFilter);
			}
						
		}else if(fechaInicio != null && fechaFin != null && !idEstatus.equals(0L) && !tipoRelacion.equals(0L)){
			if(tipoRelacion.equals(1L)){
				ReporteScreening5SqlFilter sqlFilter = new ReporteScreening5SqlFilter(fechaInicio, fechaFin, idEstatus, tipoRelacion);
				lstScreening = (List<SqlReporteScreening>) filterService.findBySqlFilter(sqlFilter);
			}else if(tipoRelacion.equals(2L)){
				ReporteScreening6SqlFilter sqlFilter = new ReporteScreening6SqlFilter(fechaInicio, fechaFin, idEstatus, tipoRelacion);
				lstScreening = (List<SqlReporteScreening>) filterService.findBySqlFilter(sqlFilter);
			}else if(tipoRelacion.equals(3L)){
				ReporteScreening7SqlFilter sqlFilter = new ReporteScreening7SqlFilter(fechaInicio, fechaFin, idEstatus, tipoRelacion);
				lstScreening = (List<SqlReporteScreening>) filterService.findBySqlFilter(sqlFilter);
			}
		}
		
		for (SqlReporteScreening sqlReporteScreening : lstScreening) {
			sqlReporteScreening.setSolicitud(sqlReporteScreening.getScreeningId().getSolicitud());
			sqlReporteScreening.setTipoRelacion(sqlReporteScreening.getScreeningId().getTipoRelacion());
			lstScreeningFinal.add(sqlReporteScreening);
		}
		
		return lstScreeningFinal;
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
