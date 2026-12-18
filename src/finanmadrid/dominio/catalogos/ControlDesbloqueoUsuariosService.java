package finanmadrid.dominio.catalogos;

import java.util.List;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.pojo.SqlControlDesbloqueoSesiones;
import finanmadrid.persistencia.pojo.SqlControlDesbloqueoUsuarios;

public interface ControlDesbloqueoUsuariosService {
	
	/**
	 * 
	 * @param controlConteo
	 * @param idUsuario
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlControlDesbloqueoUsuarios> consultarUsuariosBloqueados(Long controlConteo, Long idUsuario, String usuario)throws FinanMadridException;
	/**
	 * 
	 * @param idBitacoraLogeo
	 * @throws FinanMadridException
	 */
	public void guardarDesbloqueoUsuariosIndi(Long idBitacoraLogeo)throws FinanMadridException;
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void guardarDesbloqueoUsuariosMasivo()throws FinanMadridException;
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void guardarDesbloqueoSesionesMasivo()throws FinanMadridException;
	/**
	 * 
	 * @param IntentosBloqueo
	 * @throws FinanMadridException
	 */
	public void guardarMaximaCantidadBloqueos(Long IntentosBloqueo)throws FinanMadridException;
	
	/**
	 * 
	 * @param intentos
	 * @throws FinanMadridException
	 */
	public void guardarMaximoDiasInactividad(Long intentos)throws FinanMadridException;
		
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarConteoBloqueos()throws FinanMadridException;
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarDiasInactividad()throws FinanMadridException;
	
	/**
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarDiasConteoPass() throws FinanMadridException;
	
	/**
	 * 
	 * @param DiasConteo
	 * @throws FinanMadridException
	 */
	public void guardarMaximoDiasConteoPass(Long diasConteo)throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarMaxHistPass() throws FinanMadridException;
	
	/**
	 * 
	 * @param historico
	 * @throws FinanMadridException
	 */
	public void guardarHistoricoPass(Long historico) throws FinanMadridException;
	
	/**
	 * 
	 * @param controlConteo
	 * @param idUsuario
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public List<SqlControlDesbloqueoSesiones> consultarSesionesBloqueados(Long controlConteo, Long idUsuario, String usuario)throws FinanMadridException;
	
	/**
	 * 
	 * @param idBitacoraLogeo
	 * @throws FinanMadridException
	 */
	public void guardarDesbloqueoSesionesIndi(Long idBitacoraLogeo)throws FinanMadridException;
	
	/**
	 * 
	 * @param minutosSesion
	 * @throws FinanMadridException
	 */
	public void guardarMinutosSesiones(Long minutosSesion) throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public String consultarMinutosSesiones() throws FinanMadridException;
}
