package finanmadrid.dominio.consultas;

/**
 * Clase encargada de proporcionar una base para las clases manejadoras
 *
 * @author Ruben Gutierrez Hernandez
 * @version 1.0.0, 30/08/2007
 */

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.reportes.AutenticacionesHqlFilter;
import finanmadrid.persistencia.pojo.VwAutenticaciones;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class AutenticacionesManejador extends SiafaManejador implements AutenticacionesService {
	private static final Log log = LogFactory.getLog(AutenticacionesManejador.class);
	
	private FilterService filterService;
	
	@Override
	public List<VwAutenticaciones> consultaAutenticaciones(String nombre,String paterno, String materno, String nombrePres, String paternoPres, String maternoPres, Date fechaIni, Date fechaFin) throws FinanMadridException {
		log.debug("Consultando autenticaicones...");
		try {
			AutenticacionesHqlFilter filter = new AutenticacionesHqlFilter(nombre, paterno, materno, nombrePres, paternoPres, maternoPres, fechaIni, fechaFin);
			filter.setSort("model.fechaAutentica", SortDirection.ASCENDENTE);
			List<VwAutenticaciones> autentiacionesList = (List<VwAutenticaciones>)filterService.findByHqlFilter(filter); 
			return autentiacionesList;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("Error al consultar autenticaciones");
		}
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

}
