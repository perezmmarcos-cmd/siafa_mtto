package finanmadrid.dominio.solicitud.solicitante.moral;

import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.solicitante.pm.ReferenciasComercialesPMSqlFilter;
import finanmadrid.persistencia.pojo.SqlRefComerciales;
import finanmadrid.persistencia.servicios.FilterService;

public class RefComercialesManejador extends SiafaManejador implements RefComercialesService{

	private FilterService filterService;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlRefComerciales> consultaRefComerciales(final Long idProsOper) throws FinanMadridException {
		ReferenciasComercialesPMSqlFilter sqlFilter = new ReferenciasComercialesPMSqlFilter(idProsOper);
		return (List<SqlRefComerciales>) filterService.findBySqlFilter(sqlFilter);
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
