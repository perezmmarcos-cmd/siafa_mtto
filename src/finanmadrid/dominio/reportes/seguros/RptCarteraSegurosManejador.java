package finanmadrid.dominio.reportes.seguros;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.reportes.ReporteCarteraSegurosFisicasSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteCarteraSegurosMoralesSqlFilter;
import finanmadrid.persistencia.filters.reportes.ReporteCarteraSegurosNvoSqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlReporteCarteraSeguros;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * @version 1.0 
 * @author MCHAVEZ
 */
public class RptCarteraSegurosManejador extends SiafaManejador implements RptCarteraSegurosService {
	
	private FilterService filterService;
	
	


	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteCarteraSeguros> listaCarteraViva() throws FinanMadridException {
		
		List<SqlReporteCarteraSeguros> carteraSeguros = new ArrayList<SqlReporteCarteraSeguros>();
		
		List<SqlReporteCarteraSeguros> carteraSegurosFis = (List<SqlReporteCarteraSeguros>) filterService.findBySqlFilter(new ReporteCarteraSegurosFisicasSqlFilter());
		carteraSeguros.addAll(carteraSegurosFis);

		List<SqlReporteCarteraSeguros> carteraSegurosMor = (List<SqlReporteCarteraSeguros>) filterService.findBySqlFilter(new ReporteCarteraSegurosMoralesSqlFilter());
		carteraSeguros.addAll(carteraSegurosMor);
		
		return carteraSeguros;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteCarteraSeguros> listaCarteraVivaMes(String fechaInicio, String fechaFin) throws FinanMadridException {
		try {
			List<SqlReporteCarteraSeguros> carteraSeguros = new ArrayList<SqlReporteCarteraSeguros>();
			
			List<SqlReporteCarteraSeguros> carteraSegurosFis = (List<SqlReporteCarteraSeguros>) filterService.findBySqlFilter(new ReporteCarteraSegurosFisicasSqlFilter(fechaInicio,fechaFin));
			List<SqlReporteCarteraSeguros> carteraSegurosMor = (List<SqlReporteCarteraSeguros>) filterService.findBySqlFilter(new ReporteCarteraSegurosMoralesSqlFilter(fechaInicio,fechaFin));
			carteraSeguros.addAll(carteraSegurosFis);
			carteraSeguros.addAll(carteraSegurosMor);		
			
			return carteraSeguros;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consular cartera seguros entre "+fechaInicio + " y "+fechaFin);
		}
		
	}
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteCarteraSeguros> nvaListaCarteraViva() throws FinanMadridException {
		
		List<SqlReporteCarteraSeguros> carteraSeguros = new ArrayList<SqlReporteCarteraSeguros>();
		
		carteraSeguros = (List<SqlReporteCarteraSeguros>) filterService.findBySqlFilter(new ReporteCarteraSegurosNvoSqlFilter());
		
		return carteraSeguros;
	}

	@SuppressWarnings("unchecked")
	@Override
	public List<SqlReporteCarteraSeguros> nvaListaCarteraVivaMes(String fechaInicio, String fechaFin) throws FinanMadridException {
		try {
			List<SqlReporteCarteraSeguros> carteraSeguros = new ArrayList<SqlReporteCarteraSeguros>();
			
			carteraSeguros = (List<SqlReporteCarteraSeguros>) filterService.findBySqlFilter(new ReporteCarteraSegurosNvoSqlFilter(fechaInicio,fechaFin));
					
			
			return carteraSeguros;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consular cartera seguros entre "+fechaInicio + " y "+fechaFin);
		}
		
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}

