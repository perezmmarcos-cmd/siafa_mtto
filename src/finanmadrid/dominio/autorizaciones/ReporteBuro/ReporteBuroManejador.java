package finanmadrid.dominio.autorizaciones.ReporteBuro;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.solicitud.buroDeCredito.ConsultaReporteBuroSqlFilter;
import finanmadrid.persistencia.pojo.VwBuroCliente;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * 
 * @author flagunas
 *
 */
@SuppressWarnings("unchecked")
public class ReporteBuroManejador extends SiafaManejador implements ReporteBuroService  {
	private static final Log log = LogFactory.getLog(ReporteBuroManejador.class);	
	
	private FilterService filterService;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.ReporteBuro.ReporteBuroService#consultaHistorico(java.util.Date, java.util.Date)
	 */
	@Override
	public List<VwBuroCliente> consultaHistorico(Date fechaInicial, Date fechaFinal) throws FinanMadridException {
		log.debug("Consultando historiales de buro de credito");
		try {
			List<VwBuroCliente> resultados = new ArrayList<VwBuroCliente>();
			ConsultaReporteBuroSqlFilter hqlFilter = new ConsultaReporteBuroSqlFilter(fechaInicial, fechaFinal);
			hqlFilter.setSort("h.burosAutenticados.fechaAutenticacion", SortDirection.ASCENDENTE);
			resultados = (List<VwBuroCliente>) filterService.findBySqlFilter(hqlFilter);
			return resultados;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar historiales de BC");
		}		
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.ReporteBuro.ReporteBuroService#consultaTotal(java.util.Date, java.util.Date)
	 */
	@Override
	public int consultaTotal(Date fechaInicial, Date fechaFinal) throws FinanMadridException {
		log.debug("Consultando el total de historiales de Buro de Credito");
		try {
			Long total = 0l;
			ConsultaReporteBuroSqlFilter hqlFilter = new ConsultaReporteBuroSqlFilter(fechaInicial, fechaFinal);
			hqlFilter.setUniqueOperation(UniqueOperation.count("h.idAutenticacion"));
			total = (Long) filterService.getUniqueResultBySqlFilter(hqlFilter);
			return total.intValue();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar el total de historiales BC");
		}
		
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}