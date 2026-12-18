/**
 * 
 */
package finanmadrid.comun.seguridad;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.seguridad.BotonSqlFilter;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author amarroqu
 *
 */
@SuppressWarnings("unchecked")
public class BotonManejador extends SiafaManejador implements BotonService {
	private final Log log = LogFactory.getLog(BotonManejador.class);
	
	private FilterService filterService; 
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.comun.seguridad.BotonService#usuarioTienePermiso(java.lang.Long, java.lang.Long)
	 */
	@Override
	public boolean usuarioTienePermiso(Long idUsuario, Long cveObjeto) throws FinanMadridException {
		log.debug("Validando si usuario "+idUsuario+" tiene permiso para objeto "+ cveObjeto + "...");
		try {
			BotonSqlFilter sqlFilter = new BotonSqlFilter(idUsuario, cveObjeto);	
			List<Long> objetosList = (List<Long>) filterService.findBySqlFilter(sqlFilter);
			return !objetosList.isEmpty();			
		} catch (Exception e) {
			throw new FinanMadridException("Error al obtener elementos de menu");
		}
	}
	
	
	
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}
