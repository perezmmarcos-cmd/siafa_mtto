
package finanmadrid.dominio.tarifas;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.seguridad.FacultadUsuarioSqlFilter;
import finanmadrid.persistencia.filters.seguridad.FacultadesSqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.servicios.FilterService;
/**
 * @author mpm
 *
 */
@SuppressWarnings("unchecked")
public class FacultadesManejador extends SiafaManejador implements FacultadesService {
	
	private FilterService filterService; 
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.tarifas.FacultadesService#validaFacultades(finanmadrid.persistencia.pojo.CatUsuarios, java.lang.String)
	 */
	@Override
	public boolean validaFacultades (CatUsuarios usuario, String facultad) throws FinanMadridException {
		try {	
			SqlFilter sqlFilter = new FacultadesSqlFilter(usuario.getUsuario(),facultad,null);	
			List<Long> objetosList = (List<Long>) filterService.findBySqlFilter(sqlFilter);
			return !objetosList.isEmpty();
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al validar facultades");
		}
	}	
	
	public void validaFacultades(Facultades facultad, Long idUsuario) throws FinanMadridException, ValidationException {
		try {	
			SqlFilter sqlFilter = new FacultadUsuarioSqlFilter(idUsuario, facultad.getId());	
			List<Long> objetosList = (List<Long>) filterService.findBySqlFilter(sqlFilter);
			if (objetosList.isEmpty()) {
				throw new ValidationException("error.validacion", "El usuario no tiene facultades para ejecutar la operación.");
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al validar facultades");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.tarifas.FacultadesService#validaFacultades(java.lang.Long, java.lang.String)
	 */
	@Override
	public boolean validaFacultades (Long  cvePerfil, String facultad) throws FinanMadridException {
		try {
			
			SqlFilter sqlFilter = new FacultadesSqlFilter(null,facultad,cvePerfil );	
			List<Long> objetosList = (List<Long>) filterService.findBySqlFilter(sqlFilter);
			return !objetosList.isEmpty();		

		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al validar facultades");
		}
	}		
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.tarifas.FacultadesService#devuelvePerfilesPorFacultad(finanmadrid.persistencia.pojo.CatUsuarios, java.lang.String)
	 */
	@Override
	public List<BigDecimal>  devuelvePerfilesPorFacultad(CatUsuarios usuario, String facultad) throws FinanMadridException {
		try {
			SqlFilter sqlFilter = new FacultadesSqlFilter(usuario.getUsuario(),facultad,null);	
			List<BigDecimal> objetosList = (List<BigDecimal>) filterService.findBySqlFilter(sqlFilter);
			if (objetosList.isEmpty())
				return (List<BigDecimal>)new ArrayList<BigDecimal>(); 
			else 
				return objetosList;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al devolver perfiles por facultad");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.tarifas.FacultadesService#devuelveUsuariosPorFacultad(java.lang.String)
	 */
	@Override
	public List<String>  devuelveUsuariosPorFacultad(String facultad) throws FinanMadridException {
		try {
			SqlFilter sqlFilter = new FacultadesSqlFilter(null,facultad,null);	
			List<String> objetosList = (List<String>) filterService.findBySqlFilter(sqlFilter);
			if (objetosList.isEmpty())
				return (List<String>)new ArrayList<String>(); 
			else 
				return objetosList;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al devolver usuarios por facultad");
		}
		
	}
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
}