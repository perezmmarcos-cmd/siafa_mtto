package finanmadrid.dominio.consultas;

import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.consultas.ConsultaRenovacionesSegurosSqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaRenovaciones;
import finanmadrid.persistencia.servicios.FilterService;

public class ConsultaRenovacionesSegurosManejador extends SiafaManejador implements ConsultaRenovacionesSegurosService{
	private FilterService filterService;

	@SuppressWarnings("unchecked")
	public List<SqlConsultaRenovaciones> consultarRenovacionesSeguros()throws FinanMadridException{
		try {
			ConsultaRenovacionesSegurosSqlFilter filter = new ConsultaRenovacionesSegurosSqlFilter();
			List <SqlConsultaRenovaciones> listaConsulta= (List <SqlConsultaRenovaciones>) filterService.findBySqlFilter(filter);
			return listaConsulta;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRenovacionesSeguros.");

		}
	}
	
	@SuppressWarnings("unchecked")
	public List<SqlConsultaRenovaciones> consultarRenovacionesSeguros(String archivo)throws FinanMadridException{
		try {
			ConsultaRenovacionesSegurosSqlFilter filter = new ConsultaRenovacionesSegurosSqlFilter(archivo);
			List <SqlConsultaRenovaciones> listaConsulta= (List <SqlConsultaRenovaciones>) filterService.findBySqlFilter(filter);
			return listaConsulta;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarRenovacionesSeguros.");

		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
