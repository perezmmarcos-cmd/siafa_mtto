package finanmadrid.dominio.autorizaciones.detalleSolicitud;



import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import javax.activation.DataHandler;
import javax.activation.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.criterion.Order;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AutorizacionesConstantes;
import finanmadrid.constantes.AutorizacionesConstantes.TipoCausasCancelacion;
import finanmadrid.constantes.AutorizacionesConstantes.TiposCausasRechazo;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.constantes.SiafaConstantes.NumeracionTipoPantalla;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.autorizaciones.operadores.OperadorService;
import finanmadrid.dominio.catalogos.ControlSesionesService;
import finanmadrid.dominio.login.UsuarioService;
import finanmadrid.dominio.operaciones.estadisticas.OperacionesEstadisticasService;
import finanmadrid.dominio.solicitud.ProspectoService;
import finanmadrid.dominio.solicitud.estadisticas.SolicitudesEstadisticasService;
import finanmadrid.dominio.tarifas.FacultadesService;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.operaciones.DatosClienteAprobadoSqlFilter;
import finanmadrid.persistencia.filters.solicitud.solicitantes.SolicitantesSqlFilter;
import finanmadrid.persistencia.pojo.BurosAutenticados;
import finanmadrid.persistencia.pojo.CatCausasCancelacion;
import finanmadrid.persistencia.pojo.CatCausasRechazo;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatFtCancelacion;
import finanmadrid.persistencia.pojo.FmatFtScoringTripartito;
import finanmadrid.persistencia.pojo.FmatfTBitacoraExpediente;
import finanmadrid.persistencia.pojo.FmatfTCalidadBitacora;
import finanmadrid.persistencia.pojo.FmatfTCatStatusCalidad;
import finanmadrid.persistencia.pojo.FmatfTParametrosScoring;
import finanmadrid.persistencia.pojo.FmatfTrechazos;
import finanmadrid.persistencia.pojo.FmatftCatMotivoExcepcion;
import finanmadrid.persistencia.pojo.FmatftCatPerfilExcepcion;
import finanmadrid.persistencia.pojo.FmatftCatTipoAprobacion;
import finanmadrid.persistencia.pojo.FmatftRegistroExcepciones;
import finanmadrid.persistencia.pojo.IdFmatftMotivosExcepciones;
import finanmadrid.persistencia.pojo.InfEconomicaMoral;
import finanmadrid.persistencia.pojo.NvoScoringOperacion;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.ScoringOperacion;
import finanmadrid.persistencia.pojo.SqlDatosClienteAprobado;
import finanmadrid.persistencia.pojo.SqlSolicitantes;
import finanmadrid.persistencia.pojo.VwClientesProspecto;
import finanmadrid.persistencia.pojo.VwMontoFinanciado;
import finanmadrid.persistencia.servicios.CatalogosService;
import finanmadrid.persistencia.servicios.FilterService;
import hildebrando.framework.util.CalcularRFC;
import hildebrando.framework.util.Fechas;
import hildebrando.framework.util.mail.SMTPEnvioAprobado;
/**
 * @author amarroqu
 * @version 1.0.0 28-06-2010
 */
@SuppressWarnings("unchecked")
public class CalificarManejador extends SiafaManejador implements CalificarService {
	private static final Log log = LogFactory.getLog(CalificarManejador.class);

	private CatalogosService catalogosService;
	private FilterService filterService;
	
	private ObservacionesService observacionesManejador;
	private UsuarioService usuarioManejador;
	private OperadorService operadorManejador;
	private OperacionesEstadisticasService operacionesEstadisticasManejador;
	private SolicitudesEstadisticasService solicitudesEstadisticasManejador;
	private static final String facultadOperador = "AUTORIZA_EDICION_OPERA";
	private FacultadesService facultadesManejador;
	private ControlSesionesService controlSesionesManejador;
	private ProspectoService prospectoManejador;
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.CalificarService#validarUsuarioCalificador(java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long, finanmadrid.persistencia.pojo.CatUsuarios)
	 */
	@Override
	public void validarUsuarioCalificador(Long idProsOper, TipoPersona tipoPersona, Long cveEstatusObjetivo, CatUsuarios usuario) throws FinanMadridException,ValidationException {
		try {
			CatUsuarios catUsuarios = (CatUsuarios) findUniqueByProperties(CatUsuarios.class, "usuario = ? ", usuario.getUsuario());
			if (catUsuarios == null) {
				throw new ValidationException("msg.noUser");
			}
			controlSesionesManejador.guardarPantallaPassword(catUsuarios.getIdUsuario(),NumeracionTipoPantalla.PANTALLA_CALIFICACION.getId());

			ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) findById(idProsOper, ProspectoOperaciones.class);
			usuario = usuarioManejador.autenticarUsuario(usuario.getUsuario(), usuario.getPassword());
			
			controlSesionesManejador.guardarPantallaPasswordLimpiar(usuario.getIdUsuario());

			if (!cveEstatusObjetivo.equals(EstatusOperacion.CANCELADO.getClave()) && !cveEstatusObjetivo.equals(EstatusOperacion.CONDICIONADA.getClave()) && !cveEstatusObjetivo.equals(EstatusOperacion.RECHAZADO.getClave()) && !cveEstatusObjetivo.equals(EstatusOperacion.RECONCIDERAR.getClave())){
				operadorManejador.validarAtribucionesOperador(usuario, obtenerSolicitanteConMayorCaptitalEnRiesgo(prospectoOperacion), tipoPersona);
			}
			CatPerfiles perfil = operadorManejador.getPerfilOperador(usuario);
			if (perfil == null){
				throw new ValidationException("error.validacion","El usuario "+usuario.getUsuario()+" no tiene facultades como operador de autorizaciones");
			}
			
			validarCambioDeEstatusPorPerfilAutorizaciones(operadorManejador.getPerfilOperador(usuario).getCvePerfil(), prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveEstatusObjetivo);
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al calificar la solicitud");
		}
	}
	
	@Override
	public List <FmatftRegistroExcepciones> validarExcepcionesExistentes(Long idProsOper) throws FinanMadridException,ValidationException {
		List <FmatftRegistroExcepciones> excepcionesList = new ArrayList<FmatftRegistroExcepciones>();
		
		try {
			excepcionesList = (List<FmatftRegistroExcepciones>) findByProperty("id.idProsOper", idProsOper, FmatftRegistroExcepciones.class);

		}  catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al calificar la solicitud");
		}
		return excepcionesList;
	}
	@Override
	public int validarMaxMotivos(Integer idPerfil) throws FinanMadridException,ValidationException {
		FmatftCatPerfilExcepcion perfilExepcion= new FmatftCatPerfilExcepcion();
			perfilExepcion = (FmatftCatPerfilExcepcion) findById(idPerfil, FmatftCatPerfilExcepcion.class);
			if(perfilExepcion==null)
				throw new ValidationException("error.validacion","el id de perfil seleccionado no existe ");
		return perfilExepcion.getNumMaxExcepciones().intValue();
	}
	@Override
	public void eliminarExcepcionesExistentes(Long idProsOper) throws FinanMadridException,ValidationException {
		System.out.println("Elimina excepcion de solicitud:" + idProsOper.toString());
		try {
			List <FmatftRegistroExcepciones> listaExcepciones = validarExcepcionesExistentes(idProsOper);
			for (FmatftRegistroExcepciones item:listaExcepciones){
				this.eliminar(item);
				System.out.println("ELimina excepcion:" + item.getId().getIdExcepcion());
			}

		}  catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al calificar la solicitud");
		}
	}	
	@Override
	public HashMap<String, Long> obtenerExcepciones(Long idProsOper) throws FinanMadridException,ValidationException {
		HashMap<String, Long> map = new HashMap<String,Long>() ;
		try {
			List <FmatftRegistroExcepciones> excepcionesList = validarExcepcionesExistentes(idProsOper);
			if(excepcionesList .size()>0){
				map.put("perfil", excepcionesList.get(0).getId().getIdPerfExcepcion()) ;
				for (FmatftRegistroExcepciones item:excepcionesList)
					map.put("motivo_"+item.getId().getIdExcepcion(), item.getId().getIdExcepcion()) ;
			}

		}  catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al recuperar excepciones");
		}
		return map;
	}	
	public ArrayList<String> obtenerDescExcepciones (Long idProsOper) throws FinanMadridException,ValidationException {
		ArrayList<String> motivosLista = new ArrayList<String>();
		
		HashMap<String, Long> mapa = this.obtenerExcepciones(idProsOper);
		Iterator it = mapa.keySet().iterator();
		String perfil= "";
		while(it.hasNext()){
		  String key =(String) it.next();
		  if(key.contains("motivo")){
			  FmatftCatMotivoExcepcion item = new FmatftCatMotivoExcepcion();
			  
				try {
					item = (FmatftCatMotivoExcepcion) findById(mapa.get(key).intValue(), FmatftCatMotivoExcepcion.class);
					if(item!=null)
						motivosLista.add(item.getDescripcion());
				}catch (Exception e) {
					e.printStackTrace();
					throw new FinanMadridException(e,"error.general","Error al recuperar excepciones");
				}
		  }
		  
		  if(key.contains("perfil")){
			  FmatftCatPerfilExcepcion item = new FmatftCatPerfilExcepcion();
			  try {
					item = (FmatftCatPerfilExcepcion) findById(mapa.get(key).intValue(), FmatftCatPerfilExcepcion.class);
					if(item!=null)
						perfil = item.getPerfilExcepcion();
				}catch (Exception e) {
					e.printStackTrace();
					throw new FinanMadridException(e,"error.general","Error al guardar la excepcion");
				}
		  }
//		  System.out.println("Clave: " + key + " -> Valor: " + mapa.get(key));
		}
		if(perfil!="")
			motivosLista.add(perfil);
		return motivosLista;
	}
	@Override
	public void guardarExcepcion(Long idProsOper, Long idUsuario,Long perfilSeleccionado, Long idExcepcion, Long clasificacion) throws FinanMadridException,ValidationException {
		FmatftRegistroExcepciones excepcion = new FmatftRegistroExcepciones();
		IdFmatftMotivosExcepciones id = new IdFmatftMotivosExcepciones();
		id.setIdExcepcion(idExcepcion);
		id.setIdPerfExcepcion(perfilSeleccionado);
		id.setIdProsOper(idProsOper);
		
		excepcion.setId(id);
		excepcion.setIdUsuario(idUsuario);
		excepcion.setIdClasificacion(clasificacion);
		try {
			this.guardar(excepcion);
		}catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al guardar la excepcion");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.CalificarService#guardarCalificacion(java.lang.Long, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, java.lang.Long, java.lang.Long, java.lang.String, finanmadrid.persistencia.pojo.CatUsuarios, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String)
	 */
	@Override
	public void guardarCalificacion(Long idProsOper, Long idPersona, TipoPersona tipoPersona, Long cveEstatusObjetivo, int[] cveCausaEstatus, String observacion, CatUsuarios usuario,String referenciasPersonales, String referenciasLaborales, String referenciasAval, String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral,String modoAprobacion) throws FinanMadridException,ValidationException {
		try {
			Long estatusActualPersistente = 0L;
			CatUsuarios catUsuarios =(CatUsuarios) findUniqueByProperty("usuario", usuario.getUsuario(), CatUsuarios.class);
			Long idUsuario = 0L;
			if(catUsuarios!=null){
				idUsuario = catUsuarios.getIdUsuario();
			}
			ProspectoOperaciones prospectoOperacion = (ProspectoOperaciones) findById(idProsOper, ProspectoOperaciones.class);
			if (cveEstatusObjetivo.equals(SiafaConstantes.statusOperacionAprobada) || cveEstatusObjetivo.equals(SiafaConstantes.statusOperacionRechazada)
					|| cveEstatusObjetivo.equals(SiafaConstantes.statusOperacionCondicionada)) {

				if (CalcularRFC.isRfcFisico(prospectoOperacion.getRfc())) {
					// Es persona física
					if (validarAutenticadoBuroCredito(idProsOper)) {

//						if (validarScoring(idProsOper)) {
							if (TipoPersona.FISICA.getId().equals(tipoPersona.getId())) {

								if (new Long(4L).equals(cveEstatusObjetivo) || new Long(5L).equals(cveEstatusObjetivo)) {
									if (!"".equals(observacion) && !"".equals(referenciasPersonales) && !"".equals(referenciasLaborales) && !"".equals(referenciasAval)
											&& !"".equals(referenciasEstudio)) {
										
										CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);
										if("ACTIVO".equals(catParametros.getValor())) {
											if(!"ACTIVO".equals(modoAprobacion)) {
												if(EstatusOperacion.APROBADO.getClave().equals(cveEstatusObjetivo)) {
													estatusActualPersistente = prospectoOperacion.getCatStatusOperacion().getCveStatus();
												}		
											}											
										}
										prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
										guardar(prospectoOperacion);
										if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
											actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
										}
										
										ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus,
												observacion, usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,modoAprobacion);
										Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
												SiafaConstantes.ACTIVO);
										observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
										
										if("ACTIVO".equals(catParametros.getValor())) {
											if(!"ACTIVO".equals(modoAprobacion)) {
												
												if(EstatusOperacion.APROBADO.getClave().equals(cveEstatusObjetivo)) {
													prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(estatusActualPersistente));
													guardar(prospectoOperacion);
													System.out.println("no se aprueba");
												}
												
												if(idProsOper != null){
													FmatfTCalidadBitacora fmatfTCalidadBitacora = (FmatfTCalidadBitacora) findUniqueByProperties(FmatfTCalidadBitacora.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
													if(fmatfTCalidadBitacora == null){
														FmatfTCalidadBitacora calidad =  new FmatfTCalidadBitacora();
														calidad.setFmatfTCatStatusCalidad(new FmatfTCatStatusCalidad(SiafaConstantes.CALIDAD_TODAS));
														calidad.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
														calidad.setCatUsuarios(new CatUsuarios(idUsuario));
														calidad.setFechaAnalisis(new Date());
														guardar(calidad);
													}else{
														if(fmatfTCalidadBitacora.getFmatfTCatStatusCalidad() != null){
															if(SiafaConstantes.CALIDAD_APROBADO.equals(fmatfTCalidadBitacora.getFmatfTCatStatusCalidad().getIdCatStatusCalidad()) || SiafaConstantes.CALIDAD_RECHAZADO.equals(fmatfTCalidadBitacora.getFmatfTCatStatusCalidad().getIdCatStatusCalidad())  ){
																fmatfTCalidadBitacora.setFmatfTCatStatusCalidad(new FmatfTCatStatusCalidad(SiafaConstantes.CALIDAD_TODAS));
																guardar(fmatfTCalidadBitacora);
															}
														}
														
													}								
												}							
											}
										}
//										VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
//										if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())){
//											List<ValorDatoBuro> valorDatoBuroList = (List<ValorDatoBuro>) findByProperties(ValorDatoBuro.class, "prospectoOperaciones.idProsOper = ?  ", idProsOper);
//											if(valorDatoBuroList.isEmpty()){
//												observacionOperaciones.setObservacion("CLIENTE SIN HISTORIAL CREDITICIO,  SE DEBE PRESENTAR  REPORTE DE VISITA OCULAR");
//												observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
//											}
//										}
										
										
										
										
									} else {
										throw new ValidationException("error.validacion", "Fisico, Para Calificar Ingresa información en todos los campos");
									}
								} else {
									prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
									guardar(prospectoOperacion);
									
									if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
										actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
									}
									
									ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus,
											observacion, usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"ACTIVO");
									Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
											SiafaConstantes.ACTIVO);
									observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
								}
							} else if (TipoPersona.MORAL.getId().equals(tipoPersona.getId())) {

								if (new Long(4L).equals(cveEstatusObjetivo) || new Long(5L).equals(cveEstatusObjetivo)) {
									if (!"".equals(observacion) && !"".equals(referenciasPersonales) && !"".equals(referenciasLaborales) && !"".equals(referenciasAval)
											&& !"".equals(referenciasEstudio) && !"".equals(resultadoBuroMoral) && !"".equals(resultadoTelefonicoMoral)) {
										prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
										guardar(prospectoOperacion);
										
										if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
											actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
										}
										
										ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus,
												observacion, usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"ACTIVO");
										Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
												SiafaConstantes.ACTIVO);
										observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
									} else {
										throw new ValidationException("error.validacion", "Moral, para Calificar Ingresa información en todos los campos");
									}
								} else {
									prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
									guardar(prospectoOperacion);
									
									if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
										actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
									}
									
									ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus,
											observacion, usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"ACTIVO");
									Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
											SiafaConstantes.ACTIVO);
									observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
								}

							}
//						} else {
//							throw new ValidationException("error.validacion", "No es posible calificar la solicitud, falta ejecutar Scoring");
//						}

					} else {
						throw new ValidationException("error.validacion", "No es posible calificar la solicitud, no tiene asignado un Buró de Crédito o falta ejecutar scoring");
					}

				} else {
					// Es persona moral

					if (TipoPersona.FISICA.getId().equals(tipoPersona.getId())) {

						if (new Long(4L).equals(cveEstatusObjetivo) || new Long(5L).equals(cveEstatusObjetivo)) {
							if (!"".equals(observacion) && !"".equals(referenciasPersonales) && !"".equals(referenciasLaborales) && !"".equals(referenciasAval) && !"".equals(referenciasEstudio)) {
								prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
								guardar(prospectoOperacion);
								
								if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
									actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
								}
								
								ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus,
										observacion, usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"ACTIVO");
								Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
										SiafaConstantes.ACTIVO);
								observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
							} else {
								throw new ValidationException("error.validacion", "No es posible calificar la solicitud, ingresa información en todos los campos");
							}
						} else {
							prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
							guardar(prospectoOperacion);
							
							if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
								actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
							}
							
							ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus, observacion,
									usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"ACTIVO");
							Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
									SiafaConstantes.ACTIVO);
							observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
						}

					} else if (TipoPersona.MORAL.getId().equals(tipoPersona.getId())) {

						if (new Long(4L).equals(cveEstatusObjetivo) || new Long(5L).equals(cveEstatusObjetivo)) {
							if (!"".equals(observacion) && !"".equals(referenciasPersonales) && !"".equals(referenciasLaborales) && !"".equals(referenciasAval) && !"".equals(referenciasEstudio)
									&& !"".equals(resultadoBuroMoral) && !"".equals(resultadoTelefonicoMoral)) {
								prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
								guardar(prospectoOperacion);
								
								if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
									actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
								}
								
								ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus,
										observacion, usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"ACTIVO");
								Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
										SiafaConstantes.ACTIVO);
								observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
							} else {
								throw new ValidationException("error.validacion", "No es posible calificar la solicitud, ingresa información en todos los campos");
							}
						}

					} else {
						prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
						guardar(prospectoOperacion);
						
						if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
							actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
						}
						
						ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus, observacion,
								usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"ACTIVO");
						Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
								SiafaConstantes.ACTIVO);
						observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
					}

				}

			} else {// si no es aprobada, condicionada o rechazada 
				if (TipoPersona.FISICA.getId().equals(tipoPersona.getId())) {

					if (new Long(4L).equals(cveEstatusObjetivo) || new Long(5L).equals(cveEstatusObjetivo)) {
						if (!"".equals(observacion) && !"".equals(referenciasPersonales) && !"".equals(referenciasLaborales) && !"".equals(referenciasAval) && !"".equals(referenciasEstudio)) {
							prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
							guardar(prospectoOperacion);
							
							if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
								actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
							}
							
							ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus, observacion,
									usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"");
							Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
									SiafaConstantes.ACTIVO);
							observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
						} else {
							throw new ValidationException("error.validacion", "No es posible calificar la solicitud, ingresa información en todos los campos");
						}
					} else {
						
						if (new Long(30L).equals(cveEstatusObjetivo))//estatus 30 pre aprobada
							if (!validarAutenticadoBuroCredito(idProsOper)) {
								throw new ValidationException("error.validacion", "No es posible calificar la solicitud, no tiene asignado un Buró de Crédito o falta ejecutar scoring");
							}
						prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
						guardar(prospectoOperacion);
						
						if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
							actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
						}
						
						ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus, observacion,
								usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"ACTIVO");
						Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
								SiafaConstantes.ACTIVO);
						observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
					}

				} else if (TipoPersona.MORAL.getId().equals(tipoPersona.getId())) {

					if (new Long(4L).equals(cveEstatusObjetivo) || new Long(5L).equals(cveEstatusObjetivo)) {
						if (!"".equals(observacion) && !"".equals(referenciasPersonales) && !"".equals(referenciasLaborales) && !"".equals(referenciasAval) && !"".equals(referenciasEstudio)
								&& !"".equals(resultadoBuroMoral) && !"".equals(resultadoTelefonicoMoral)) {
							prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
							guardar(prospectoOperacion);
							
							if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
								actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
							}
							
							ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus, observacion,
									usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"ACTIVO");
							Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
									SiafaConstantes.ACTIVO);
							observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
						} else {
							throw new ValidationException("error.validacion", "No es posible calificar la solicitud, ingresa información en todos los campos");
						}
					} else {
						prospectoOperacion.setCatStatusOperacion(new CatStatusOperacion(cveEstatusObjetivo));
						guardar(prospectoOperacion);
						
						if(EstatusOperacion.CANCELADO.getClave().equals(cveEstatusObjetivo)){
							actualizarBitacoraExpedienteCancelado(idProsOper, idUsuario);
						}
						
						ObservacionOperaciones observacionOperaciones = construirObservacionCalificacion(prospectoOperacion.getCatStatusOperacion().getCveStatus(), cveCausaEstatus, observacion,
								usuario, referenciasPersonales, referenciasLaborales, referenciasAval, referenciasEstudio, resultadoBuroMoral, resultadoTelefonicoMoral,idProsOper,"ACTIVO");
						Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, tipoPersona.getId(), null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),SiafaConstantes.ACTIVO);
						observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
					}

				}

			}
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e, "error.general", "Al calificar la solicitud");
		}
	}
	
	private void actualizarBitacoraExpedienteCancelado(Long idProsOper, Long idUsuario){
		try {
			FmatfTBitacoraExpediente fmatfTBitacoraExpediente = new FmatfTBitacoraExpediente();
			fmatfTBitacoraExpediente.setCatUsuarios(new CatUsuarios(idUsuario));
			fmatfTBitacoraExpediente.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
			fmatfTBitacoraExpediente.setFechaActualizacionUsuario(new Date());
			fmatfTBitacoraExpediente.setFechaActualizacionProceso(null);
			fmatfTBitacoraExpediente.setEstatus("N");
			fusionar(fmatfTBitacoraExpediente);
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	private  SqlSolicitantes obtenerSolicitanteConMayorCaptitalEnRiesgo(final ProspectoOperaciones prospectoOperacion) throws FinanMadridException{
		SolicitantesSqlFilter solicitantesSqlFilter = new SolicitantesSqlFilter(prospectoOperacion.getIdProsOper());
		List<SqlSolicitantes> solicitantesList = (List<SqlSolicitantes>) filterService.findBySqlFilter(solicitantesSqlFilter);
		SqlSolicitantes sqlSolicitanteRiesgoso = solicitantesList.get(0);
		solicitantesList.remove(0);
		sqlSolicitanteRiesgoso.setCapitalEnRiesgo(obtenerMontoEnRiesgo(prospectoOperacion, sqlSolicitanteRiesgoso));
		for (SqlSolicitantes sqlSolicitantes : solicitantesList) {
			sqlSolicitantes.setCapitalEnRiesgo(obtenerMontoEnRiesgo(prospectoOperacion, sqlSolicitantes));
			if (Double.compare(sqlSolicitantes.getCapitalEnRiesgo(),sqlSolicitanteRiesgoso.getCapitalEnRiesgo()) > 0){
				sqlSolicitanteRiesgoso = sqlSolicitantes;
			}
		}
		return sqlSolicitanteRiesgoso;
	}
	
	/**
	 * 
	 * @param idProsOper
	 * @return
	 * @throws FinanMadridException
	 */
	private Double obtenerMontoEnRiesgo(final ProspectoOperaciones prospectoOperacion, final SqlSolicitantes solicitante) throws FinanMadridException{
		try {
			Double montoEnRiesgo = 0.0;
			if (!EstatusOperacion.PRE_APROBADA.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus()) && !EstatusOperacion.APROBADO.getClave().equals(prospectoOperacion.getCatStatusOperacion().getCveStatus())){
				montoEnRiesgo = solicitudesEstadisticasManejador.consultarMontoFinanciado(UniqueOperation.sum(VwMontoFinanciado.MONTO), prospectoOperacion);
			}
			montoEnRiesgo += operacionesEstadisticasManejador.consultarCapitalExigible(solicitante); 
			montoEnRiesgo += operacionesEstadisticasManejador.consultarCapitalNoExigible(solicitante);
			montoEnRiesgo += solicitudesEstadisticasManejador.consultarMontoFinanciado(UniqueOperation.sum(VwMontoFinanciado.MONTO), solicitante, EstatusOperacion.APROBADO.getClave(), EstatusOperacion.IMPRESO.getClave(), EstatusOperacion.PRE_APROBADA.getClave());
			return montoEnRiesgo;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException(e,"error.general","Error al calcular el monto de riesgo de la solicitud.");
		}
	}
	
	/**
	 * Construye una observación al calificar la solicitud, reportando el usuario y el estatus en el que se dejó la solicitud. 
	 * 
	 * @param catStatusOperacion
	 * @param causaEstatus
	 * @param observacion
	 * @param usuario
	 * @return
	 */
	private ObservacionOperaciones construirObservacionCalificacion(final Long cveCatStatusOperacion, int[]causaEstatus
			, String observacion, final CatUsuarios usuario,String referenciasPersonales, String referenciasLaborales
			, String referenciasAval, String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral,Long idProsOper, String modoAprobacion) throws FinanMadridException{
		log.debug("Construyendo una observación según la naturaleza de la calificación...");
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			observacionOperaciones.setUsuario(usuario.getUsuario());
			CatStatusOperacion catStatusOperacion = (CatStatusOperacion) catalogosService.findUniqueFromCatalog(CatStatusOperacion.class, cveCatStatusOperacion);
			StringBuffer stringBuffer = new StringBuffer();
			stringBuffer.append("LA SOLICITUD SE CALIFICO COMO: ");
			
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AutorizacionesConstantes.SWITCH_APROBACION_CALIDAD_DATOS);
			if("ACTIVO".equals(catParametros.getValor())) {
				
				VwClientesProspecto vwClientesProspecto = (VwClientesProspecto) findUniqueByProperties(VwClientesProspecto.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
				if(TipoPersona.FISICA.getId().equals(vwClientesProspecto.getTp())) {
					if(EstatusOperacion.APROBADO.getClave().equals(catStatusOperacion.getCveStatus())) {
						
						if(!"ACTIVO".equals(modoAprobacion)) {
							stringBuffer.append("PARA_APROBACION_CD");
						}else {
							stringBuffer.append(catStatusOperacion.getDescripcion());
						}
					}else {
						stringBuffer.append(catStatusOperacion.getDescripcion());
					}
				}else {
					stringBuffer.append(catStatusOperacion.getDescripcion());
				}
			}else {
				stringBuffer.append(catStatusOperacion.getDescripcion());
			}
			
			String descripciones = "";
			
			if ( causaEstatus != null){
				if (EstatusOperacion.CANCELADO.getClave().equals(catStatusOperacion.getCveStatus())){
					
					Long idOrdenCliente = null;
					Long idPorTiempo = null;
					Long idOtraOperacion = null;
					Long idNoEntregoDocumentos = null;
					Long idDatosIncorrectos = null;
					
					CatCausasCancelacion catCausasCancelacion = null;
					for (int i = 0; i < causaEstatus.length; i++) {
						catCausasCancelacion = (CatCausasCancelacion) findUniqueByProperties(CatCausasCancelacion.class, "idCausaCancelacion = ? ", new Long(causaEstatus[i]));
						descripciones = descripciones + catCausasCancelacion.getDescripcion()+" / ";
						
						if(catCausasCancelacion != null) {
							if(catCausasCancelacion.getIdCausaCancelacion() != null) {
								if(TipoCausasCancelacion.ORDEN_DEL_CLIENTE.getClave().equals(catCausasCancelacion.getIdCausaCancelacion())) {
									idOrdenCliente = catCausasCancelacion.getIdCausaCancelacion();
								}
								if(TipoCausasCancelacion.POR_TIEMPO.getClave().equals(catCausasCancelacion.getIdCausaCancelacion())) {
									idPorTiempo = catCausasCancelacion.getIdCausaCancelacion();
								}
								if(TipoCausasCancelacion.POR_OTRA_OPERACION.getClave().equals(catCausasCancelacion.getIdCausaCancelacion())) {
									idOtraOperacion = catCausasCancelacion.getIdCausaCancelacion();
								}
								if(TipoCausasCancelacion.NO_ENTREGO_DOCUMENTOS.getClave().equals(catCausasCancelacion.getIdCausaCancelacion())) {
									idNoEntregoDocumentos = catCausasCancelacion.getIdCausaCancelacion();
								}
								if(TipoCausasCancelacion.DATOS_INCORRECTOS.getClave().equals(catCausasCancelacion.getIdCausaCancelacion())) {
									idDatosIncorrectos = catCausasCancelacion.getIdCausaCancelacion();
								}
							}
						}
					}
					
					stringBuffer.append(" / " + /* ((CatCausasCancelacion) findById(causaEstatus, CatCausasCancelacion.class)).getDescripcion()*/descripciones  );
				
					FmatFtCancelacion fmatFtCancelacion = (FmatFtCancelacion) findUniqueByProperties(FmatFtCancelacion.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
					
					if(fmatFtCancelacion != null) {
						
						//fmatFtCancelacion.getCatUsuarios().setIdUsuario(usuario.getIdUsuario());
						fmatFtCancelacion.setFecha(new Date());
						fmatFtCancelacion.getProspectoOperaciones().setIdProsOper(idProsOper);
						
						if(idOrdenCliente != null) {
							fmatFtCancelacion.setIdOrdenCliente(new CatCausasCancelacion(idOrdenCliente));
						}
						if(idPorTiempo != null) {
							fmatFtCancelacion.setIdPorTiempo(new CatCausasCancelacion(idPorTiempo));
						}
						if(idOtraOperacion != null) {
							fmatFtCancelacion.setIdOtraOperacion(new CatCausasCancelacion(idOtraOperacion));
						}
						if(idNoEntregoDocumentos != null) {
							fmatFtCancelacion.setIdNoEntregoDocumentos(new CatCausasCancelacion(idNoEntregoDocumentos));
						}
						if(idDatosIncorrectos != null) {
							fmatFtCancelacion.setIdDatosIncorrectos(new CatCausasCancelacion(idDatosIncorrectos));
						}
						guardar(fmatFtCancelacion);
					
					}else {
						
						FmatFtCancelacion fmatFtCancelacionNuevo = new FmatFtCancelacion();
						
						//fmatFtCancelacionNuevo.setCatUsuarios(new CatUsuarios(usuario.getIdUsuario()));
						fmatFtCancelacionNuevo.setFecha(new Date());
						fmatFtCancelacionNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						
						if(idOrdenCliente != null) {
							fmatFtCancelacionNuevo.setIdOrdenCliente(new CatCausasCancelacion(idOrdenCliente));
						}
						if(idPorTiempo != null) {
							fmatFtCancelacionNuevo.setIdPorTiempo(new CatCausasCancelacion(idPorTiempo));
						}
						if(idOtraOperacion != null) {
							fmatFtCancelacionNuevo.setIdOtraOperacion(new CatCausasCancelacion(idOtraOperacion));
						}
						if(idNoEntregoDocumentos != null) {
							fmatFtCancelacionNuevo.setIdNoEntregoDocumentos(new CatCausasCancelacion(idNoEntregoDocumentos));
						}
						if(idDatosIncorrectos != null) {
							fmatFtCancelacionNuevo.setIdDatosIncorrectos(new CatCausasCancelacion(idDatosIncorrectos));
						}
						guardar(fmatFtCancelacionNuevo);
					}
				
				}
				if (EstatusOperacion.RECHAZADO.getClave().equals(catStatusOperacion.getCveStatus())){
					
					CatCausasRechazo catCausasRechazo = null;
					int malHistorialCredito = 0;
					int documentacionIncongruente = 0;
					int fueraPoliticas = 0;
					int estudioNegativo = 0;
					int verificacionDatosNegativo = 0;
					int sinCapacidadPago = 0;
					int usoVehiculo = 0;
					int arraigoMenorPoliticas = 0;
					int excesoConsultas = 0;
					int altoPorcenUtilCuentasRevolventesAltoRiesgo = 0;
					int diferentesDomiciliosActividadesAltoRiesgo = 0;
					int multiplesCuentasDeRecienteAperturaAltoRiesgo = 0;
					
					for (int i = 0; i < causaEstatus.length; i++) {
						
						if(TiposCausasRechazo.MAL_HISTORIAL_DE_CREDITO.getClave() == causaEstatus[i]){
							malHistorialCredito = TiposCausasRechazo.MAL_HISTORIAL_DE_CREDITO.getClave();
						}
						if(TiposCausasRechazo.DOCUMENTACION_INCONGRUENTE.getClave() == causaEstatus[i]){
							documentacionIncongruente = TiposCausasRechazo.DOCUMENTACION_INCONGRUENTE.getClave();

						}
						if(TiposCausasRechazo.FUERA_DE_POLITICAS.getClave() == causaEstatus[i]){
							fueraPoliticas = TiposCausasRechazo.FUERA_DE_POLITICAS.getClave();

						}
						if(TiposCausasRechazo.ESTUDIO_NEGATIVO.getClave() == causaEstatus[i]){
							estudioNegativo = TiposCausasRechazo.ESTUDIO_NEGATIVO.getClave();

						}
						if(TiposCausasRechazo.VERIFICACION_DE_DATOS_NEGATIVO.getClave() == causaEstatus[i]){
							verificacionDatosNegativo = TiposCausasRechazo.VERIFICACION_DE_DATOS_NEGATIVO.getClave();

						}
						if(TiposCausasRechazo.SIN_CAPACIDAD_DE_PAGO.getClave() == causaEstatus[i]){
							sinCapacidadPago = TiposCausasRechazo.SIN_CAPACIDAD_DE_PAGO.getClave();

						}
						if(TiposCausasRechazo.USO_DE_VEHICULO.getClave() == causaEstatus[i]){
							usoVehiculo = TiposCausasRechazo.USO_DE_VEHICULO.getClave();

						}
						if(TiposCausasRechazo.ARRAIGO_MENOR_A_POLITICAS.getClave() == causaEstatus[i]){
							arraigoMenorPoliticas = TiposCausasRechazo.ARRAIGO_MENOR_A_POLITICAS.getClave();

						}
						if(TiposCausasRechazo.EXCESO_DE_CONSULTAS_ALTO_RIESGO.getClave() == causaEstatus[i]){
							excesoConsultas = TiposCausasRechazo.EXCESO_DE_CONSULTAS_ALTO_RIESGO.getClave();

						}
						if(TiposCausasRechazo.ALTO_PORCEN_DE_UTIL_EN_CUENTAS_REVOLVENTES_ALTO_RIESGO.getClave() == causaEstatus[i]){
							altoPorcenUtilCuentasRevolventesAltoRiesgo = TiposCausasRechazo.ALTO_PORCEN_DE_UTIL_EN_CUENTAS_REVOLVENTES_ALTO_RIESGO.getClave();

						}
						if(TiposCausasRechazo.DIFERENTES_DOMICILIOS_Y_ACTIVIDADES_EN_B_ALTO_RIESGO.getClave() == causaEstatus[i]){
							diferentesDomiciliosActividadesAltoRiesgo = TiposCausasRechazo.DIFERENTES_DOMICILIOS_Y_ACTIVIDADES_EN_B_ALTO_RIESGO.getClave();

						}
						if(TiposCausasRechazo.MULTIPLES_CUENTAS_DE_RECIENTE_APERTURA_ALTO_RIESGO.getClave() == causaEstatus[i]){
							multiplesCuentasDeRecienteAperturaAltoRiesgo = TiposCausasRechazo.MULTIPLES_CUENTAS_DE_RECIENTE_APERTURA_ALTO_RIESGO.getClave();

						}
						
						catCausasRechazo = (CatCausasRechazo) findUniqueByProperties(CatCausasRechazo.class, "idCausaRechazo = ? ", new Long(causaEstatus[i]));
						descripciones = descripciones + catCausasRechazo.getDescripcion()+" / ";
					}
					
					
					FmatfTrechazos fmatfTrechazos = (FmatfTrechazos) findUniqueByProperties(FmatfTrechazos.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
					if(fmatfTrechazos != null){
						
						if(malHistorialCredito == 1){
							fmatfTrechazos.setCatCausasRechazo1(new CatCausasRechazo(new Long(malHistorialCredito)));
						}
						if(documentacionIncongruente == 5){
							fmatfTrechazos.setCatCausasRechazo5(new CatCausasRechazo(new Long(documentacionIncongruente)));
						}
						if(fueraPoliticas == 6){
							fmatfTrechazos.setCatCausasRechazo6(new CatCausasRechazo(new Long(fueraPoliticas)));
						}
						if(estudioNegativo == 7){
							fmatfTrechazos.setCatCausasRechazo7(new CatCausasRechazo(new Long(estudioNegativo)));
						}
						if(verificacionDatosNegativo == 8){
							fmatfTrechazos.setCatCausasRechazo8(new CatCausasRechazo(new Long(verificacionDatosNegativo)));
						}
						if(sinCapacidadPago == 9){
							fmatfTrechazos.setCatCausasRechazo9(new CatCausasRechazo(new Long(sinCapacidadPago)));
						}
						if(usoVehiculo == 10){
							fmatfTrechazos.setCatCausasRechazo10(new CatCausasRechazo(new Long(usoVehiculo)));
						}
						if(arraigoMenorPoliticas == 11){
							fmatfTrechazos.setCatCausasRechazo11(new CatCausasRechazo(new Long(arraigoMenorPoliticas)));
						}
						if(excesoConsultas == 12){
							fmatfTrechazos.setCatCausasRechazo12(new CatCausasRechazo(new Long(excesoConsultas)));
						}
						if(altoPorcenUtilCuentasRevolventesAltoRiesgo == 13){
							fmatfTrechazos.setCatCausasRechazo13(new CatCausasRechazo(new Long(altoPorcenUtilCuentasRevolventesAltoRiesgo)));
						}
						if(diferentesDomiciliosActividadesAltoRiesgo == 14){
							fmatfTrechazos.setCatCausasRechazo14(new CatCausasRechazo(new Long(diferentesDomiciliosActividadesAltoRiesgo)));
						}
						if(multiplesCuentasDeRecienteAperturaAltoRiesgo == 15){
							fmatfTrechazos.setCatCausasRechazo15(new CatCausasRechazo(new Long(multiplesCuentasDeRecienteAperturaAltoRiesgo)));
						}
						
						fmatfTrechazos.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						fmatfTrechazos.setFecha(new Date());
						guardar(fmatfTrechazos);
						
					}else{
						FmatfTrechazos fmatfTrechazosActualiza = new FmatfTrechazos();
						
						if(malHistorialCredito == 1){
							fmatfTrechazosActualiza.setCatCausasRechazo1(new CatCausasRechazo(new Long(malHistorialCredito)));
						}
						if(documentacionIncongruente == 5){
							fmatfTrechazosActualiza.setCatCausasRechazo5(new CatCausasRechazo(new Long(documentacionIncongruente)));
						}
						if(fueraPoliticas == 6){
							fmatfTrechazosActualiza.setCatCausasRechazo6(new CatCausasRechazo(new Long(fueraPoliticas)));
						}
						if(estudioNegativo == 7){
							fmatfTrechazosActualiza.setCatCausasRechazo7(new CatCausasRechazo(new Long(estudioNegativo)));
						}
						if(verificacionDatosNegativo == 8){
							fmatfTrechazosActualiza.setCatCausasRechazo8(new CatCausasRechazo(new Long(verificacionDatosNegativo)));
						}
						if(sinCapacidadPago == 9){
							fmatfTrechazosActualiza.setCatCausasRechazo9(new CatCausasRechazo(new Long(sinCapacidadPago)));
						}
						if(usoVehiculo == 10){
							fmatfTrechazosActualiza.setCatCausasRechazo10(new CatCausasRechazo(new Long(usoVehiculo)));
						}
						if(arraigoMenorPoliticas == 11){
							fmatfTrechazosActualiza.setCatCausasRechazo11(new CatCausasRechazo(new Long(arraigoMenorPoliticas)));
						}
						if(excesoConsultas == 12){
							fmatfTrechazosActualiza.setCatCausasRechazo12(new CatCausasRechazo(new Long(excesoConsultas)));
						}
						if(altoPorcenUtilCuentasRevolventesAltoRiesgo == 13){
							fmatfTrechazosActualiza.setCatCausasRechazo13(new CatCausasRechazo(new Long(altoPorcenUtilCuentasRevolventesAltoRiesgo)));
						}
						if(diferentesDomiciliosActividadesAltoRiesgo == 14){
							fmatfTrechazosActualiza.setCatCausasRechazo14(new CatCausasRechazo(new Long(diferentesDomiciliosActividadesAltoRiesgo)));
						}
						if(multiplesCuentasDeRecienteAperturaAltoRiesgo == 15){
							fmatfTrechazosActualiza.setCatCausasRechazo15(new CatCausasRechazo(new Long(multiplesCuentasDeRecienteAperturaAltoRiesgo)));
						}

						fmatfTrechazosActualiza.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
						fmatfTrechazosActualiza.setFecha(new Date());
						guardar(fmatfTrechazosActualiza);
					}
					
					
					
					
					stringBuffer.append(" / " + /*((CatCausasRechazo) findById(causaEstatus, CatCausasRechazo.class)).getDescripcion()*/descripciones  );
				}
				
				
				
				
				
				
				
				
				
			}
			if (StringUtils.isNotEmpty(observacion)){
				stringBuffer.append(" / COMENTARIOS: " + observacion);
			}
			observacionOperaciones.setObservacion(stringBuffer.toString());
			observacionOperaciones.setReferenciasPersonales(referenciasPersonales);
			observacionOperaciones.setReferenciasLaborales(referenciasLaborales);
			observacionOperaciones.setReferenciasAval(referenciasAval);
			observacionOperaciones.setResultadoEstudioSocio(referenciasEstudio);
			observacionOperaciones.setResultadoBuroMoral(resultadoBuroMoral);
			observacionOperaciones.setResultadoTelefonicoMoral(resultadoTelefonicoMoral);
			
			return observacionOperaciones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al construir la observación de la calificación.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.CalificarService#obtenerEstatusValidoPorEstatus(finanmadrid.persistencia.pojo.CatStatusOperacion)
	 */
	@Override
	public List<CatStatusOperacion> obtenerEstatusValidoPorEstatus(final CatStatusOperacion catEstatusOperacion) throws FinanMadridException {
		try {
			
			Long estadosValidos[] = new Long[1];
			List<CatStatusOperacion> estatusList = new ArrayList<CatStatusOperacion>();
			CatStatusOperacion catStatusOperacion = new CatStatusOperacion();
			catStatusOperacion.setDescripcion("---- Seleccionar ---");
			estatusList.add(catStatusOperacion);		
			EstatusOperacion estatusOperacion= EstatusOperacion.getEstatusOperacionById(catEstatusOperacion.getCveStatus());
			switch (estatusOperacion) 
			{
				case INGRESADA:
					estadosValidos = new Long[6];
					estadosValidos[1] = EstatusOperacion.APROBADO.getClave();
					estadosValidos[2] = EstatusOperacion.PRE_APROBADA.getClave();
					estadosValidos[3] = EstatusOperacion.RECHAZADO.getClave();
					estadosValidos[4] = EstatusOperacion.CONDICIONADA.getClave();
					estadosValidos[5] = EstatusOperacion.RECONCIDERAR.getClave();
					break;
				case APROBADO:
					estadosValidos = new Long[4];
					estadosValidos[1] = EstatusOperacion.RECONCIDERAR.getClave();
					estadosValidos[2] = EstatusOperacion.CONDICIONADA.getClave();
					estadosValidos[3] = EstatusOperacion.RECHAZADO.getClave();
					break;
				case RECHAZADO:
					estadosValidos = new Long[3];
					estadosValidos[1] = EstatusOperacion.RECONCIDERAR.getClave();
					estadosValidos[2] = EstatusOperacion.CONDICIONADA.getClave();
					
					break;
				case RECONCIDERAR:
					estadosValidos = new Long[6];
					estadosValidos[1] = EstatusOperacion.APROBADO.getClave();
					estadosValidos[2] = EstatusOperacion.PRE_APROBADA.getClave();
					estadosValidos[3] = EstatusOperacion.RECHAZADO.getClave();
					estadosValidos[4] = EstatusOperacion.CONDICIONADA.getClave();
					
					break;		
				case CONDICIONADA:
					estadosValidos = new Long[3];
					estadosValidos[1] = EstatusOperacion.RECONCIDERAR.getClave();				
					estadosValidos[2] = EstatusOperacion.RECHAZADO.getClave();
	
					break;			
				case PRE_APROBADA:
					estadosValidos = new Long[5];
					estadosValidos[1] = EstatusOperacion.APROBADO.getClave();
					estadosValidos[2] = EstatusOperacion.RECHAZADO.getClave();
					estadosValidos[3] = EstatusOperacion.CONDICIONADA.getClave();
					estadosValidos[4] = EstatusOperacion.RECONCIDERAR.getClave();
					break;			
				case IMPRESO:
					estadosValidos = new Long[1];
					break;
			default:
				break;
			}
			estadosValidos[0] = EstatusOperacion.CANCELADO.getClave();
			
			return (List<CatStatusOperacion>) catalogosService.findCatalog(CatStatusOperacion.class,Order.asc("descripcion"), true, "cveStatus", estadosValidos);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al validar calificacion solicitud");
		}
	}
	@Override
	public List<FmatftCatPerfilExcepcion> obtenerCatalogoPerfiles() throws FinanMadridException {
		try {
			
			List<FmatftCatPerfilExcepcion> perfilesList = new ArrayList<FmatftCatPerfilExcepcion>();
			FmatftCatPerfilExcepcion perfil= new FmatftCatPerfilExcepcion();
			perfil.setPerfilExcepcion("---- Seleccionar ---");
			perfil.setIdPerfExcepcion(0);
			perfilesList.add(perfil);
			
			
			perfilesList.addAll((List<FmatftCatPerfilExcepcion>) catalogosService.findCatalog(FmatftCatPerfilExcepcion.class));
				
			return perfilesList ;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al validar calificacion solicitud");
		}
	}
	
	@Override
	public List<FmatftCatMotivoExcepcion> obtenerCatalogoMotivos(int tipoPersona) throws FinanMadridException {
		try {
			Integer arrTipoPersona[] = new Integer[1];
			arrTipoPersona[0] = new Integer(1);
			
			List<FmatftCatMotivoExcepcion> perfilesList = new ArrayList<FmatftCatMotivoExcepcion>();
			
			if(tipoPersona ==1)
				perfilesList.addAll((List<FmatftCatMotivoExcepcion>) catalogosService.findCatalog(FmatftCatMotivoExcepcion.class, Order.asc("descripcion"), true, "aplicaPF", arrTipoPersona));
			else
				perfilesList.addAll((List<FmatftCatMotivoExcepcion>) catalogosService.findCatalog(FmatftCatMotivoExcepcion.class, Order.asc("descripcion"), true, "aplicaPM", arrTipoPersona));
			return perfilesList ;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error al validar calificacion solicitud");
		}
	}
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.CalificarService#validarCambioDeEstatusPorPerfilAutorizaciones(java.lang.Long, java.lang.Long, java.lang.Long)
	 */
	@Override
	public void validarCambioDeEstatusPorPerfilAutorizaciones(final Long  cvePerfil, final Long cveEstatusActual,final Long cveEstatusObjetivo) throws FinanMadridException, ValidationException {
		try {
			EstatusOperacion estatusActual= EstatusOperacion.getEstatusOperacionById(cveEstatusActual);
			EstatusOperacion estatusObjetivo = EstatusOperacion.getEstatusOperacionById(cveEstatusObjetivo);
			//valida si el perfil tiene facultades de operador
			if(facultadesManejador.validaFacultades(cvePerfil , facultadOperador) && estatusActual != null && estatusObjetivo != null) {
				
//				if (!AutorizacionesConstantes.MATRIZ_ESTATUS_PERFIL[SingleCatParametros.getInstance().obtieneIndice(cvePerfil)][estatusActual.getIndexValidacion()][estatusObjetivo.getIndexValidacion()]){
				if (!AutorizacionesConstantes.MATRIZ_ESTATUS_PERFIL[CalificarIndicePerfil.obtieneIndice(cvePerfil)][estatusActual.getIndexValidacion()][estatusObjetivo.getIndexValidacion()]){
					CatPerfiles perfil =(CatPerfiles) findUniqueByProperty("cvePerfil", cvePerfil, CatPerfiles.class);
					throw new ValidationException("error.validacion", "Un "+perfil.getDescripcion()+" NO puede cambiar una solicitud "+estatusActual.name()+" a "+estatusObjetivo.name());
				}
				
			}
		} catch (ValidationException e) {
			throw e;		
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			log.error("Error al calificar la solicitud", e);
			throw new FinanMadridException(e,"error.general","Error al calificar la solicitud");
		}
	}

	/**
	 * @author mchavez
	 * @version 1.0.0 03-03-2015
	 */
	@Override
	public boolean validarAutenticadoBuroCredito(Long idProsOper) throws FinanMadridException, ValidationException {
		//Prospecto prospecto = new Prospecto();
		//prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.catRoles.idRol = ? and id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ?",  Rol.TITULAR.getIdLong(), idProsOper, TipoAccesorio.BUROS_AUTENTICADOS.getIdLong(), SiafaConstantes.ACTIVO);
		Long idAutenticacion = 0L;
		NvoScoringOperacion scoringOperacion =null;
		List<Prospecto> prospectolist = (List<Prospecto>) findByProperties(Prospecto.class, " id.catRoles.idRol = ? and id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? order by id.idAccesorio desc ",  Rol.TITULAR.getIdLong(), idProsOper, TipoAccesorio.BUROS_AUTENTICADOS.getIdLong(), SiafaConstantes.ACTIVO);
		
		scoringOperacion = (NvoScoringOperacion) findUniqueByProperty("prospectoOperaciones.idProsOper", idProsOper, NvoScoringOperacion.class);
		
		for (Prospecto element : prospectolist) {
			idAutenticacion = element.getId().getIdAccesorio();
			break;
		}
		
		if(!new Long(0).equals(idAutenticacion)){
			BurosAutenticados burosAutenticados = new BurosAutenticados();
			burosAutenticados = (BurosAutenticados)findById(idAutenticacion, BurosAutenticados.class);
			if(burosAutenticados.getCatEstatusAutenticacion().getIdEstatusAutenticacion().equals(1L)){
				if (scoringOperacion != null) 
					return true;
				else
					return false;
			}else{
				return false;
			}
		}else{
			return false;
		}
		
	}

	/**
	 * @author mchavez
	 * @version 1.0.0 03-03-2015
	 */
	@Override
	public boolean validarScoring(Long idProsOper) throws FinanMadridException, ValidationException {
		//Prospecto prospecto = new Prospecto();
		//prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, " id.catRoles.idRol = ? and id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ?",  Rol.TITULAR.getIdLong(), idProsOper, TipoAccesorio.BUROS_AUTENTICADOS.getIdLong(), SiafaConstantes.ACTIVO);
		
		Long idAutenticacion = 0L;
		List<Prospecto> prospectolist = (List<Prospecto>) findByProperties(Prospecto.class, " id.catRoles.idRol = ? and id.prospectoOperaciones.idProsOper = ? and id.catAccesorios.tipoAccesorio = ? and statusActivo = ? order by id.idAccesorio desc ",  Rol.TITULAR.getIdLong(), idProsOper, TipoAccesorio.BUROS_AUTENTICADOS.getIdLong(), SiafaConstantes.ACTIVO);
		for (Prospecto element : prospectolist) {
			idAutenticacion = element.getId().getIdAccesorio();
			break;
		}
		
		
		if(idAutenticacion != null){
			
			ScoringOperacion so = new ScoringOperacion();
			so = (ScoringOperacion)findUniqueByProperties(ScoringOperacion.class, "prospectoOperaciones.idProsOper = ?", idProsOper);
			if(so != null){
				return true;
			}else{
				return false;
			}
		}else{
			return false;
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.fisicas.InformacionEconomicaService#consultarInfomacionEconomicaMoral(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long, java.lang.Long)
	 */
	@Override
	public InfEconomicaMoral consultarInfomacionEconomicaMoral(final ProspectoOperaciones prospectoOperacion, final Long idPersona, final Long idRol) throws FinanMadridException {
		log.debug("Consultando información económica de la persona moral "+idPersona+ " en la solicitud " + prospectoOperacion.getIdProsOper());
		
		try {
			InfEconomicaMoral infEconomicaMoral = new InfEconomicaMoral();
			Prospecto prospecto = new Prospecto(prospectoOperacion, idPersona, TipoPersona.MORAL.getId(), null, TipoAccesorio.INFORMACION_ECONOMICA_MORAL.getIdLong(), idRol, AperturaConstantes.ACTIVO);
			prospecto = (Prospecto) prospectoManejador.findUniqueByEntity(prospecto);
			if (prospecto != null){
				infEconomicaMoral = (InfEconomicaMoral) findById(prospecto.getId().getIdAccesorio(), InfEconomicaMoral.class);
			}
			return infEconomicaMoral;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar información económica de la persona moral "+idPersona+ " en la solicitud " + prospectoOperacion.getIdProsOper());
		}
	}
	public String generaAtributoColorCP( Double capacidadPago){
		FmatfTParametrosScoring parametrosScoring = this.obtenerParametrosScoring();
		capacidadPago = 		Math.floor(capacidadPago * 100) / 100;
		
		if(capacidadPago.floatValue() < parametrosScoring.getCapacidadPago()){
			 return "color:red";
		}else if(capacidadPago.floatValue() ==parametrosScoring.getCapacidadPago() ){
			return "color:yellow";
		}else if(capacidadPago.floatValue() >parametrosScoring.getCapacidadPago() ){
			return "color:green";
		}else return "";
	}
	private FmatfTParametrosScoring obtenerParametrosScoring(){
		FmatfTParametrosScoring parametros = (FmatfTParametrosScoring) findById(2L, FmatfTParametrosScoring.class);
		FmatfTParametrosScoring resultado  = new FmatfTParametrosScoring();
		
		resultado.setCapacidadPago(parametros.getCapacidadPago());
		resultado.setIngresosMinimos(parametros.getIngresosMinimos());
		resultado.setMontoCredCtasPre(parametros.getMontoCredCtasPre());
		resultado.setPctMinAmex(parametros.getPctMinAmex()/100);
		resultado.setPctMinHipotecario(parametros.getPctMinHipotecario()/100);
		resultado.setPctMinPagosFijos(parametros.getPctMinPagosFijos()/100);
		resultado.setPctMinRevolvente(parametros.getPctMinRevolvente()/100);
		resultado.setPctNumCuentasRech(parametros.getPctNumCuentasRech()/100);
		resultado.setPctRiesgoVivoRech(parametros.getPctRiesgoVivoRech()/100);
		return resultado;
	}
	
	public void enviarCorreoContrato( Long idProsOper, String usuario) throws FinanMadridException{
		SMTPEnvioAprobado smtp = new SMTPEnvioAprobado();
		String patron = "###,###,###.##";
		DecimalFormat decFormat= new DecimalFormat(patron);

		String []ccp = null;
		String lUsuario = ("".equals(usuario)?"  ":usuario);
		if(lUsuario==null) usuario="  ";
		DataSource ds = null;
		DataHandler dh = new DataHandler(ds);
//		FmatfTBitacoraNotificaCliente bitacoraEnvio= new FmatfTBitacoraNotificaCliente();
		SqlDatosClienteAprobado datosMail= consultarDatosCliente(idProsOper);
		
		datosMail.setFechaEntrada(Fechas.strFormateaFecha(new Date(), "dd/MM/yyyy", false));
		
		try {
			String names[];
			DataHandler datos[];
			datos=new DataHandler [1];
			datos[0]=dh;
			names=new String [1];
			names[0]="";
			
			Object parametros[]={
				datosMail.getNombreCliente(),
				datosMail.getFechaEntrada(),
				datosMail.getPlazo().toString(),
				decFormat.format(datosMail.getMontoFinanciado())
			};
			
			if(datosMail.getCorreoAsesor()!=null&& !"".equals(datosMail.getCorreoAsesor())) {
				if(datosMail.getCorreoOfi()!=null && !"".equals(datosMail.getCorreoOfi() )) {
					ccp = new String[2];
					
					ccp[0] = datosMail.getCorreoAsesor();
					ccp[1] = datosMail.getCorreoOfi();	
				}else {
					ccp = new String[1];
					ccp[0] = datosMail.getCorreoAsesor();	
					System.out.println("No se encontro correo de oficina");
				}
			}else {
				if(datosMail.getCorreoOfi()!=null && !"".equals(datosMail.getCorreoOfi() )) {
					ccp = new String[1];
					ccp[0] = datosMail.getCorreoOfi();	
					System.out.println("No se encontro correo de asesor");
				}else {
					ccp=null;
				}
			}
			
			smtp.send("Aprobación de Solicitud de Credito", datosMail.getCorreoCte() , ccp, null, parametros,false, names, datos);
			System.out.println("Correo de notificacion al cliente enviado");
			
			
//			if(datosMail.getCorreoCte()!=null && !"".equals(datosMail.getCorreoCte())){
//				if(datosMail.getCorreoOfi()!=null && !"".equals(datosMail.getCorreoOfi() )) {
					
//				}else {
//					System.out.println("Correo de notificacion al cliente no enviado, no se cuenta con direccion de email de oficina");
//				}
//				bitacoraEnvio.setidProsOper(datosMail.getidProsOper());
//				bitacoraEnvio.setUsuario(lUsuario);
//				bitacoraEnvio.setFechaEnvio(new Date());
//				bitacoraEnvio.setDescripcionEnvio("CORREO ENVIADO TESORERIA");
//				bitacoraEnvio.setEstatus("ENVIADO");
//				guardar(bitacoraEnvio);
//			}else{
//				bitacoraEnvio.setidProsOper(datosMail.getidProsOper());
//				bitacoraEnvio.setUsuario(lUsuario);
//				bitacoraEnvio.setFechaEnvio(new Date());
//				bitacoraEnvio.setDescripcionEnvio("Correo de aviso de activacion no se pudo enviar");
//				bitacoraEnvio.setEstatus("NOENVIADO");
//				guardar(bitacoraEnvio);
//				System.out.println("Correo de notificacion al cliente no enviado, no se cuenta con direccion de email");
//			}
//			
		} catch (Exception e) {
//			bitacoraEnvio.setidProsOper(datosMail.getidProsOper());
//			bitacoraEnvio.setUsuario(lUsuario);
//			bitacoraEnvio.setFechaEnvio(new Date());
//			bitacoraEnvio.setDescripcionEnvio("Correo de aviso de activacion no se pudo enviar");
//			bitacoraEnvio.setEstatus("NOENVIADO");
//			guardar(bitacoraEnvio);
			e.printStackTrace();
		}
	}
	public SqlDatosClienteAprobado consultarDatosCliente(Long idProsOper) throws FinanMadridException {
		log.debug("Consultando contratos con información basica del cliente...");
		try {
			SqlFilter filter = new DatosClienteAprobadoSqlFilter(idProsOper);
			filter.setUniqueOperation(UniqueOperation.single());
			SqlDatosClienteAprobado operacionCliente = (SqlDatosClienteAprobado) filterService.getUniqueResultBySqlFilter(filter);
			return operacionCliente;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Al consultar contrato con información basica del cliente.");
		}
	}
	
	public void guardarTipoAprobacion(final Long idProsOper, final Long tipoAprobacion) throws FinanMadridException {
		log.debug("guardarTipoAprobacion");
		try {
			FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			fmatFtScoringTripartito.setFmatftCatTipoAprobacion(new FmatftCatTipoAprobacion(tipoAprobacion));
			guardar(fmatFtScoringTripartito);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error guardarTipoAprobacion");
		}
	}
	
	public void eliminarTipoAprobacion(final Long idProsOper) throws FinanMadridException {
		log.debug("guardarTipoAprobacion");
		try {
			FmatFtScoringTripartito fmatFtScoringTripartito = (FmatFtScoringTripartito) findUniqueByProperties(FmatFtScoringTripartito.class, "prospectoOperaciones.idProsOper = ? ", idProsOper);
			fmatFtScoringTripartito.setFmatftCatTipoAprobacion(null);
			guardar(fmatFtScoringTripartito);
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error guardarTipoAprobacion");
		}
	}
			
	public int contarSolicitudes(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException {
		return solicitudesEstadisticasManejador.contarSolicitudes(prescriptor, incluye,  estatusOperacionId);
//				contarSolicitudes(prescriptor, false,EstatusOperacion.PARCIAL.getClave());
	}
	public Double consultarMontoFinanciado(final UniqueOperation operacion, final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException {
		return solicitudesEstadisticasManejador.consultarMontoFinanciado(UniqueOperation.sum(VwMontoFinanciado.MONTO), prescriptor, false, EstatusOperacion.PARCIAL.getClave());
	}
	
	public int contarOperaciones(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException{
		return operacionesEstadisticasManejador.contarOperaciones(prescriptor,incluye, estatusOperacionId);
	}
	public double consultarSaldoInsoluto(final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException {
		return operacionesEstadisticasManejador.consultarSaldoInsoluto(prescriptor,incluye, estatusOperacionId);	
	}
	
	public Number consultarImpagados(final UniqueOperation operacion, final DatosPerNiveles prescriptor, final boolean incluye, final Long... estatusOperacionId) throws FinanMadridException {
		return operacionesEstadisticasManejador.consultarImpagados(operacion, prescriptor,incluye, estatusOperacionId);
	}
	
	
	public void setObservacionesManejador(ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

	public void setUsuarioManejador(UsuarioService usuarioManejador) {
		this.usuarioManejador = usuarioManejador;
	}

	public void setOperadorManejador(OperadorService operadorManejador) {
		this.operadorManejador = operadorManejador;
	}

	public void setCatalogosService(CatalogosService catalogosService) {
		this.catalogosService = catalogosService;
	}

	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	public void setOperacionesEstadisticasManejador(OperacionesEstadisticasService operacionesEstadisticasManejador) {
		this.operacionesEstadisticasManejador = operacionesEstadisticasManejador;
	}

	public void setSolicitudesEstadisticasManejador(SolicitudesEstadisticasService solicitudesEstadisticasManejador) {
		this.solicitudesEstadisticasManejador = solicitudesEstadisticasManejador;
	}
	public void setFacultadesManejador(FacultadesService facultadesManejador) {
		this.facultadesManejador = facultadesManejador;
	}
	
	public void setControlSesionesManejador(
			ControlSesionesService controlSesionesManejador) {
		this.controlSesionesManejador = controlSesionesManejador;
	}

	public void setProspectoManejador(ProspectoService prospectoManejador) {
		this.prospectoManejador = prospectoManejador;
	}

	

}
