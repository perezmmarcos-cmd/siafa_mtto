package finanmadrid.dominio.login;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.recursos.AccesoRecurso;
import finanmadrid.constantes.LoginConstantes.AccesoLogeo;
import finanmadrid.constantes.LoginConstantes.EstatusSesiones;
import finanmadrid.constantes.LoginConstantes.PrimeraVezLogeo;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusUsuario;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.catalogos.ControlSesionesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatAccesoLogeo;
import finanmadrid.persistencia.pojo.FmatfTCatTipoSesion;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.security.CadenaB64;
import hildebrando.framework.util.FechaUtil;

/**
 * Implementacion de operaciones y validaciones que insiden en un usuario.
 * 
 * @author amarroqu
 */
public class LoginManejador extends SiafaManejador implements LoginService {
	private final Log log = LogFactory.getLog(LoginManejador.class);
	
	private FilterService filterService;
//	private ControlDesbloqueoUsuariosService controlDesbloqueoUsuariosManejador;
	private ControlSesionesService controlSesionesManejador;
//	private UsuarioService usuarioManejador;
//	private AperturaConsultaManejador aperturaConsultaManejador;
	
	
	/**
	 * 
	 */
	@Override
	public CatUsuarios validarCredenciales(final String nombreUsuario, final String password) throws ValidationException, FinanMadridException {
		log.debug("Autenticando usuario "+nombreUsuario+"...");
		try {
			
			
//			DatosGeneralesSubprimeBean datosGeneralesSubprimeBean = new DatosGeneralesSubprimeBean();
//			
//			datosGeneralesSubprimeBean.setPaterno("AIMAR");
//			datosGeneralesSubprimeBean.setMaterno(null);
//			datosGeneralesSubprimeBean.setNombre("PABLO CESAR");
//			datosGeneralesSubprimeBean.setFechaNacimiento(Parser.mkDate("01/01/1994","dd/mm/yyyy"));
//			datosGeneralesSubprimeBean.setRfc("AIPA940101JM7");
//			datosGeneralesSubprimeBean.setSexo("M");
//			datosGeneralesSubprimeBean.setCveEdoCivil(1L);
//			datosGeneralesSubprimeBean.setCveNacionalidad(1L);
//			datosGeneralesSubprimeBean.setCveGradoEstudios(1L);
//			datosGeneralesSubprimeBean.setCveEstado(1L);
//			datosGeneralesSubprimeBean.setDependiente(0L);
//			datosGeneralesSubprimeBean.setCurp("123456789123456789");
//			datosGeneralesSubprimeBean.setEmail("river@gmail.com");
//			datosGeneralesSubprimeBean.setCveVivienda(1L);
//			datosGeneralesSubprimeBean.setOcupadoCargoSiNo("NO");
//			datosGeneralesSubprimeBean.setCargo(null);
//			datosGeneralesSubprimeBean.setCveTipoCalle(1L);
//			datosGeneralesSubprimeBean.setNombreCalle("SIEMPRE VIVA");
//			datosGeneralesSubprimeBean.setNumExterno("10");
//			datosGeneralesSubprimeBean.setNumInterno(null);
//			datosGeneralesSubprimeBean.setIdTiposDomicilios(1L);
//			datosGeneralesSubprimeBean.setClaveCodigoPostal("01210");
//			datosGeneralesSubprimeBean.setClaveEstado("09");
//			datosGeneralesSubprimeBean.setClaveCiudad("010");
//			datosGeneralesSubprimeBean.setClaveColonia("0082");
//			datosGeneralesSubprimeBean.setAntiguedadAnios(10L);
//			datosGeneralesSubprimeBean.setAntiguedadMeses(10L);
//			datosGeneralesSubprimeBean.setLadaCelular("55");
//			datosGeneralesSubprimeBean.setCelularNumero("55555555");
//			datosGeneralesSubprimeBean.setIdDatosPerNivel(3901L);
//			
//			DatosLaboralesSubprimeBean datosLaboralesSubprimeBean = new DatosLaboralesSubprimeBean();
//			
//			
//			datosLaboralesSubprimeBean.setIdRegimenFiscal(1L);
//			datosLaboralesSubprimeBean.setCveProfesion(36L);
//			datosLaboralesSubprimeBean.setInicioLaboral(Parser.mkDate("01/01/2024","dd/mm/yyyy"));
//			datosLaboralesSubprimeBean.setIdClienteEmpleado(1L);
//			datosLaboralesSubprimeBean.setIdEmpleoInegi(1L);
//			datosLaboralesSubprimeBean.setIdActividadEcoCnbv(1L);
//			datosLaboralesSubprimeBean.setFechaContratoActual(Parser.mkDate("01/01/2024","dd/mm/yyyy"));
//			datosLaboralesSubprimeBean.setCveContrato(1L);
//			datosLaboralesSubprimeBean.setPuesto("PUESTO");
//			datosLaboralesSubprimeBean.setEmpresa("EMPRESA");
//			datosLaboralesSubprimeBean.setCveActividad(1L);
//			datosLaboralesSubprimeBean.setIdCatSectorEmpresa(1L);
//			datosLaboralesSubprimeBean.setActividadPrincipal("ACTIVIDAD PRINCIPAL");
//			datosLaboralesSubprimeBean.setEmail("laborales@gmail.com");
//			datosLaboralesSubprimeBean.setAntiguedadAnios(10L);
//			datosLaboralesSubprimeBean.setAntiguedadMeses(1L);
//			datosLaboralesSubprimeBean.setCveTipoCalle(1L);
//			datosLaboralesSubprimeBean.setNombreCalle("SIEMPRE VIVA TRABAJO");
//			datosLaboralesSubprimeBean.setNumExterno("100");
//			datosLaboralesSubprimeBean.setNumInterno("10");
//			datosLaboralesSubprimeBean.setClaveCodigoPostal("01210");
//			datosLaboralesSubprimeBean.setClaveEstado("09");
//			datosLaboralesSubprimeBean.setClaveCiudad("010");
//			datosLaboralesSubprimeBean.setClaveColonia("0082");
//			datosLaboralesSubprimeBean.setLadaOficina("55");
//			datosLaboralesSubprimeBean.setOficinaNumero("55555555");
//			datosLaboralesSubprimeBean.setOficinaExt("5555");
//			
//			DatosEconomicosSubprimeBean datosEconomicosSubprimeBean = new DatosEconomicosSubprimeBean();
//			datosEconomicosSubprimeBean.setBruto(0.0);
//			datosEconomicosSubprimeBean.setNeto(0.0);
//			datosEconomicosSubprimeBean.setEgresoMensualFijo(0.0);
//			datosEconomicosSubprimeBean.setEgresoAlquilerHipoteca(0.0);
//			datosEconomicosSubprimeBean.setVariable(0.0);
//			datosEconomicosSubprimeBean.setConceptoVariable(null);
//			datosEconomicosSubprimeBean.setOtrosIngresos(0.0);
//			datosEconomicosSubprimeBean.setConceptoOtrosIngresos(null);
//			datosEconomicosSubprimeBean.setVehiculoPropio("N");
//			datosEconomicosSubprimeBean.setVehiculoPropioDescripcion(null);
//			datosEconomicosSubprimeBean.setValorPatrimonio(0.0);
//			datosEconomicosSubprimeBean.setValorPatrimonioDescripcion(null);
//			datosEconomicosSubprimeBean.setIdOrigenRecursos(1L);
//			datosEconomicosSubprimeBean.setEfirma("00000");
//			
//			DatosRefPersonalesSubprimeBean datosRefPersonalesSubprimeBeanUno = new DatosRefPersonalesSubprimeBean();
//			datosRefPersonalesSubprimeBeanUno.setPaterno("FRANCHESCOLLI");
//			datosRefPersonalesSubprimeBeanUno.setMaterno("FRANCHESCOLLI");
//			datosRefPersonalesSubprimeBeanUno.setNombre("ENZO");
//			datosRefPersonalesSubprimeBeanUno.setAniosConocerlo(10L);
//			datosRefPersonalesSubprimeBeanUno.setCveParentesco(1L);
//			datosRefPersonalesSubprimeBeanUno.setLada("55");
//			datosRefPersonalesSubprimeBeanUno.setNumero("55555555");
//			datosRefPersonalesSubprimeBeanUno.setExtension("5555");
//			datosRefPersonalesSubprimeBeanUno.setCveTipoTelefono(1L);
//			
//			DatosRefPersonalesSubprimeBean datosRefPersonalesSubprimeBeanDos = new DatosRefPersonalesSubprimeBean();
//			datosRefPersonalesSubprimeBeanDos.setPaterno("FRANCHESCOLLIDOS");
//			datosRefPersonalesSubprimeBeanDos.setMaterno("FRANCHESCOLLIDOS");
//			datosRefPersonalesSubprimeBeanDos.setNombre("ENZODOS");
//			datosRefPersonalesSubprimeBeanDos.setAniosConocerlo(10L);
//			datosRefPersonalesSubprimeBeanDos.setCveParentesco(2L);
//			datosRefPersonalesSubprimeBeanDos.setLada("55");
//			datosRefPersonalesSubprimeBeanDos.setNumero("55555555");
//			datosRefPersonalesSubprimeBeanDos.setExtension("5555");
//			datosRefPersonalesSubprimeBeanDos.setCveTipoTelefono(1L);
//			
//			DatosDocumentosSubprimeBean datosDocumentosSubprimeBean = new DatosDocumentosSubprimeBean();
//			datosDocumentosSubprimeBean.setIdDocumento(1L);
//			datosDocumentosSubprimeBean.setNumeroIdentificacion("1234567891");
//			datosDocumentosSubprimeBean.setFechaExpiracion(Parser.mkDate("01/01/2030","dd/mm/yyyy"));
//			
//			DatosVehiculoSubprimeBean datosVehiculoSubprimeBean = new DatosVehiculoSubprimeBean();
//			datosVehiculoSubprimeBean.setIdDescripcion("243508012013");
//			datosVehiculoSubprimeBean.setDescripcionCompletaVehiculo("MODELO DESCONOCIDO");
//			datosVehiculoSubprimeBean.setIdTipoBroker(4L);
//			datosVehiculoSubprimeBean.setNuevoUsado("N");
//			datosVehiculoSubprimeBean.setCveTipoVehiculo(1L);
//			datosVehiculoSubprimeBean.setCveUsoVehiculo(1L);
//			
//			
//			
//			aperturaConsultaManejador.guardarSolicitudParcialSubprime(datosGeneralesSubprimeBean, datosLaboralesSubprimeBean
//					, datosEconomicosSubprimeBean, datosRefPersonalesSubprimeBeanUno, datosRefPersonalesSubprimeBeanDos
//					, datosDocumentosSubprimeBean, datosVehiculoSubprimeBean);
			
			
			
			if (!Str.tieneValor(nombreUsuario) || !Str.Valida_Alfanumerico(nombreUsuario)) {
				throw new ValidationException("msg.noUser");
			}
			
			CatUsuarios usuario = (CatUsuarios) findUniqueByProperty("usuario", nombreUsuario,CatUsuarios.class);	
			if (usuario == null) {
				throw new ValidationException("msg.noUser");
			}

			Long idusuario = usuario.getIdUsuario();
			FmatfTBitacoraLogeo bitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", idusuario);
			
			//Obtiene el numero de dias de inactividad
			Long diasInactividad = new  FechaUtil().getNumDays(bitacoraLogeo.getFechaUltimoAcceso(), new Date());
			//Nnumero maximo de dias de inactividad
			Long diasUsoSistema = ParametrosSistema.obtenerValorLong(IndiceParametros.DIAS_USO_SISTEMA);
			
			if(bitacoraLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo().equals(3L) || diasInactividad > diasUsoSistema){
				ejecutarInactividad(bitacoraLogeo, 3L,usuario.getIdUsuario());
			}
			if (EstatusUsuario.INACTIVO.getClave().equals(usuario.getCatStatusUsuario().getCveStatusUsuario())
					|| EstatusUsuario.BAJA.getClave().equals(usuario.getCatStatusUsuario().getCveStatusUsuario())) {
					throw new ValidationException("loggin.autenticaion.estatus");
			}
			
			if (SiafaConstantes.ACTIVO.equals(AccesoRecurso.sistemaConf.getMessage("COTIZADOR_ACTIVO")) && !AccesoRecurso.sistemaConf.getMessage("COTIZADOR_USUARIOS").contains(nombreUsuario)) {
				throw new ValidationException("loggin.autenticaion.sisConf", nombreUsuario);
			}
			

			
			//Valida si el id_acceso_logeo esta en bloqueado por intentos
			if (AccesoLogeo.BLOQUEADO_POR_INTENTOS.getClave().equals(bitacoraLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo())) {
				throw new ValidationException("loggin.autenticaion.bloqueo.intentos");
			}
			
			if (AccesoLogeo.BLOQUEADO_POR_INACTIVIDAD.getClave().equals(bitacoraLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo())) {
				throw new ValidationException("loggin.autenticaion.bloqueo.dias");
			}
			
			if (AccesoLogeo.BLOQUEADO_POR_RESPUESTAS_EQUIVOCADAS.getClave().equals(bitacoraLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo())) {
				throw new ValidationException("loggin.autenticaion.bloqueo.respuestas");
			}
			
			
			CadenaB64 cadena = new CadenaB64();					
			if (!cadena.cifra(password).equals(usuario.getPassword())) {
				guardarBloqueoIntentosUsuario(bitacoraLogeo, usuario);
				
				if (AccesoLogeo.BLOQUEADO_POR_INTENTOS.getClave().equals(bitacoraLogeo.getFmatfTCatAccesoLogeo().getIdAccesoLogeo())) {
					throw new ValidationException("loggin.autenticaion.bloqueo.intentos");
				} else {
					//throw new ValidationException("msg.noPass", usuario.getUsuario());
					throw new ValidationException("msg.noPass");
				}
			}

			return usuario;
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al autenticar usuario");
		}
	}
	
	@Override
	public void validarSesion(CatUsuarios usuario) throws ValidationException, FinanMadridException {
		try {
			FmatfTBitacoraLogeo bitacoraLogeo = (FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());
			
			try {
			
				if(controlSesionesManejador.obtenerTotalPreguntas(usuario.getIdUsuario()) < 2) {
					throw new ValidationException("SIN_PREGUNTAS");
				}
				
				if(PrimeraVezLogeo.USUARIO_NUEVO.getClave().equals(bitacoraLogeo.getFmatfTCatPrimeraVezLogeo().getIdPrimeraVezLogeo())) {
					throw new ValidationException(SiafaConstantes.PASSW);
				}
				
				int dias = FechaUtil.diferenciaDias(new Date(), bitacoraLogeo.getFechaCambioPassword());
				if (dias > ParametrosSistema.obtenerValorInt(IndiceParametros.DIAS_CONTEO_PASSWORD)) {
					throw new ValidationException(SiafaConstantes.PASSW);
				}
				
				if(EstatusSesiones.SESION_BLOQUEADA.getId().equals(bitacoraLogeo.getFmatfTCatTipoSesion().getIdTipoSesion())) {
					throw new ValidationException("SESION_BLOQUEADA");
				}
	
				bitacoraLogeo.setFechaUltimoAcceso(new Date());
				bitacoraLogeo.setControlConteo(0L);
				bitacoraLogeo.setControlSesiones(bitacoraLogeo.getControlSesiones()+1);
				bitacoraLogeo.setFmatfTCatTipoSesion(new FmatfTCatTipoSesion(EstatusSesiones.SESION_BLOQUEADA.getId()));
				
			} finally {
				guardar(bitacoraLogeo);
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Al validar sesion de usuario");
		}
		
	}
	
	
	
	/*
	 * 
	 * @param bitacoraLogeo
	 * @param usuario
	 * @return
	 * @throws FinanMadridException
	 */
	public void guardarBloqueoIntentosUsuario(FmatfTBitacoraLogeo bitacoraLogeo, CatUsuarios usuario)throws FinanMadridException, ValidationException {
		try {
			
			Long limiteIntentos = ParametrosSistema.obtenerValorLong(IndiceParametros.LIMITE_INTENTOS_BLOQUEO_USUARIO);
			
			if (bitacoraLogeo == null) {
				bitacoraLogeo =(FmatfTBitacoraLogeo) findUniqueByProperties(FmatfTBitacoraLogeo.class , "catUsuarios.idUsuario = ? ", usuario.getIdUsuario());
			}
			

			if (bitacoraLogeo != null) {
				Long conteo = bitacoraLogeo.getControlConteo() +1;	

				if(conteo >= limiteIntentos) {
					
					bitacoraLogeo.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(AccesoLogeo.BLOQUEADO_POR_INTENTOS.getClave()));
					bitacoraLogeo.setFecha(new Date());
					bitacoraLogeo.setControlConteo(conteo);
				} else {
					
//					bitacoraLogeo.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(AccesoLogeo.DESBLOQUEADO.getClave()));
					bitacoraLogeo.setControlConteo(conteo);
				}

				guardar(bitacoraLogeo);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error en guardarBloqueoUsuario");
		}
	}
	
	
	@SuppressWarnings("unchecked")
	public void ejecutarInactividad(FmatfTBitacoraLogeo fmatfTBitacoraLogeo, Long idAccesoLogeo, Long idUsuario)throws FinanMadridException, ValidationException  {
		try {
			@SuppressWarnings("unused")
			List<FmatfTBitacoraLogeo> consultalist = (List<FmatfTBitacoraLogeo>) findByProperties(FmatfTBitacoraLogeo.class, "catUsuarios.idUsuario = ? ",idUsuario);
			fmatfTBitacoraLogeo.setFecha(new Date());
			fmatfTBitacoraLogeo.setFmatfTCatAccesoLogeo(new FmatfTCatAccesoLogeo(3L));
			guardar(fmatfTBitacoraLogeo);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error en guardarBloqueoUsuario");
		}
	}	
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}
//	
//	public void setControlDesbloqueoUsuariosManejador(ControlDesbloqueoUsuariosService controlDesbloqueoUsuariosManejador) {
//		this.controlDesbloqueoUsuariosManejador = controlDesbloqueoUsuariosManejador;
//	}
	
	public void setControlSesionesManejador(ControlSesionesService controlSesionesManejador) {
		this.controlSesionesManejador = controlSesionesManejador;
	}

//	public void setUsuarioManejador(UsuarioService usuarioManejador) {
//		this.usuarioManejador = usuarioManejador;
//	}

//	public void setAperturaConsultaManejador(AperturaConsultaManejador aperturaConsultaManejador) {
//		this.aperturaConsultaManejador = aperturaConsultaManejador;
//	}

	
	
}
