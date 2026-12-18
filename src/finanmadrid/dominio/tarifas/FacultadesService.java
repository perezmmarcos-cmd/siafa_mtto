package finanmadrid.dominio.tarifas;

import java.math.BigDecimal;
import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;


/**
 * 
 * @author mpm
 * @version 1.0.0, 13/03/2014
 */
public interface FacultadesService {
	
	public boolean validaFacultades (CatUsuarios Usuario, String Facultad) throws FinanMadridException;
	public boolean validaFacultades (Long  cvePerfil, String facultad) throws FinanMadridException ;
	public List<BigDecimal> devuelvePerfilesPorFacultad(CatUsuarios usuario, String facultad)
			throws FinanMadridException;
	public List<String>  devuelveUsuariosPorFacultad(String facultad) throws FinanMadridException ;
	
	/**
	 * Valida si el usuario tiene facultad de ejecutar la operacion
	 * 
	 * @param facultad - define el tipo de operacion a realizar
	 * @param idUsuario - id del usuario en CatUsuarios
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validaFacultades(Facultades facultad, Long idUsuario) throws FinanMadridException, ValidationException;
}
