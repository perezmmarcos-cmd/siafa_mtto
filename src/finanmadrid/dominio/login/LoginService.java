package finanmadrid.dominio.login;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;


/**
 * Definición de operaciones y validaciones que insiden en un usuario.
 * 
 * @author amarroqu
 */
public interface LoginService {

	/**
	 * 
	 * @param bitacoraLogeo
	 * @param usuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarBloqueoIntentosUsuario(FmatfTBitacoraLogeo bitacoraLogeo, CatUsuarios usuario)throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param usuario
	 * @param password
	 * @param ip
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public CatUsuarios validarCredenciales(final String usuario, final String password) throws ValidationException, FinanMadridException;

	/**
	 * 
	 * @param usuario
	 * @param password
	 * @param ip
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	public void validarSesion(final CatUsuarios usuario) throws ValidationException, FinanMadridException;
	
	
	/**
	 * 
	 * @param fmatfTBitacoraLogeo
	 * @param idAccesoLogeo
	 * @throws FinanMadridException
	 */
	public void ejecutarInactividad(FmatfTBitacoraLogeo fmatfTBitacoraLogeo, Long idAccesoLogeo, Long idUsuario)throws FinanMadridException, ValidationException;

	
}
