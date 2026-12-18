package finanmadrid.dominio.login;

import hildebrando.framework.security.CadenaB64;
import hildebrando.framework.util.FechaUtil;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.comun.dominio.recursos.AccesoRecurso;
import finanmadrid.constantes.LoginConstantes.TipoSesionesAbiertas;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusUsuario;
import finanmadrid.constantes.SiafaConstantes.NumeracionTipoPantalla;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.catalogos.ControlDesbloqueoUsuariosService;
import finanmadrid.dominio.catalogos.ControlSesionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.seguridad.HistoricoPasswordNQFilter;
import finanmadrid.persistencia.filters.usuarios.DatosUsuarioComercialSqlFilter;
import finanmadrid.persistencia.filters.usuarios.UsuarioSqlFilter;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatStatusUsuario;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatAccesoLogeo;
import finanmadrid.persistencia.pojo.FmatfTHistoricoPassword;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.RelUsuarioPerfilesId;
import finanmadrid.persistencia.pojo.SqlDatosUsuarios;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * Implementacion de operaciones y validaciones que insiden en un usuario.
 * 
 * @author amarroqu
 */
@SuppressWarnings("unchecked")
public class UsuarioManejador extends SiafaManejador implements UsuarioService {
	private final Log log = LogFactory.getLog(UsuarioManejador.class);
	
	private FilterService filterService;
	private ControlDesbloqueoUsuariosService controlDesbloqueoUsuariosManejador;
	private ControlSesionesService controlSesionesManejador;
	private LoginService loginManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#validarCredencialesUsuario(java.lang.String, java.lang.String)
	 */
	@Override
	public CatUsuarios validarCredencialesUsuario(final String nombreUsuario, final String password) throws FinanMadridException, ValidationException {
		log.debug("Validando usuario" + nombreUsuario + "..");
		try {
			
			if (!Str.tieneValor(nombreUsuario) || !Str.Valida_Alfanumerico(nombreUsuario)){
				throw new ValidationException("msg.noUser");
			}
			
			 CatUsuarios usuario = (CatUsuarios) findUniqueByProperty("usuario", nombreUsuario,CatUsuarios.class);
						
			if (usuario == null) {
				throw new ValidationException("msg.noUser");
			}
			
			validarEstatusUsuario(usuario);
			
			CadenaB64 cadena = new CadenaB64();			
			if (!cadena.cifra(password).equals(usuario.getPassword())) {
				throw new ValidationException("msg.noPasss",nombreUsuario);
			} 
			
			return usuario;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al autenticar usuario");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#validarEstatusUsuario(finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	@Override
	public void validarEstatusUsuario(final CatUsuarios usuario) throws FinanMadridException, ValidationException {
		log.debug("Validando bloqueo usuario" + usuario.getUsuario() + "...");
		try {
			
			
			if (EstatusUsuario.INACTIVO.getClave().equals(usuario.getCatStatusUsuario().getCveStatusUsuario()) || EstatusUsuario.BAJA.getClave().equals(usuario.getCatStatusUsuario().getCveStatusUsuario()) ) {
				throw new ValidationException("loggin.autenticaion.estatus");
			}
			
			//Obtiene el estatus del usuario en la bitacora de logeo
			FmatfTBitacoraLogeo bloqueoLogeo = (FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());
			
			if (Long.valueOf(2l).equals(bloqueoLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo())) {
				throw new ValidationException("loggin.autenticaion.bloqueo.intentos", usuario.getUsuario());
			}
			
			if (Long.valueOf(3l).equals(bloqueoLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo())) {
				throw new ValidationException("loggin.autenticaion.bloqueo.dias", usuario.getUsuario());
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al autenticar usuario");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#autenticarUsuario(java.lang.String, java.lang.String)
	 */
	@Override
	public CatUsuarios autenticarUsuario(final String nombreUsuario, final String password) throws FinanMadridException, ValidationException {
		log.debug("Autenticando usuario" + nombreUsuario + "..");
		try {
			CatUsuarios usuario = (CatUsuarios) findUniqueByProperty("usuario", nombreUsuario,CatUsuarios.class);
			if (!Str.tieneValor(nombreUsuario) || !Str.Valida_Alfanumerico(nombreUsuario)){
				throw new ValidationException("msg.noUser");
			}
						
			if (usuario == null) {
				throw new ValidationException("msg.noUser");
			}
			
			if (SiafaConstantes.ACTIVO.equals(AccesoRecurso.sistemaConf.getMessage("COTIZADOR_ACTIVO")) && !AccesoRecurso.sistemaConf.getMessage("COTIZADOR_USUARIOS").contains(nombreUsuario)) {
				throw new ValidationException("loggin.autenticaion.sisConf", nombreUsuario);
			}
			
			
//			int totalPreguntas = controlSesionesManejador.obtenerTotalPreguntas(usuario.getIdUsuario());
//			if(totalPreguntas < 2){
//				throw new ValidationException("loggin.autenticaion.bloqueo.preguntas", nombreUsuario);
//			}
			
			//Obtiene el estatus del usuario en la bitacora de logeo
			FmatfTBitacoraLogeo bitacoraLogeo =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());
//			CatParametros parametro =(CatParametros)findUniqueByProperties(CatParametros.class , "idParametro = ? ", SiafaConstantes.LIMITE_INTENTOS_BLOQUEO_USUARIO);

			//Valida si el id_acceso_logeo esta en bloqueado por intentos
			if ( bitacoraLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo().equals(2L)){
				throw new ValidationException("loggin.autenticaion.bloqueo.intentos");
			}
			
			//Obtiene la clave de  bloqueo por dias para validar
//			FmatfTCatAccesoLogeo bloqueoPorDias = (FmatfTCatAccesoLogeo) findUniqueByProperties(FmatfTCatAccesoLogeo.class , "descripcion = ? ", SiafaConstantes.DESC_BLOQUEO_DIAS);

			//Obtiene el numero de dias de inactividad
			Long diasInactividad = new  FechaUtil().getNumDays(bitacoraLogeo.getFechaUltimoAcceso(), new Date());

			//Nnumero maximo de dias de inactividad
			Long diasUsoSistema = ParametrosSistema.obtenerValorLong(IndiceParametros.DIAS_USO_SISTEMA);
			
			//Valida si ya esta bloqueado por dias de inactividad o si ya llego al maximo numero de dias 
			if(bitacoraLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo().equals(3L) || diasInactividad > diasUsoSistema){
				//Registra en la bitacora la causa del bloqueo y la fecha
//				bitacoraLogeo.setFecha(new Date());
//				bitacoraLogeo =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());
//				loginManejador.ejecutarInactividad(bitacoraLogeo, 3L,usuario.getIdUsuario());
				
//				FmatfTBitacoraLogeo bitacoraLogeoDIAS =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());
//				bitacoraLogeoDIAS.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(SiafaConstantes.TRES_LONG));
				
				throw new ValidationException("loggin.autenticaion.bloqueo.dias");
			}
			
			CadenaB64 cadena = new CadenaB64();					
			if (!cadena.cifra(password).equals(usuario.getPassword())) {
				if(guardarBloqueoIntentosUsuario(bitacoraLogeo, usuario)) { 
					//si no ha llegado al maximo numero de intentos manda mensaje de pass erroneo
					throw new ValidationException("msg.noPasss",nombreUsuario);
				} else {
					//si ya se bloqueo se manda mensaje de bloqueado por intentos
					throw new ValidationException("loggin.autenticaion.bloqueo.intentos");
				}
			}		
			
			if (EstatusUsuario.INACTIVO.getClave().equals(usuario.getCatStatusUsuario().getCveStatusUsuario()) ||
					EstatusUsuario.BAJA.getClave().equals(usuario.getCatStatusUsuario().getCveStatusUsuario()) ) {
				throw new ValidationException("loggin.autenticaion.estatus");
			}
			

			guardarReinicioBitacoraBloqueos(bitacoraLogeo, usuario);
			
			
//			if(!NumeracionTipoPantalla.PANTALLA_CALIFICACION.getId().equals(controlSesionesManejador.consultarPantallaPassword(usuario.getIdUsuario()))){
//				if(controlSesionesManejador.controladorSesiones(usuario.getIdUsuario()) == false ){
//					CatParametros valida =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion = ? ", SiafaConstantes.REGS_NO_MINUTOS_VALIDAR);
//					throw new ValidationException("loggin.autenticaion.sesion.ocupada", valida.getValor(), "");
//				}
//			}
			
			String regs = ParametrosSistema.obtenerValor(IndiceParametros.REGS_NO_MINUTOS_VALIDAR);
			if(TipoSesionesAbiertas.DOS_SESION.getId().equals(usuario.getFmatfTCatSesionAbierta().getIdSesionAbierta())){
				if(!NumeracionTipoPantalla.PANTALLA_CALIFICACION.getId().equals(controlSesionesManejador.consultarPantallaPassword(usuario.getIdUsuario()))){
					
					if(!controlSesionesManejador.controladorSesiones(usuario.getIdUsuario(),TipoSesionesAbiertas.DOS_SESION.getId())){
//						CatParametros valida =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion = ? ", SiafaConstantes.REGS_NO_MINUTOS_VALIDAR);
						throw new ValidationException("loggin.autenticaion.sesion.ocupada", regs, "");
					}
				}
			}else if(TipoSesionesAbiertas.UNA_SESION.getId().equals(usuario.getFmatfTCatSesionAbierta().getIdSesionAbierta())){
				if(!NumeracionTipoPantalla.PANTALLA_CALIFICACION.getId().equals(controlSesionesManejador.consultarPantallaPassword(usuario.getIdUsuario()))){
					if(controlSesionesManejador.controladorSesiones(usuario.getIdUsuario(),TipoSesionesAbiertas.UNA_SESION.getId()) == false ){
//						CatParametros valida =(CatParametros)findUniqueByProperties(CatParametros.class , "descripcion = ? ", SiafaConstantes.REGS_NO_MINUTOS_VALIDAR);
						throw new ValidationException("loggin.autenticaion.sesion.ocupada", regs, "");
					}
				}
			}
			return usuario;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al autenticar usuario");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#autenticarUsuarioPre(java.lang.String, java.lang.String)
	 */
	@Override
	public CatUsuarios autenticarUsuarioPre(final String nombreUsuario, final String password) throws FinanMadridException, ValidationException {
		log.debug("Autenticando usuario" + nombreUsuario + "..");
		try {
			
			if (!Str.tieneValor(nombreUsuario) || !Str.Valida_Alfanumerico(nombreUsuario)){
				throw new ValidationException("msg.noUser");
			}
			
			CatUsuarios usuario = (CatUsuarios) findUniqueByProperty("usuario", nombreUsuario,CatUsuarios.class);			
			if (usuario == null) {
				throw new ValidationException("msg.noUser");
			}
			
			if (SiafaConstantes.ACTIVO.equals(AccesoRecurso.sistemaConf.getMessage("COTIZADOR_ACTIVO")) && !AccesoRecurso.sistemaConf.getMessage("COTIZADOR_USUARIOS").contains(nombreUsuario)) {
				throw new ValidationException("loggin.autenticaion.sisConf", nombreUsuario);
			}
			
			//Obtiene el estatus del usuario en la bitacora de logeo
			FmatfTBitacoraLogeo bitacoraLogeo =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());

			//Valida si el id_acceso_logeo esta en bloqueado por intentos
			if ( bitacoraLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo().equals(2L)){
				throw new ValidationException("loggin.autenticaion.bloqueo.intentos");
			}
			
			CadenaB64 cadena = new CadenaB64();					
			if (!cadena.cifra(password).equals(usuario.getPassword())) {
				if(guardarBloqueoIntentosUsuario(bitacoraLogeo, usuario)) //si no ha llegado al maximo numero de intentos manda mensaje de pass erroneo
					throw new ValidationException("msg.noPasss",nombreUsuario);
				else//si ya se bloqueo se manda mensaje de bloqueado por intentos
					throw new ValidationException("loggin.autenticaion.bloqueo.intentos");
			}		
			
			//Obtiene la clave de  bloqueo por dias para validar
//			FmatfTCatAccesoLogeo bloqueoPorDias = (FmatfTCatAccesoLogeo) findUniqueByProperties(FmatfTCatAccesoLogeo.class , "descripcion = ? ", SiafaConstantes.DESC_BLOQUEO_DIAS);

			//Obtiene el numero de dias de inactividad
			Long diasInactividad = new  FechaUtil().getNumDays(bitacoraLogeo.getFechaUltimoAcceso(), new Date());
			
			//Obtiene el parametro para el numero maximo de dias de inactividad
			Long diasUsoSistema = ParametrosSistema.obtenerValorLong(IndiceParametros.DIAS_USO_SISTEMA);
			
			
			//Valida si ya esta bloqueado por dias de inactividad o si ya llego al maximo numero de dias 
			if(bitacoraLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo().equals(3L) || diasInactividad > diasUsoSistema){
				//Registra en la bitacora la causa del bloqueo y la fecha
				//bitacoraLogeo.setFecha(new Date());
				//bitacoraLogeo.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(SiafaConstantes.TRES_LONG));
				//loginManejador.ejecutarInactividad(bitacoraLogeo,3L,usuario.getIdUsuario());

//				FmatfTBitacoraLogeo bitacoraLogeoDIAS =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());
//				bitacoraLogeoDIAS.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(SiafaConstantes.TRES_LONG));
				
				throw new ValidationException("loggin.autenticaion.bloqueo.dias");
			}
			
			
			//Valida si el id_acceso_logeo esta en bloqueado por intentos
			if ( bitacoraLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo().equals(4L)){
				throw new ValidationException("loggin.autenticaion.bloqueo.respuestas");
			}
			
			guardarReinicioBitacoraBloqueos(bitacoraLogeo, usuario);
			
			return usuario;
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al autenticar usuario");
		}
	}
	
	
	/**
	 * 
	 * @param usuario
	 * @throws FinanMadridException
	 */
	private void guardarReinicioBitacoraBloqueos(FmatfTBitacoraLogeo bitacoraLogeo, CatUsuarios usuario)throws FinanMadridException{
		try {
			
			if (bitacoraLogeo == null){
				bitacoraLogeo =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());
			}
			
			bitacoraLogeo.setControlConteo(SiafaConstantes.CERO_LONG);
			bitacoraLogeo.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(SiafaConstantes.UNO_LONG));
			bitacoraLogeo.setFechaUltimoAcceso(new Date());
			
			guardar(bitacoraLogeo);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error en guardarReinicioBitacoraBloqueos");
		}
	}
	
	
	/**
	 * Registra en la bitacora el contador actualizado, la fecha de hoy
	 * 
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	private boolean guardarBloqueoIntentosUsuario(FmatfTBitacoraLogeo bitacoraLogeo, CatUsuarios usuario)throws FinanMadridException {
		try {
			
			if (bitacoraLogeo == null) {
				bitacoraLogeo =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());
			}
			
			Long contador = bitacoraLogeo.getControlConteo() + SiafaConstantes.UNO_LONG;
			Long limiteIntentos = ParametrosSistema.obtenerValorLong(IndiceParametros.LIMITE_INTENTOS_BLOQUEO_USUARIO);

			if(contador >= limiteIntentos){
				
				bitacoraLogeo.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(SiafaConstantes.UNO_LONG+1));
				bitacoraLogeo.setFecha(new Date());
				bitacoraLogeo.setControlConteo(contador);
				guardar(bitacoraLogeo);
				return false;
				
			} else {
				
				bitacoraLogeo.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(SiafaConstantes.UNO_LONG));
				bitacoraLogeo.setControlConteo(contador);
				guardar(bitacoraLogeo);
				
				return true;
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error en guardarBloqueoUsuario");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#getUsuario(java.lang.Long)
	 */
	@Override
	public CatUsuarios getUsuario(final Long idDatosPerNivel) throws FinanMadridException {
		log.debug("Obteniendo usuario de la persona con id: " + idDatosPerNivel + "...");
		try {
			CatUsuarios usuario = null;
			DatosPerNiveles datosPerNivel = (DatosPerNiveles) findById(idDatosPerNivel, DatosPerNiveles.class);
			if (datosPerNivel.getRelUsuarioNivels().isEmpty()) {
				throw new FinanMadridException("La persona no tiene usuario");
			}
			if (datosPerNivel.getRelUsuarioNivels().size() > 1) {
				throw new FinanMadridException("La persona con id " + idDatosPerNivel + "tiene mas de un usuario");
			}
			for (RelUsuarioNivel relUsuarioNivel : datosPerNivel.getRelUsuarioNivels()) {
				usuario = relUsuarioNivel.getCatUsuarios();
			}

			return usuario;
		} catch (FinanMadridException fme) {
			throw fme;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al obtener usuario de la persona con id: " + idDatosPerNivel);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#obtenerNombreUsuario(java.lang.Long)
	 */
	@Override
	public String obtenerNombrePersonal(final Long idUsuario)  throws FinanMadridException {
		log.debug("Obteniendo nombre personal de usuario");
		try {
			StringBuilder nombre = new StringBuilder();
			SqlFilter sqlFilter = new UsuarioSqlFilter(idUsuario);
			sqlFilter.setUniqueOperation(UniqueOperation.single());
			SqlDatosUsuarios datosUsuario = (SqlDatosUsuarios) filterService.getUniqueResultBySqlFilter(sqlFilter);
			if (datosUsuario != null) {
				if (StringUtils.isNotBlank(datosUsuario.getNombre())) {
					nombre.append(datosUsuario.getNombre());
				}
				if (StringUtils.isNotBlank(datosUsuario.getPaterno())) {
					nombre.append(" ");
					nombre.append(datosUsuario.getPaterno());
				}
				if (StringUtils.isNotBlank(datosUsuario.getMaterno())) {
					nombre.append(" ");
					nombre.append(datosUsuario.getMaterno());
				}
			}
			
			return nombre.toString();
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar nombre usuario");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#getDatosPerNivelByUsuario(finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	@Override
	public DatosPerNiveles getDatosPerNivelByUsuario(CatUsuarios usuario) throws FinanMadridException, ValidationException {
		log.debug("Obteniendo los datos por nivel del usuario con id: " + usuario.getIdUsuario() + "...");
		
		try {
		
			DatosPerNiveles datosPerNivel = null;
			usuario = (CatUsuarios) findById(usuario.getIdUsuario(), CatUsuarios.class);
			
			if (usuario.getRelUsuarioNivels().isEmpty()) {
				throw new ValidationException("error.validacion","El usuario no tiene datos por nivel");
			}
			
			if (usuario.getRelUsuarioNivels().size() > 1) {
				throw new ValidationException("error.validacion","La persona con id " + usuario.getIdUsuario() + "tiene mas de un usuario");
			}
			
			for (RelUsuarioNivel relUsuarioNivel : usuario.getRelUsuarioNivels()) {
				datosPerNivel = relUsuarioNivel.getDatosPerNiveles();
			}

			return datosPerNivel;
			
		} catch (ValidationException fme) {
			throw fme;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al obtener los datos por nivel del usuario con id: " + usuario.getIdUsuario());
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#eliminarPerfilUsuario(finanmadrid.persistencia.pojo.CatUsuarios, finanmadrid.persistencia.pojo.CatPerfiles)
	 */
	@Override
	public void eliminarPerfilUsuario(final CatUsuarios usuario, final CatPerfiles perfil) throws FinanMadridException {
		log.debug("Eliminando un perfil de un usuario...");
		try {
			RelUsuarioPerfiles relUsuarioPerfil = (RelUsuarioPerfiles) findById(new RelUsuarioPerfilesId(perfil, usuario), RelUsuarioPerfiles.class);
			eliminar(relUsuarioPerfil);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al eliminar un perfil de un usuario");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#guardarPerfilUsuario(finanmadrid.persistencia.pojo.CatUsuarios, finanmadrid.persistencia.pojo.CatPerfiles)
	 */
	@Override
	public void guardarPerfilUsuario(final CatUsuarios usuario, final CatPerfiles perfil) throws FinanMadridException {
		log.debug("Agregando un perfil de un usuario...");
		try {
			guardar(new RelUsuarioPerfiles(new RelUsuarioPerfilesId(perfil, usuario)));
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al eliminar un perfil de un usuario");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#guardarSustitucionDePerfilUsuario(finanmadrid.persistencia.pojo.CatUsuarios, finanmadrid.persistencia.pojo.CatPerfiles, finanmadrid.persistencia.pojo.CatPerfiles)
	 */
	@Override
	public void guardarSustitucionDePerfilUsuario(final CatUsuarios usuario, final Long cvePerfilActual, final Long cvePerfilSustituto) throws FinanMadridException {
		log.debug("Sustituyendo un perfil de un usuario...");
		try {
			if (!cvePerfilSustituto.equals(cvePerfilActual)) {
				eliminarPerfilUsuario(usuario, new CatPerfiles(cvePerfilActual));
				guardarPerfilUsuario(usuario, new CatPerfiles(cvePerfilSustituto));
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al sustituir un perfil de un usuario");
		}
	}
	

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#guardarModificacionPassword(java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public void guardarModificacionPassword(String nombreUsuario, String passwordActual, String passwordNuevo, String passwordConfirm) throws FinanMadridException, ValidationException {
		CadenaB64 cifrado = new CadenaB64();
		try {
			//VALIDA QUE CAPTURE PASSWORD DISTINTO AL ANTERIOR
			if (passwordNuevo.equals(passwordActual)) {
				throw new ValidationException("error.usuario", false,"La contraseña debe ser diferente a la anterior.");
			}
			//VALIDA QUE LA NUEVA CONTRASEÑA NUEVA Y LA CONFIRMACION SEAN LA MISMA
			if (!passwordNuevo.equals(passwordConfirm)) {
				throw new ValidationException("error.usuario", false,"La contraseña de confirmación es diferente.");
			}
			
			CatUsuarios usuario = autenticarUsuario(nombreUsuario, passwordActual);
			//VALIDA QUE EL NUEVO PASSWORD NO SE ENCUENTRE ENTRE LOS ULTIMOS 7 PASSWORDS
			if (validaHistoricoPassword(usuario, passwordNuevo)){
				FmatfTBitacoraLogeo bitacoraLogeo = null;
				bitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperty("catUsuarios.idUsuario", usuario.getIdUsuario(), FmatfTBitacoraLogeo.class);
				
				//if (Str.Valida_Alfanumerico(passwordNuevo)) {
					//SETEA Y GUARDA EL NUEVO PASSWORD EN EL CATALOGO DE USUARIOS 
					usuario.setPassword(cifrado.cifra(passwordNuevo));
					guardar(usuario);
					//SETEA Y GUARDA EN LA BITACORA LA FECHA DE CAMBIO DE PASSWORD
					bitacoraLogeo.setFechaCambioPassword(new Date());
					guardar(bitacoraLogeo);
					
					//SI SE RESETEO EL PASSWORD NO SE ALMACENA EN EL HISTORICO EL PASSWORD TEMPORAL, SE PIERDE EL PASSWORD ANTERIOR 
					if(bitacoraLogeo .getFmatfTCatPrimeraVezLogeo().getIdPrimeraVezLogeo()!= 0L){
						//SETEA Y GUARDA EN LA TABLA DE HISTORICO EL PASSWORD ANTERIOR
						FmatfTHistoricoPassword historico = new FmatfTHistoricoPassword ();
						historico.setFechaVigencia(new Date());
						historico.setCatUsuarios(usuario);
						historico.setPassword(cifrado.cifra(passwordActual));
						guardar(historico);
					}
				//}				
			}else{
				String maxi = controlDesbloqueoUsuariosManejador.consultarMaxHistPass();
				
				throw new ValidationException("error.usuario", false,"La contraseña debe ser diferente a las ultimas " + 
				maxi +" registradas.");
			}

		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","al cambiar la contraseña del usuario");
		}
	}
	
	
	public boolean validaHistoricoPassword(CatUsuarios usuario, String nuevoPassword) throws Exception{
		CadenaB64 cifrado = new CadenaB64();
		List<FmatfTHistoricoPassword> historico = new ArrayList<FmatfTHistoricoPassword>();
		
		HistoricoPasswordNQFilter nqFilter = new HistoricoPasswordNQFilter("findHistoricoPassword", usuario.getIdUsuario());
		historico = (List<FmatfTHistoricoPassword>) filterService.findByNQFilter(nqFilter);
		
		//primera vez que ingresa el password a la tabla
		if (historico.size() == 0) 
			return true;
		else{
			for (FmatfTHistoricoPassword elemento:historico) {
				//SI EL NUEVO PASSWORD COINCIDE CON ALGUNO DEL HISTORICO DEVUELVE FALSE
				if(cifrado.cifra(nuevoPassword).equals(elemento.getPassword()))
					return false;
			}
		}
		return true;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#getPerfilesFromUser(java.lang.Long)
	 */
	@Override
	public Set<CatPerfiles> consultarPerfiles(final Long idUsuario) throws FinanMadridException {
		log.debug("Obteniendo perfiles del usuario "+idUsuario+"...");
		try {
			CatUsuarios usuario = (CatUsuarios) findById(idUsuario, CatUsuarios.class);
			Set<CatPerfiles> perfilesSet = new HashSet<CatPerfiles>();
			for (Object rel : usuario.getRelUsuarioPerfileses()) {
				RelUsuarioPerfiles relUsuarioPerfiles = (RelUsuarioPerfiles) rel;
				perfilesSet.add(relUsuarioPerfiles.getId().getCatPerfiles());
			}
			return perfilesSet;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener perfiles del usuario");
		}
	}
	

	@Override
	public FmatfTBitacoraLogeo primeraVezLogeo(Long idUsuario) throws FinanMadridException {
		log.debug("Obteniendo datos bitacora bloqueo logeo...");
		try{
			FmatfTBitacoraLogeo primeraVezLogeo =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", idUsuario);
			return primeraVezLogeo;
		} catch(Exception e){
			throw new FinanMadridException(e,"error.general","Error al obtener bitacora bloqueo logeo");
		}
	}

	public void actualizaPrimeraVezLogeo(String idUsuario) throws FinanMadridException {
		try {
			CatUsuarios usuario = null;
			usuario = (CatUsuarios) findUniqueByProperty("usuario", idUsuario,CatUsuarios.class);
			FmatfTBitacoraLogeo fmatfTBitacoraLogeo =(FmatfTBitacoraLogeo)findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());
			fmatfTBitacoraLogeo.getFmatfTCatPrimeraVezLogeo().setIdPrimeraVezLogeo(SiafaConstantes.UNO_LONG);
			guardar(fmatfTBitacoraLogeo);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error en actualizaPrimeraVezLogeo");
		}
		
	}
	

	public List<NombreValor> obtieneLstStatus(){
		log.debug("Obteniendo status para combo ");
		List<NombreValor> listaDatos = new ArrayList<NombreValor>();
		List<CatStatusUsuario> listaStatus = (List<CatStatusUsuario>) findAll(CatStatusUsuario.class);
		for (CatStatusUsuario element : listaStatus) {
			listaDatos.add(new NombreValor(element.getDescripcion(), element.getCveStatusUsuario() + ""));
		}
		Parser.orderLNV(listaDatos);
		return listaDatos;
	
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.login.UsuarioService#consultarPerfiles()
	 */
	@Override
	public List<NombreValor> consultarPerfiles() throws FinanMadridException {
		log.debug("Obteniendo perfiles para combo" );
		try {
			List<NombreValor> listaDatos = new ArrayList<NombreValor>();
			
			List<CatPerfiles> lstPerfiles= (List<CatPerfiles>) findByWhere("cvePerfil in( " +
			ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_AGENTE) + ", "+
			ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_ASESOR_FMM) + ", "+
			ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_ASESOR_EXT) + ", "+
			ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_COORD_COMERCIAL) + ", "+
			ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_DIRECTOR_COMERCIAL) + ", "+
			ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_PRESCRIPTOR) + ", "+
			ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_SUBAGENTE) +","+
			ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_COTIZADOR) +","+
			ParametrosSistema.obtenerValor(IndiceParametros.PERFIL_TECNICOC) +  ") "
			
			
			, CatPerfiles.class);
			
			for(CatPerfiles  element: lstPerfiles){
				listaDatos.add(new NombreValor(element.getNombre(),element.getCvePerfil() +""));
			}
			Parser.orderLNV(listaDatos);
			
			return listaDatos;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener perfiles para combo");
		}
	}
	@Override
	public List<?> findAll(Class<?> clase) {		
		return getSiafaDAO().findAll(clase);
	}
	
	public List<SqlDatosUsuarios> consultar(SqlDatosUsuarios persona) throws FinanMadridException{
		
		log.debug("Consulta los datos para crear las inscripciones");
		try {
			SqlFilter filter = new DatosUsuarioComercialSqlFilter(persona.getCvePerfil(), 
																persona.getCveStatusUsuario() , 
																persona.getUsuario() ,
																persona.getNombre() ,
																persona.getPaterno() , 
																persona.getMaterno());
			
			List<SqlDatosUsuarios> lstdatos = (List<SqlDatosUsuarios>) filterService.findBySqlFilter(filter);
			return lstdatos;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar usuarios");
		}
	}
	
public List<SqlDatosUsuarios> consultar(final String usuario, final String nombre, final String paterno, final String materno, final Long cvePerfil, final Long cveStatusUsuario) throws FinanMadridException {
		
		log.debug("Consulta los datos para crear las inscripciones");
		try {

			SqlFilter filter = new UsuarioSqlFilter(cvePerfil, cveStatusUsuario, usuario, nombre, paterno, materno);
			List<SqlDatosUsuarios> lstdatos = (List<SqlDatosUsuarios>) filterService.findBySqlFilter(filter);
			return lstdatos;
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar usuarios");
		}
	}

	
	public void setLoginManejador(LoginService loginManejador) {
		this.loginManejador = loginManejador;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
	
	public void setControlDesbloqueoUsuariosManejador(ControlDesbloqueoUsuariosService controlDesbloqueoUsuariosManejador) {
		this.controlDesbloqueoUsuariosManejador = controlDesbloqueoUsuariosManejador;
	}
	
	public void setControlSesionesManejador(ControlSesionesService controlSesionesManejador) {
		this.controlSesionesManejador = controlSesionesManejador;
	}

	
}
