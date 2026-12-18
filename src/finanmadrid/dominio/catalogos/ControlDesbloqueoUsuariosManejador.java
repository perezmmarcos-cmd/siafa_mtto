package finanmadrid.dominio.catalogos;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.actions.catalogos.ControlDesbloqueoUsuariosAction;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.catalogos.ControlDesbloqueoSesionesSqlFilter;
import finanmadrid.persistencia.filters.catalogos.ControlDesbloqueoSesionesSqlFilter.OpcionesSesion;
import finanmadrid.persistencia.filters.catalogos.ControlDesbloqueoUsuariosSqlFilter;
import finanmadrid.persistencia.filters.catalogos.ControlDesbloqueoUsuariosSqlFilter.Opciones;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatAccesoLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatTipoSesion;
import finanmadrid.persistencia.pojo.SqlControlDesbloqueoSesiones;
import finanmadrid.persistencia.pojo.SqlControlDesbloqueoUsuarios;
import finanmadrid.persistencia.servicios.FilterService;

public class ControlDesbloqueoUsuariosManejador extends SiafaManejador implements ControlDesbloqueoUsuariosService{
	private static Log log = LogFactory.getLog(ControlDesbloqueoUsuariosAction.class);
		private FilterService filterService;

	/*
	 * 	(non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#consultarUsuariosBloqueados(java.lang.Long, java.lang.Long, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlControlDesbloqueoUsuarios> consultarUsuariosBloqueados(Long controlConteo, Long idUsuario, String usuario)throws FinanMadridException{
		log.debug("Consulta de bloqueo de usuarios...");
		try {
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "idParametro = ? ", SiafaConstantes.LIMITE_INTENTOS_BLOQUEO_USUARIO);
			
			ControlDesbloqueoUsuariosSqlFilter filter = new ControlDesbloqueoUsuariosSqlFilter(parametro.getValor(),controlConteo,idUsuario,usuario);
			filter.setProcesamiento(Opciones.CONSULTAR);
			List<SqlControlDesbloqueoUsuarios> bloqueosList = (List<SqlControlDesbloqueoUsuarios>) filterService.findBySqlFilter(filter);
			return bloqueosList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarUsuariosBloqueados.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#guardarDesbloqueoUsuariosIndi(java.lang.Long)
	 */
	@Override
	public void guardarDesbloqueoUsuariosIndi(Long idBitacoraLogeo)throws FinanMadridException{
		log.debug("Guardar desbloqueo de usuarios individuales...");
		try {
			FmatfTBitacoraLogeo fmatfTBitacoraLogeo =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "idBitacoraLogeo = ? ", idBitacoraLogeo);
			fmatfTBitacoraLogeo.setControlConteo(SiafaConstantes.CERO_LONG);
			fmatfTBitacoraLogeo.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(SiafaConstantes.UNO_LONG));
			fmatfTBitacoraLogeo.setFechaUltimoAcceso(new Date());
			guardar(fmatfTBitacoraLogeo);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDesbloqueoUsuariosIndi.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#guardarDesbloqueoUsuariosMasivo()
	 */
	@Override
	public void guardarDesbloqueoUsuariosMasivo()throws FinanMadridException{
		log.debug("Guardar desbloqueo de usuarios masivo...");
		try {
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "idParametro = ? ", SiafaConstantes.LIMITE_INTENTOS_BLOQUEO_USUARIO);
			ControlDesbloqueoUsuariosSqlFilter filter = new ControlDesbloqueoUsuariosSqlFilter(parametro.getValor(),null,null,null);
			filter.setProcesamiento(Opciones.UPDATE_USUARIOS);
			filterService.executeBySqlFilter(filter);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDesbloqueoUsuariosMasivo.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#guardarDesbloqueoSesionesMasivo()
	 */
	@Override
	public void guardarDesbloqueoSesionesMasivo() throws FinanMadridException {
		log.debug("Guardar desbloqueo de Sesiones masivo...");
		try {
			ControlDesbloqueoSesionesSqlFilter filter = new ControlDesbloqueoSesionesSqlFilter(null,null,null);
			filter.setProcesamientoSesiones(OpcionesSesion.UPDATE_SESIONES);
			filterService.executeBySqlFilter(filter);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDesbloqueoSesionesMasivo.");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#guardarMaximaCantidadBloqueos(java.lang.Long)
	 */
	@Override
	public void guardarMaximaCantidadBloqueos(Long IntentosBloqueo)throws FinanMadridException{
		log.debug("Guardar maxima cantidad de bloqueos...");
		try {
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "idParametro = ? ", SiafaConstantes.LIMITE_INTENTOS_BLOQUEO_USUARIO);
			parametro.setValor(IntentosBloqueo.toString());
			guardar(parametro);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarMaximaCantidadBloqueos.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#guardarMaximaCantidadBloqueos(java.lang.Long)
	 */
	@Override
	public void guardarMaximoDiasInactividad(Long diasMax)throws FinanMadridException{
		log.debug("Guardar maxima cantidad de dias de inactividad...");
		try {
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion= ? ", SiafaConstantes.DIAS_USO_SISTEMA);
			parametro.setValor(diasMax.toString());
			guardar(parametro);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarMaximaCantidadBloqueos.");
		}
	} 	
    
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#consultarConteoBloqueos()
	 */
	@Override
	public String consultarConteoBloqueos()throws FinanMadridException{
		log.debug("Consultar conteo de bloqueos para usuarios...");
		try {
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "idParametro = ? ", SiafaConstantes.LIMITE_INTENTOS_BLOQUEO_USUARIO);
			return parametro.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarMaximaCantidadBloqueos.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#consultarDiasInactividad()
	 */
	@Override
	public String consultarDiasInactividad()throws FinanMadridException{
		log.debug("Consultar parametro de dias de inactividad...");
		try {
			//Obtiene el parametro para el numero maximo de dias de inactividad
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion = ? ", SiafaConstantes.DIAS_USO_SISTEMA);
			return parametro.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarDiasInactividad.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#consultarDiasConteoPass()
	 */
	@Override
	public String consultarDiasConteoPass() throws FinanMadridException {
		log.debug("Consultar parametro de dias conteo password...");
		try {
			//Obtiene el parametro para el numero de días conteo password
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion = ? ", SiafaConstantes.DIAS_CONTEO_PASSWORD);
			return parametro.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarDiasConteoPass.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#guardarMaximoDiasConteoPass(java.lang.Long)
	 */
	@Override
	public void guardarMaximoDiasConteoPass(Long diasConteo) throws FinanMadridException {
		log.debug("Guardar maxima cantidad de dias cambio de password...");
		try {
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion= ? ", SiafaConstantes.DIAS_CONTEO_PASSWORD);
			parametro.setValor(diasConteo.toString());
			guardar(parametro);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarMaximoDiasConteoPass.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#consultarMaxHistPass()
	 */
	@Override
	public String consultarMaxHistPass() throws FinanMadridException {
		log.debug("Consultar parametro de numero de password historico...");
		try {
			//Obtiene el parametro para el numero de días conteo password
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion = ? ", SiafaConstantes.REGS_NO_PASSWORDS_VALIDAR);
			return parametro.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarDiasConteoPass.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#guardarHistoricoPass(java.lang.Long)
	 */
	@Override
	public void guardarHistoricoPass(Long historico) throws FinanMadridException {
		log.debug("Guardar maxima cantidad de dias cambio de password...");
		try {
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion= ? ", SiafaConstantes.REGS_NO_PASSWORDS_VALIDAR);
			parametro.setValor(historico.toString());
			guardar(parametro);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarMaximoDiasConteoPass.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#consultarSesionesBloqueados(java.lang.Long, java.lang.Long, java.lang.String)
	 */
	@SuppressWarnings("unchecked")
	@Override
	public List<SqlControlDesbloqueoSesiones> consultarSesionesBloqueados(Long controlConteo, Long idUsuario, String usuario)throws FinanMadridException{
		log.debug("Consulta de consultarSesionesBloqueados...");
		try {
			ControlDesbloqueoSesionesSqlFilter filter = new ControlDesbloqueoSesionesSqlFilter(controlConteo,idUsuario,usuario);
			filter.setProcesamientoSesiones(OpcionesSesion.CONSULTAR);
			List<SqlControlDesbloqueoSesiones> bloqueosList = (List<SqlControlDesbloqueoSesiones>) filterService.findBySqlFilter(filter);
			return bloqueosList;
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarSesionesBloqueados.");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#guardarDesbloqueoSesionesIndi(java.lang.Long)
	 */
	@Override
	public void guardarDesbloqueoSesionesIndi(Long idBitacoraLogeo)throws FinanMadridException{
		log.debug("Guardar desbloqueo de sesiones individuales...");
		try {
			FmatfTBitacoraLogeo fmatfTBitacoraLogeo =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "idBitacoraLogeo = ? ", idBitacoraLogeo);
			fmatfTBitacoraLogeo.setFmatfTCatTipoSesion(new FmatfTCatTipoSesion(SiafaConstantes.UNO_LONG));
			fmatfTBitacoraLogeo.setControlSesiones(SiafaConstantes.CERO_LONG);
			fmatfTBitacoraLogeo.setFechaUltimaSesion(new Date());
			guardar(fmatfTBitacoraLogeo);
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarDesbloqueoSesionesIndi.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#guardarMinutosSesiones(java.lang.Long)
	 */
	@Override
	public void guardarMinutosSesiones(Long minutosSesion) throws FinanMadridException {
		log.debug("Guardar maxima cantidad de minutos para una sesión en sistema...");
		try {
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion= ? ", SiafaConstantes.REGS_NO_MINUTOS_VALIDAR);
			parametro.setValor(minutosSesion.toString());
			guardar(parametro);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarMaximoDiasConteoPass.");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService#consultarMinutosSesiones()
	 */
	@Override
	public String consultarMinutosSesiones() throws FinanMadridException {
		log.debug("Consultar maxima cantidad de minutos para una sesión en sistema...");
		try {
			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion = ? ", SiafaConstantes.REGS_NO_MINUTOS_VALIDAR);
			return parametro.getValor();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarDiasConteoPass.");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}


		
	
}
