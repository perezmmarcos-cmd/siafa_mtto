package finanmadrid.dominio.apertura;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.AperturaConstantes.TipoPolizaCotizador;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacion;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService;
import finanmadrid.dominio.seguros.ConstantesSeguros.TipoBroker;
import finanmadrid.dominio.servicios.EmisionWsManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.pojo.CatAccesorios;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatPersonas;
import finanmadrid.persistencia.pojo.CatRoles;
import finanmadrid.persistencia.pojo.CatStatusOperacion;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.FmatFtRelEspejo;
import finanmadrid.persistencia.pojo.FmatFtRelReestructurados;
import finanmadrid.persistencia.pojo.FmatfTCatStatusFormatopago;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalle;
import finanmadrid.persistencia.pojo.FmatfTContingenciaDetalleId;
import finanmadrid.persistencia.pojo.FmatfTContingencias;
import finanmadrid.persistencia.pojo.FmatfTTipoFinanciamiento;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoBroker;
import finanmadrid.persistencia.pojo.seguros.FmatfTCatTipoPoliza;

public class RestructurarImpresoManejador extends SiafaManejador implements RestructurarImpresoService{
	private EmisionWsManejador emisionWsManejador;
	private ObservacionesService observacionesManejador;

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#consultarProspectoCobranza(java.lang.Long, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List<Prospecto> consultarProspectoReestructura(Long idProsOper, Long solicitudNueva)throws FinanMadridException{
		try {
			List<Prospecto> prospectolist = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? ",idProsOper);
			for (Prospecto element : prospectolist) {
				element.getId().getProspectoOperaciones().setIdProsOper(solicitudNueva);
				if(TipoAccesorio.BUROS_AUTENTICADOS.getIdLong().equals(element.getId().getCatAccesorios().getTipoAccesorio())){
					element.setStatusActivo("N");
				}
				if(TipoAccesorio.PROSPECTO_FISICO.getIdLong().equals(element.getId().getCatAccesorios().getTipoAccesorio()) &&
						Rol.AVAL.getIdLong().equals(element.getId().getCatRoles().getIdRol())){
					element.setStatusActivo("N");
				}
			}
			
			return prospectolist;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarProspecto.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#consultarProspecto(java.lang.Long, java.lang.Long)
	 */
	@SuppressWarnings("unchecked")
	public List<Prospecto> consultarProspecto(Long idProsOper, Long solicitudNueva)throws FinanMadridException{
		try {
			List<Prospecto> prospectolist = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? ",idProsOper);
			for (Prospecto element : prospectolist) {
				element.getId().getProspectoOperaciones().setIdProsOper(solicitudNueva);
				if(TipoAccesorio.COTIZACION.getIdLong().equals(element.getId().getCatAccesorios().getTipoAccesorio()) ||
						TipoAccesorio.VEHICULO.getIdLong().equals(element.getId().getCatAccesorios().getTipoAccesorio()) ||
							TipoAccesorio.BUROS_AUTENTICADOS.getIdLong().equals(element.getId().getCatAccesorios().getTipoAccesorio()) ){
					element.setStatusActivo("N");
				}
				
			}
			
			return prospectolist;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarProspecto.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#consultarProspectoOperaciones(java.lang.Long, java.lang.Long)
	 */
	public ProspectoOperaciones consultarProspectoOperaciones(Long idProsOper, Long solicitudNueva)throws FinanMadridException{
		try {
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",idProsOper);
			prospectoOperaciones.setIdProsOper(solicitudNueva);
			prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.PARCIAL.getClave()));
			return prospectoOperaciones;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarProspectoOperaciones.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#guardarSolicitudProspectoOperaciones(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long)
	 */
	public void guardarSolicitudProspectoOperaciones(ProspectoOperaciones prospectoOperaciones, Long nuevaSolicitud)throws FinanMadridException{
		try {	
			ProspectoOperaciones prospectoOperacionesNuevo = new ProspectoOperaciones();
			prospectoOperacionesNuevo.setIdProsOper(nuevaSolicitud);
			prospectoOperacionesNuevo.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.PARCIAL.getClave()));
			prospectoOperacionesNuevo.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_ANALISTACREDITO));
			prospectoOperacionesNuevo.setRfc(prospectoOperaciones.getRfc());
			prospectoOperacionesNuevo.setFechaEntrada(new Date());
			prospectoOperacionesNuevo.setDatosPerNiveles(new DatosPerNiveles(prospectoOperaciones.getDatosPerNiveles().getIdDatosPerNivel()));
			prospectoOperacionesNuevo.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker()));
			guardar(prospectoOperacionesNuevo);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarSolicitudProspectoOperaciones.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#guardarSolicitudProspectoOperacionesReestructura(finanmadrid.persistencia.pojo.ProspectoOperaciones, java.lang.Long)
	 */
	public void guardarSolicitudProspectoOperacionesReestructura(ProspectoOperaciones prospectoOperaciones, Long nuevaSolicitud)throws FinanMadridException{
		try {	
			ProspectoOperaciones prospectoOperacionesNuevo = new ProspectoOperaciones();
			prospectoOperacionesNuevo.setIdProsOper(nuevaSolicitud);
			prospectoOperacionesNuevo.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.INGRESADA.getClave()));
			prospectoOperacionesNuevo.setFmatfTCatStatusFormatopago(new FmatfTCatStatusFormatopago(SiafaConstantes.ESTATUS_ANALISTACREDITO));
			prospectoOperacionesNuevo.setRfc(prospectoOperaciones.getRfc());
			prospectoOperacionesNuevo.setFechaEntrada(new Date());
			prospectoOperacionesNuevo.setDatosPerNiveles(new DatosPerNiveles(prospectoOperaciones.getDatosPerNiveles().getIdDatosPerNivel()));
			//prospectoOperacionesNuevo.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(SiafaConstantes.CUATRO_LONG));
	
			if(prospectoOperaciones.getFmatfTTipoFinanciamiento() != null){
				if(prospectoOperaciones.getFmatfTTipoFinanciamiento().getIdTipoFinanciamiento() != null){
					prospectoOperacionesNuevo.setFmatfTTipoFinanciamiento(new FmatfTTipoFinanciamiento(prospectoOperaciones.getFmatfTTipoFinanciamiento().getIdTipoFinanciamiento()));
				}
			}
			if(prospectoOperaciones.getSeguroGratis() != null){
				prospectoOperacionesNuevo.setSeguroGratis(prospectoOperaciones.getSeguroGratis());
			}
			if(prospectoOperaciones.getFmatfTCatTipoBroker()!=null){
				if(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker()!=null){
					prospectoOperacionesNuevo.setFmatfTCatTipoBroker(new FmatfTCatTipoBroker(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker()));
				}
			}
			if(TipoPolizaCotizador.ANUAL_NIVELADO.getId().equals(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza())){
				prospectoOperacionesNuevo.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(TipoPolizaCotizador.ANUAL.getId()));
			}else {
				if(prospectoOperaciones.getFmatfTCatTipoPoliza()!=null){
					if(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza()!=null){
						prospectoOperacionesNuevo.setFmatfTCatTipoPoliza(new FmatfTCatTipoPoliza(prospectoOperaciones.getFmatfTCatTipoPoliza().getIdTipoPoliza()));
					}
				}

			}

			
			
			guardar(prospectoOperacionesNuevo);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarSolicitudProspectoOperaciones.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#guardarSolicitudProspecto(java.util.List)
	 */
	public void guardarSolicitudProspecto(List<Prospecto> prospectoList)throws FinanMadridException{
		try {
			List<Prospecto> ProspectoNuevoList = new ArrayList<Prospecto>();
			for (Prospecto element : prospectoList) {
				Prospecto prospectoNuevo = new Prospecto();
				
				prospectoNuevo.setId(new ProspectoId());
				prospectoNuevo.getId().setCatAccesorios(new CatAccesorios(element.getId().getCatAccesorios().getTipoAccesorio())); 
				
				prospectoNuevo.getId().setCatPersonas(new CatPersonas(element.getId().getCatPersonas().getTipoPersona()));
				
				prospectoNuevo.getId().setCatRoles(new CatRoles(element.getId().getCatRoles().getIdRol())); 
				
				prospectoNuevo.getId().setIdAccesorio(element.getId().getIdAccesorio());
				
				prospectoNuevo.getId().setIdPersona(element.getId().getIdPersona());
				
				prospectoNuevo.getId().setProspectoOperaciones(new ProspectoOperaciones(element.getId().getProspectoOperaciones().getIdProsOper())); 
				
				prospectoNuevo.setStatusActivo(element.getStatusActivo());
				ProspectoNuevoList.add(prospectoNuevo);
			}
			
			for (Prospecto element : ProspectoNuevoList) {
				guardar(element);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarSolicitud.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#guardarSolicitudProspectoReestructura(java.util.List, java.lang.Long)
	 */
	public List<Prospecto> guardarSolicitudProspectoReestructura(List<Prospecto> prospectoList,Long idCotizacion, String usuario, ProspectoOperaciones prspectoOperaciones, Long idPersona, Long tipoPersona)throws FinanMadridException{
		try {
			List<Prospecto> ProspectoNuevoList = new ArrayList<Prospecto>();
			for (Prospecto element : prospectoList) {
				Prospecto prospectoNuevo = new Prospecto();
				
				prospectoNuevo.setId(new ProspectoId());
				prospectoNuevo.getId().setCatAccesorios(new CatAccesorios(element.getId().getCatAccesorios().getTipoAccesorio())); 
				
				prospectoNuevo.getId().setCatPersonas(new CatPersonas(element.getId().getCatPersonas().getTipoPersona()));
				
				prospectoNuevo.getId().setCatRoles(new CatRoles(element.getId().getCatRoles().getIdRol())); 
				
				prospectoNuevo.getId().setIdAccesorio(element.getId().getIdAccesorio());
				
				prospectoNuevo.getId().setIdPersona(element.getId().getIdPersona());
				
				prospectoNuevo.getId().setProspectoOperaciones(new ProspectoOperaciones(element.getId().getProspectoOperaciones().getIdProsOper())); 
				
				prospectoNuevo.setStatusActivo(element.getStatusActivo());
				ProspectoNuevoList.add(prospectoNuevo);
			}
			
			for (Prospecto element : ProspectoNuevoList) {
				if(new Long(8L).equals(element.getId().getCatAccesorios().getTipoAccesorio()) ) {
					if("S".equals(element.getStatusActivo())) {
					    element.getId().setIdAccesorio(idCotizacion);
				    } 
				}  
				guardar(element);
			}
			
			ObservacionOperaciones observacionOperaciones = observacion(
					"SE INICIO UN PROCESO DE REESTRUCTURA", usuario, "", "", "", "", "", "");
			Prospecto prospecto = new Prospecto(prspectoOperaciones, idPersona, tipoPersona, null, TipoAccesorio.OBSERVACIONES.getIdLong(), Rol.TITULAR.getIdLong(),
					SiafaConstantes.ACTIVO);
			observacionesManejador.guardarObservaciones(observacionOperaciones, prospecto);
			return ProspectoNuevoList;
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarSolicitudProspectoReestructura.");
		}
	}
	
	
	
	private ObservacionOperaciones observacion(String observacion, String usuario,
			String referenciasPersonales, String referenciasLaborales, String referenciasAval, 
			String referenciasEstudio,String resultadoBuroMoral,String resultadoTelefonicoMoral) 
	throws FinanMadridException{
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			observacionOperaciones.setUsuario(usuario);
			StringBuffer stringBuffer = new StringBuffer();
	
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
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#guardarCancelarOperacion(java.lang.Long)
	 */
	public void guardarCancelarOperacion(Long idProsOper)throws FinanMadridException{
		try {	
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",idProsOper);
			prospectoOperaciones.setIdProsOper(idProsOper);
			prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.CANCELADO.getClave()));
			guardar(prospectoOperaciones);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarCancelarOperacion.");
		}
	}
	
	public void guardarCancelarOperacionReestructura(Long idProsOper)throws FinanMadridException{
		try {	
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",idProsOper);
			prospectoOperaciones.setIdProsOper(idProsOper);
			//prospectoOperaciones.setCatStatusOperacion(new CatStatusOperacion(EstatusOperacion.CANCELADO.getClave()));
			guardar(prospectoOperaciones);
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarCancelarOperacion.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#guardarCancelarPolizas(java.lang.Long)
	 */
	public void guardarCancelarPolizas(Long idProsOper)throws FinanMadridException, ValidationException{
		try {	
			ProspectoOperaciones prospectoOperaciones = (ProspectoOperaciones) findUniqueByProperties(ProspectoOperaciones.class, "idProsOper = ? ",idProsOper);
			if(TipoBroker.LORANT.getId().equals(prospectoOperaciones.getFmatfTCatTipoBroker().getIdTipoBroker())){
				emisionWsManejador.guardarCancelacion(idProsOper);
			}
		}catch (ValidationException e) {
			throw e;
		}catch (Exception e) {	
			throw new FinanMadridException(e, "error.general", "Error en guardarCancelacion.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#consultarSolicitudNueva(java.lang.Long)
	 */
	public Long consultarSolicitudNueva(Long idProsOper)throws FinanMadridException{
		try {
			return getMaxID(ProspectoOperaciones.class, "idProsOper");
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarSolicitudNueva.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.RestructurarImpresoService#consultarCotizacionNueva(java.lang.Long)
	 */
	public Long consultarCotizacionNueva(Long idCotizacion)throws FinanMadridException{
		try {
			return getMaxID(Cotizaciones.class, "idCotizacion");
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en consultarCotizacionNueva.");
		}
	}
	
	
	public void guardarContingenciaDetalleReestructurado(FmatFtRelReestructurados fmatFtRelReestructurados, Long idOper)throws FinanMadridException{
		try {
			CatParametros catParametros = (CatParametros) findUniqueByProperties(CatParametros.class, "descripcion = ? ", AperturaConstantes.SWITCH_REESTRUCTURAS_CONTINGENCIA);
			if("ACTIVO".equals(catParametros.getValor())) {
				if(fmatFtRelReestructurados != null) {
					if(fmatFtRelReestructurados.getImporteCovidInteres() != null) {
						if(fmatFtRelReestructurados.getImporteCovidInteres() > 0.0) {
							
							@SuppressWarnings("unchecked")
							List<FmatfTContingenciaDetalle> fmatfTContingenciaDetalleLista = (List<FmatfTContingenciaDetalle>)
									findByProperties(FmatfTContingenciaDetalle.class, 
											"operaciones.idOper = ? order by id.idContingencia desc ",fmatFtRelReestructurados.getOperaciones().getIdOper());
							if(!fmatfTContingenciaDetalleLista.isEmpty()) {
								for (FmatfTContingenciaDetalle element : fmatfTContingenciaDetalleLista) {
									if(element != null) {
										if(element.getOperaciones() != null) {
											FmatfTContingenciaDetalle fmatfTContingenciaDetalleNuevo = new FmatfTContingenciaDetalle();
											fmatfTContingenciaDetalleNuevo.setId(new FmatfTContingenciaDetalleId());
											
											Long idContingencia =(Long) getMax(FmatfTContingenciaDetalle.class,"id.idContingencia","operaciones.idOper = "+fmatFtRelReestructurados.getOperaciones().getIdOper());
											fmatfTContingenciaDetalleNuevo.getId().setIdContingencia(idContingencia.shortValue());
											fmatfTContingenciaDetalleNuevo.getId().setIdOper(idOper.intValue());
											
											fmatfTContingenciaDetalleNuevo.setFechaAplicacion(element.getFechaAplicacion());
											fmatfTContingenciaDetalleNuevo.setFechaFin(element.getFechaFin());
											fmatfTContingenciaDetalleNuevo.setFechaInicio(element.getFechaInicio());
											fmatfTContingenciaDetalleNuevo.setFmatfTContingencias(new FmatfTContingencias(element.getFmatfTContingencias().getId()));
											fmatfTContingenciaDetalleNuevo.setLlamada(element.getLlamada());
											fmatfTContingenciaDetalleNuevo.setMeses(element.getMeses());
											fmatfTContingenciaDetalleNuevo.setOperaciones(new Operaciones(idOper));
											guardar(fmatfTContingenciaDetalleNuevo);
											break;
										}
									}
								}
							}
						}
					}
				}
			}
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarContingenciaDetalleReestructurado.");
		}
	}
	
	public void guardarVinculoReestructuraEspejo(final Long idProsOper, final String numeroContrato, final Long idProsOperNuevo)throws FinanMadridException{
		try {	
			FmatFtRelEspejo fmatFtRelEspejo = (FmatFtRelEspejo) findUniqueByProperties(FmatFtRelEspejo.class, "prospectoOperaciones.idProsOper = ? ",idProsOper);
			if(fmatFtRelEspejo != null) {
				fmatFtRelEspejo.setFecha(new Date());
				fmatFtRelEspejo.setNumeroContrato(numeroContrato);
				fmatFtRelEspejo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				fmatFtRelEspejo.setProspectoOperacionesNuevo(new ProspectoOperaciones(idProsOperNuevo));
				guardar(fmatFtRelEspejo);
			}else {
				FmatFtRelEspejo FmatFtRelEspejoNuevo = new FmatFtRelEspejo();
				FmatFtRelEspejoNuevo.setFecha(new Date());
				FmatFtRelEspejoNuevo.setNumeroContrato(numeroContrato);
				FmatFtRelEspejoNuevo.setProspectoOperaciones(new ProspectoOperaciones(idProsOper));
				FmatFtRelEspejoNuevo.setProspectoOperacionesNuevo(new ProspectoOperaciones(idProsOperNuevo));
				guardar(FmatFtRelEspejoNuevo);
			}
			
		} catch (Exception e) {
			throw new FinanMadridException(e, "error.general", "Error en guardarVinculoReestructuraEspejo.");
		}
	}
	
	public void setEmisionWsManejador(EmisionWsManejador emisionWsManejador) {
		this.emisionWsManejador = emisionWsManejador;
	}

	public void setObservacionesManejador(
			ObservacionesService observacionesManejador) {
		this.observacionesManejador = observacionesManejador;
	}

}
