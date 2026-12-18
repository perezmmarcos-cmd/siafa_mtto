/**
 * 
 */
package finanmadrid.dominio.soporte;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.fmm.logger.impl.Log;
import org.fmm.logger.impl.LogFactory;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.HqlFilter;
import finanmadrid.persistencia.filters.soporte.ParametrosSistemaHqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 * 
 */
@SuppressWarnings("unchecked")
public class ParametrosSistemaManejador extends SiafaManejador implements ParametrosSistemaService {
	private static Log log = LogFactory.getInstance(ParametrosSistemaManejador.class);

	private FilterService filterService;
	
	
	public List<CatParametros> consultarParametros() throws FinanMadridException {
		log.debug("Consultando parametros de sistema ...");
		try {
			List<CatParametros> parametrosList = (List<CatParametros>) findAll(CatParametros.class);
			return parametrosList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar parametros");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.soporte.ParametrosSistemaService#consultarParametros(java.lang.Long, java.lang.String, java.lang.String)
	 */
	
	@Override
	public List<CatParametros> consultarParametros(Long idParametro, String valor, String descripcion) throws FinanMadridException {
		log.debug("Consultando parametros de sistema ...");
		try {
			HqlFilter hqlFilter = new ParametrosSistemaHqlFilter(idParametro, valor, descripcion);
			List<CatParametros> parametrosList = (List<CatParametros>) filterService.findByHqlFilter(hqlFilter);
			return parametrosList;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar parametros");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.soporte.ParametrosSistemaService#obtenerParametro(java.lang.String)
	 */
	@Override
	public String obtenerValorParametro(String descripcion) throws FinanMadridException {
		log.debug("Consultando parametro de sistema ...");
		try {
			CatParametros parametro = (CatParametros) findUniqueByProperty("descripcion", descripcion, CatParametros.class);
			return parametro.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar parametro");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.soporte.ParametrosSistemaService#guardarParametro(java.lang.Long, java.lang.String, java.lang.String)
	 */
	@Override
	public void guardarParametro(Long idParametro, String valor, String descripcion) throws FinanMadridException {
		log.debug("Guardando parametro de sistema "+descripcion+"...");
		try {
			
			CatParametros catParametros =  null;
			
			if (idParametro != null) {
				catParametros = (CatParametros) findById(idParametro, CatParametros.class);
			}
			
			if (catParametros == null && StringUtils.isNotBlank(descripcion)) {
				catParametros = (CatParametros) findUniqueByProperty("descripcion", descripcion, CatParametros.class);
			}
			
			if(catParametros == null ) {
				catParametros = new CatParametros(idParametro, valor, descripcion);
			}
	
			catParametros.setValor(valor);
			catParametros.setDescripcion(descripcion);
			
			guardar(catParametros);
			
			ParametrosSistema.actualizar(idParametro, valor, descripcion);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al guardar parametro");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.soporte.ParametrosSistemaService#eliminarParametro(java.lang.Long)
	 */
	@Override
	public void eliminarParametro(final Long idParametro) throws FinanMadridException, ValidationException {
		log.debug("Eliminando parametro de sistema "+idParametro+"...");
		try {
			CatParametros catParametros = (CatParametros) findById(idParametro, CatParametros.class);
			
			if(catParametros == null) {
				throw new ValidationException("", "");
			}
			
			eliminar(catParametros);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al eliminar parametro");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.soporte.ParametrosSistemaService#actualizarSingleton()
	 */
	@Override
	public void actualizarSingleton() throws FinanMadridException {
		try {
			ParametrosSistema.setCatParametrosList(consultarParametros());	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al actualizar singleton");
		}
		
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


	
}
