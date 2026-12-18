package finanmadrid.dominio.reportes.riesgos;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.SiafaDAO;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteDiasDeAtrasoSqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteDiasDeAtraso;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * @author MCHAVEZ
 *
 */
public class RptDiasDeAtrasoManejador extends SiafaManejador implements RptDiasDeAtrasoService {
	private static Log log = LogFactory.getLog(RptDiasDeAtrasoManejador.class);
	
	private FilterService filterService;
	private SiafaDAO siafaDAO;
	
	@Override
	public List<SqlReporteDiasDeAtraso> listaDiasDeAtraso(String fechaFin, Long tipoCartera) throws FinanMadridException {
		List<SqlReporteDiasDeAtraso> lstDiasDeAtraso = new ArrayList<SqlReporteDiasDeAtraso>();
		ReporteDiasDeAtrasoSqlFilter sqlFilter = new ReporteDiasDeAtrasoSqlFilter(fechaFin, tipoCartera);
		
		lstDiasDeAtraso = (List<SqlReporteDiasDeAtraso>) filterService.findBySqlFilter(sqlFilter);
		return lstDiasDeAtraso;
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
