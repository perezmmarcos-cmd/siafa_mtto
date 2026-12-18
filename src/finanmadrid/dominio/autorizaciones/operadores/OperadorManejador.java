package finanmadrid.dominio.autorizaciones.operadores;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;

import finanmadrid.beans.autorizaciones.OperadorBean;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.solicitud.SolicitudesAsignadasSqlFilter;
import finanmadrid.persistencia.pojo.AsignaSolPrescriptor;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.LimiteAutorizadoAnalista;
import finanmadrid.persistencia.pojo.RelOperadorOficinaAuxiliar;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.SqlSolicitudAsignada;
import finanmadrid.persistencia.servicios.FilterService;
import finanmadrid.util.singleton.SingleCatParametros;

/**
 * Implementación de operaciones del Operador del módulo autorizaciones
 * 
 * @author amarroqu
 */
@SuppressWarnings("unchecked")
public class OperadorManejador extends SiafaManejador implements OperadorService {
	private static final Log log = LogFactory.getLog(OperadorManejador.class);
	
	private FilterService filterService;
	private UsuarioService usuarioManejador;	
	private FacultadesService facultadesManejador;
	private static final String facultad = "NO_ATRIBUCIONES";
	private static final String facultadOperador = "AUTORIZA_EDICION_OPERA";
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.operadores.OperadorService#eliminarOperador(java.lang.Long)
	 */
	@Override
	public void eliminarOperador(Long idDatosPerniveles) throws FinanMadridException {
		log.debug("Eliminando persona "+idDatosPerniveles+" como operador de Autorizaciones...");
		try {
			SolicitudesAsignadasSqlFilter hqlFilter = new SolicitudesAsignadasSqlFilter(new DatosPerNiveles(idDatosPerniveles),true,EstatusOperacion.RECONCIDERAR.getClave(),EstatusOperacion.INGRESADA.getClave());
			List<SqlSolicitudAsignada> solicitudesList = (List<SqlSolicitudAsignada>) filterService.findBySqlFilter(hqlFilter);
			//elimina la relación con las solicitudes que tiene asignadas 
			for (SqlSolicitudAsignada sqlSolicitud : solicitudesList) {
				AsignaSolPrescriptor relacionAnalistaSolicitud = (AsignaSolPrescriptor) findById(sqlSolicitud.getSolicitudAsignada().getIdAsignaSolPres(),AsignaSolPrescriptor.class);
				eliminar(relacionAnalistaSolicitud);
			}
			LimiteAutorizadoAnalista analista = (LimiteAutorizadoAnalista) findById(idDatosPerniveles, LimiteAutorizadoAnalista.class);
			eliminar(analista);
			
			RelOperadorOficinaAuxiliar oficina = (RelOperadorOficinaAuxiliar) findById(idDatosPerniveles, RelOperadorOficinaAuxiliar.class);
			eliminar(oficina);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al eliminar operador");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.operadores.OperadorService#guardarOperador(finanmadrid.persistencia.pojo.LimiteAutorizadoAnalista, finanmadrid.persistencia.pojo.CatPerfiles)
	 */
	@Override
	public OperadorBean guardarOperador(final Long idOperador, final Long idPerfil, final Long idOficina, final Long montoFisicas, final Long montoMorales) throws ValidationException, FinanMadridException {
		log.debug("Guardando información del operador...");
		try {
			CatUsuarios usuario = usuarioManejador.getUsuario(idOperador);
			// Si encuentra un perfil de autorizaciones relacionado con el usuario lo sustituye sino inserta un nuevo perfil al usuario
			//if (isOperador(operador.getIdDatosPerNivel())){
			//Si es del grupo de operadores (es decir tiene facultades)
			if (idPerfil != null) {
				if(facultadesManejador.validaFacultades(usuario , facultadOperador)) {
					
//					if (SingleCatParametros.getInstance().getPerfilAsesorFMM().equals(idPerfil) ||
//							SingleCatParametros.getInstance().getPerfilAsesorExt().equals(idPerfil) ||
//							SingleCatParametros.getInstance().getPerfilCoordComercial().equals(idPerfil) ||
//							SingleCatParametros.getInstance().getPerfilMesaControl().equals(idPerfil)
//							) {
					if (ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ASESOR_FMM).equals(idPerfil) ||
						ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_ASESOR_EXT).equals(idPerfil) ||
						ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_COORD_COMERCIAL).equals(idPerfil) ||
						ParametrosSistema.obtenerValorLong(IndiceParametros.PERFIL_MESA_CONTROL).equals(idPerfil)
						) {
						
						desasignarSolicitudes(idOperador);
					}
					CatPerfiles perfilActual = getPerfilOperador(usuario);
					usuarioManejador.guardarSustitucionDePerfilUsuario(usuario, perfilActual.getCvePerfil(), idPerfil);
					
				} else {
					usuarioManejador.guardarPerfilUsuario(usuario, new CatPerfiles(idPerfil));
				}
			}
			
			LimiteAutorizadoAnalista limite = (LimiteAutorizadoAnalista) findById(idOperador, LimiteAutorizadoAnalista.class); 
			if (limite == null){
				limite = new LimiteAutorizadoAnalista(idOperador);
			}
			limite.setMonto(montoFisicas);
			limite.setMontoPersonasMorales(montoMorales);
			limite.setDatosPerNiveles(new DatosPerNiveles(idOperador));
			guardar(limite);
			
			
			RelOperadorOficinaAuxiliar relOperadorOficina = (RelOperadorOficinaAuxiliar) findById(idOperador, RelOperadorOficinaAuxiliar.class); 
			if (relOperadorOficina == null) {
				relOperadorOficina = new RelOperadorOficinaAuxiliar(idOperador);
			}
			DatosPerNiveles oficina = (DatosPerNiveles) findUniqueByProperties(DatosPerNiveles.class, "catNivel1.id.idNivel1 = ? and catNivel2.id.idNivel2 is null ", idOficina);
			relOperadorOficina.setIdDatosPerNivelOficina(oficina.getIdDatosPerNivel());
			relOperadorOficina.setCatNivel1(oficina.getCatNivel1());			
			guardar(relOperadorOficina);
			
			OperadorBean operadorBean = new OperadorBean();
			operadorBean.setIdDatosPerNivel(idOperador);
			operadorBean.setNombre(limite.getDatosPerNiveles().getNombre());
			operadorBean.setPaterno(limite.getDatosPerNiveles().getPaterno());
			operadorBean.setMaterno(limite.getDatosPerNiveles().getMaterno());
			operadorBean.setUsuario(usuario.getUsuario());
			operadorBean.setLimiteFisicas(limite.getMonto());
			operadorBean.setLimiteMorales(limite.getMontoPersonasMorales());
			operadorBean.setCvePerfil(idPerfil);

			return operadorBean;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al guardar información del operador");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.operadores.OperadorService#desasignarSolicitudes(java.lang.Long)
	 */
	@Override
	public void desasignarSolicitudes(final Long idDatosPerNivel) throws FinanMadridException {
		log.debug("Eliminando asociación entre operador con id "+idDatosPerNivel+" y sus solicitudes asginadas...");
		try {
			SolicitudesAsignadasSqlFilter hqlFilter = new SolicitudesAsignadasSqlFilter(new DatosPerNiveles(idDatosPerNivel),true,EstatusOperacion.RECONCIDERAR.getClave(),EstatusOperacion.INGRESADA.getClave());
			List<SqlSolicitudAsignada> solicitudesList = (List<SqlSolicitudAsignada>) filterService.findBySqlFilter(hqlFilter);
			for (SqlSolicitudAsignada sqlSolicitud : solicitudesList) {
				AsignaSolPrescriptor relacionAnalistaSolicitud = (AsignaSolPrescriptor) findById(sqlSolicitud.getSolicitudAsignada().getIdAsignaSolPres(),AsignaSolPrescriptor.class);
				eliminar(relacionAnalistaSolicitud);
			}	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Eliminando asociación entre operador con id "+idDatosPerNivel+" y sus solicitudes asginadas");
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.operadores.OperadorService#getPerfilOperador(finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	@Override
	public CatPerfiles getPerfilOperador(CatUsuarios usuario) throws FinanMadridException {
		log.debug("Obteniendo el perfil de autorizaciones del usuario con id: " + usuario.getIdUsuario()+"...");
		try {
			CatPerfiles perfil = null;
			usuario = (CatUsuarios) findById(usuario.getIdUsuario(), CatUsuarios.class);
			for (RelUsuarioPerfiles relUsuarioPerfil : usuario.getRelUsuarioPerfileses()) {
				if(facultadesManejador.validaFacultades(relUsuarioPerfil.getId().getCatPerfiles().getCvePerfil(), facultadOperador)){
				//if (PerfilesOperador.isPerfilOperador(relUsuarioPerfil.getId().getCatPerfiles().getCvePerfil())) {
					perfil = relUsuarioPerfil.getId().getCatPerfiles();								
					break;
				}
			}
			return perfil;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al obtener perfil operador del usuario con id: " + usuario.getIdUsuario());
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.operadores.OperadorService#validarAtribucionesOperador(finanmadrid.persistencia.pojo.CatUsuarios, finanmadrid.persistencia.pojo.SqlSolicitantes, finanmadrid.constantes.SiafaConstantes.TipoPersona)
	 */
	@Override
	public void validarAtribucionesOperador(final CatUsuarios usuario, final SqlSolicitantes solicitante, final TipoPersona tipoPersona) throws FinanMadridException, ValidationException {
		try{
			DatosPerNiveles datosPerNiveles = usuarioManejador.getDatosPerNivelByUsuario(usuario);
			LimiteAutorizadoAnalista limiteAutorizadoAnalista = (LimiteAutorizadoAnalista) findById(datosPerNiveles.getIdDatosPerNivel(), LimiteAutorizadoAnalista.class);
			if (limiteAutorizadoAnalista != null){
				switch (tipoPersona) {
				case FISICA:
					if (limiteAutorizadoAnalista.getMonto() < solicitante.getCapitalEnRiesgo()) {
						throw new ValidationException("validacion.cambioEstatus.noAtribuciones.fisicas",usuario.getUsuario(),Parser.toFmtMoneda(solicitante.getCapitalEnRiesgo()));
					}
					break;
				case MORAL:
					if (limiteAutorizadoAnalista.getMontoPersonasMorales() < solicitante.getCapitalEnRiesgo()) {
						throw new ValidationException("validacion.cambioEstatus.noAtribuciones.morales",usuario.getUsuario(),Parser.toFmtMoneda(solicitante.getCapitalEnRiesgo()));
					}
					break;
				}
			}
			else {
				//CatPerfiles perfil = getPerfilOperador(usuario);
				boolean facultadAtribuciones = false;
				//Si el usuario es "Administrador"(es decir, Director General, Director de Crédito o Gerente de Crédito) se le indica que 
				//NO tiene atribuciones
				facultadAtribuciones = facultadesManejador.validaFacultades(usuario, facultad);
				//if (perfil != null && facultadAtribuciones == true){
				if (facultadAtribuciones == true){
					throw new ValidationException("validacion.cambioEstatus.administrador.noAtribuciones");
				}
				throw new ValidationException("validacion.cambioEstatus.usuario.noOperador");
			}
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al validar las atribuciones del operador. Reportar a soporte ténico.");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setUsuarioManejador(UsuarioService usuarioManejador) {
		this.usuarioManejador = usuarioManejador;
	}

	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}
	
}
