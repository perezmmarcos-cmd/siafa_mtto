package finanmadrid.dominio.login;

import java.util.List;
import java.util.Set;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.SqlDatosUsuarios;

/**
 * Definición de operaciones y validaciones que insiden en un usuario.
 * 
 * @author amarroqu
 */
public interface UsuarioService {

	/**
	 * Regresa nombre de persona de usuario
	 * 
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public String obtenerNombrePersonal(final Long idUsuario)  throws FinanMadridException;
	
	
	/**
	 * 
	 * @param nombreUsuario
	 * @param password
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public CatUsuarios  validarCredencialesUsuario(final String nombreUsuario, final String password) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param usuario
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void validarEstatusUsuario(final CatUsuarios usuario) throws FinanMadridException, ValidationException;
	
	/**
	 * Verifica que el nombre de usuario y el password sean los correctos, asi como que el usuario este activo en el sistema.
	 * 
	 * @param nombreUsuario
	 * @param password
	 * @return
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public CatUsuarios autenticarUsuario(final String nombreUsuario, final String password) throws FinanMadridException, ValidationException;
	
	/**
	 * Regresa un usuario (CatUsuarios) relacionado con la persona (idDatosPerNivel)
	 * 
	 * @param idDatosPerNivel - id del objecto DatosPerNivel
	 * @return
	 * @throws FinanMadridException
	 */
	public CatUsuarios getUsuario(final Long idDatosPerNivel) throws FinanMadridException;
	
	/**
	 * Elimina un peril del un usuario
	 *  
	 * @param usuario
	 * @param perfil
	 */
	public void eliminarPerfilUsuario(final CatUsuarios usuario,final CatPerfiles perfil) throws FinanMadridException;
	
	/**
	 * Agrega un perfil nuevo al usuario
	 * 
	 * @param usuario
	 * @param perfil
	 * @throws FinanMadridException
	 */
	public void guardarPerfilUsuario(final CatUsuarios usuario, final CatPerfiles perfil) throws FinanMadridException;
	
	/**
	 * Elimina un perfil asociado a un usuario y agrega uno nuevo
	 * 
	 * @param usuario - Usuario a modificar
	 * @param cvePerfilActual - Perfil a eliminar
	 * @param cvePerfilSustituto - Nuevo perfil
	 * @throws FinanMadridException
	 */
	public void guardarSustitucionDePerfilUsuario(final CatUsuarios usuario, final Long cvePerfilActual, final Long cvePerfilSustituto) throws FinanMadridException;
	
	/**
	 * Regresa los datos por nivel del usuario
	 * 
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public DatosPerNiveles getDatosPerNivelByUsuario(CatUsuarios usuario) throws FinanMadridException, ValidationException;
	

	/**
	 * Regresa conjunto de perfiles de usuario 
	 * 
	 * @param idUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public Set<CatPerfiles> consultarPerfiles(final Long idUsuario) throws FinanMadridException;
	
	/**
	 * 
	 * @param nombreUsuario
	 * @param passwordActual
	 * @param passwordNuevo
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void guardarModificacionPassword(String nombreUsuario, String passwordActual, String passwordNuevo, String passwordConfirm) throws FinanMadridException, ValidationException;

	/**
	 * @author MCHAVEZ
	 * Verifica si es la primera vez que el usuario entra al sistema SIAFA
	 * 
	 * @param idUsuario
	 * @return
	 */
	public FmatfTBitacoraLogeo primeraVezLogeo(Long idUsuario) throws FinanMadridException;
	
	/**
	 * @author MCHAVEZ
	 * 
	 * @param idUsuario
	 * @return
	 */
	public void actualizaPrimeraVezLogeo(String idUsuario) throws FinanMadridException;
	
	/**
	 * @author MCHAVEZ
	 * 
	 * @return valorDiasConteo
	 */
//	public String consultarDiasConteoPass() throws FinanMadridException; 
	
	/**
	 * @author mpm
	 * 
	 * 
	 * @param 
	 * @return
	 */
	public List<NombreValor> obtieneLstStatus();
	/**
	 * 
	 * @param clase
	 * @return
	 */
	public List<?> findAll(Class<?> clase) ;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<NombreValor> consultarPerfiles() throws FinanMadridException ;
	/**
	 * 
	 * @param persona
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlDatosUsuarios> consultar (SqlDatosUsuarios persona) throws FinanMadridException;
	
	/**
	 * 
	 * @param usuario
	 * @param nombre
	 * @param paterno
	 * @param materno
	 * @param cvePerfil
	 * @param cveStatusUsuario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlDatosUsuarios> consultar(final String usuario, final String nombre, final String paterno, final String materno, final Long cvePerfil, final Long cveStatusUsuario) throws FinanMadridException;

	
	public CatUsuarios autenticarUsuarioPre(final String nombreUsuario, final String password) throws FinanMadridException, ValidationException;
}
