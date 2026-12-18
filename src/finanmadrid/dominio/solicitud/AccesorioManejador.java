package finanmadrid.dominio.solicitud;

import hildebrando.framework.util.hql.HqlBean;
import hildebrando.framework.util.hql.HqlFactory.Conds;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.poi.hssf.record.formula.functions.Date;

import finanmadrid.beans.cobranza.AccionCobraBean;
import finanmadrid.beans.solicitud.AccesorioBean;
import finanmadrid.constantes.AperturaConstantes;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.constantes.AperturaConstantes.Rol;
import finanmadrid.constantes.AperturaConstantes.TipoAccesorio;
import finanmadrid.constantes.SiafaConstantes.TipoPersona;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;
import finanmadrid.persistencia.filters.ParamHqlFilter;
import finanmadrid.persistencia.pojo.AccionesCobranza;
import finanmadrid.persistencia.pojo.CatActividadCobranza;
import finanmadrid.persistencia.pojo.CatRespuestaCliente;
import finanmadrid.persistencia.pojo.CatSeguimientoCobranza;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.FmatfTCatFacturar;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.ProspectoId;
import finanmadrid.persistencia.pojo.ProspectosFisicos;
import finanmadrid.persistencia.pojo.ProspectosMorales;
import finanmadrid.persistencia.pojo.RelDetalleCartera;
import finanmadrid.persistencia.pojo.Telefonos;
import finanmadrid.persistencia.pojo.Vehiculos;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class AccesorioManejador extends SiafaManejador implements AccesorioService {
	private static Log log = LogFactory.getLog(AccesorioManejador.class);
	
	private FilterService filterManejador;
	
	@Override
	public boolean guardarAccionesCobranza(AccionCobraBean datos,Long idOper,Long idUser){
		log.debug("guardarAccionesCobbranza...");
		try {
	
			FmatfTHistoricoCartera periodo = (FmatfTHistoricoCartera) findUniqueByProperties(FmatfTHistoricoCartera.class, "activa = ? ", "S");
			Long idRelDetalleCartera =(Long) getMax(RelDetalleCartera.class,"idRelDetalleCartera","detalleCartera.id.fmatfTHistoricoCartera.idCobranza = "+periodo.getIdCobranza()+" and detalleCartera.id.operaciones.idOper = "+idOper+" ");
			Long idAcccionCobranza = getMaxID(AccionesCobranza.class, "idAcccionCobranza");
			AccionesCobranza accionesCobranza = new AccionesCobranza();
			accionesCobranza.setCatActividadCobranza(new CatActividadCobranza(new Long(datos.getAccion().getCatActividadCobranza().getIdActividad())));
			accionesCobranza.setCatRespuestaCliente(new CatRespuestaCliente(new Short(datos.getAccion().getCatRespuestaCliente().getIdRespCliente())));
			accionesCobranza.setCatSeguimientoCobranza(new CatSeguimientoCobranza(new Short(datos.getAccion().getCatSeguimientoCobranza().getIdSeguimiento())));
			//CatUsuarios catUsuarios = (CatUsuarios) findUniqueByProperties(CatUsuarios.class, "idUsuario = ? ", idUser);
	  		accionesCobranza.setCatUsuarios(new CatUsuarios(idUser));
	  		accionesCobranza.setComentario(datos.getAccion().getComentario());
			accionesCobranza.setFecha(new java.util.Date());
			accionesCobranza.setIdAcccionCobranza(idAcccionCobranza);
			accionesCobranza.setMontoCondonacion(null);
			accionesCobranza.setReciboCondonacion(null);
			accionesCobranza.setRelDetalleCartera(new RelDetalleCartera(idRelDetalleCartera));
			guardar(accionesCobranza);
			return true;
		}catch (FinanMadridException e) {
			e.printStackTrace();
			return false;
		}
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#findNext(java.lang.Long)
	 */
	public AccionesCobranza findNext(Long idRdc) {
		try {
			AccionesCobranza consulta = (AccionesCobranza) findUniqueByProperties(AccionesCobranza.class, "idAcccionCobranza = ? and catActividadCobranza.idActividad = 1 ",idRdc);
			return consulta;
		} catch (FinanMadridException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#findByIdRelDetalleCartera(java.lang.Long)
	 */
	public RelDetalleCartera findByIdRelDetalleCartera(java.lang.Long id) {
		log.debug("getting RelDetalleCartera instance with id: " + id);
		try {
			RelDetalleCartera consulta = (RelDetalleCartera) findUniqueByProperties(RelDetalleCartera.class, "idRelDetalleCartera = ? ",id);
			return consulta;
		} catch (FinanMadridException re) {
			log.error("get failed", re);
		}
		return null;
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#findByIdCatActividadCobranza(java.lang.Long)
	 */
	public CatActividadCobranza findByIdCatActividadCobranza(java.lang.Long id) {
		log.debug("getting CatActividadCobranza instance with id: " + id);
		try {
			CatActividadCobranza consulta = (CatActividadCobranza) findUniqueByProperties(CatActividadCobranza.class, "idActividad = ? ",id);
			return consulta;
		} catch (FinanMadridException re) {
			log.error("get failed", re);
		}
		return null;
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#findByIdCatRespuestaCliente(java.lang.Short)
	 */
	public CatRespuestaCliente findByIdCatRespuestaCliente(java.lang.Short id) {
		log.debug("getting CatRespuestaCliente instance with id: " + id);
		try {
			CatRespuestaCliente consulta = (CatRespuestaCliente) findUniqueByProperties(CatRespuestaCliente.class, "idRespCliente = ? ",id);
			return consulta;
		} catch (FinanMadridException re) {
			log.error("get failed", re);
		}
		return null;
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#findById(java.lang.Short)
	 */
	public CatSeguimientoCobranza findByIdCatSeguimientoCobranza(java.lang.Short id) {
		log.debug("getting CatSeguimientoCobranza instance with id: " + id);
		try {
			CatSeguimientoCobranza consulta = (CatSeguimientoCobranza) findUniqueByProperties(CatSeguimientoCobranza.class, "idSeguimiento = ? ",id);
			return consulta;
		} catch (FinanMadridException re) {
			log.error("get failed", re);
		}
		return null;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.AccesorioService#findBy(finanmadrid.constantes.AperturaConstantes.Rol, finanmadrid.constantes.AperturaConstantes.TipoAccesorio, java.lang.Long, java.lang.String)
	 */
	public List<AccesorioBean> findBy(Rol rol, TipoAccesorio tacc, Long idProsOper, String activo) throws FinanMadridException
	{
		HqlBean param;
		ParamHqlFilter filter = new ParamHqlFilter(Prospecto.class);
		if(rol != null)
		{
			param = new HqlBean();
			param.setPath("id.catRoles.idRol");
			param.setName("rol");
			param.setCond(Conds.EQ);
			param.setVo(rol.getIdLong());
			filter.addDefined(param);
		}
		if(	tacc!= null)
		{
			param = new HqlBean();
			param.setPath("id.catAccesorios.tipoAccesorio");
			param.setName("acc");
			param.setCond(Conds.EQ);
			param.setVo(tacc.getIdLong());
			filter.addDefined(param);
		}
		if(idProsOper!= null)
		{
			param = new HqlBean();
			param.setPath("id.prospectoOperaciones.idProsOper");
			param.setName("idProsOper");
			param.setCond(Conds.EQ);
			param.setVo(idProsOper);
			filter.addDefined(param);
		}
		if(activo!= null)
		{
			param = new HqlBean();
			param.setPath("statusActivo");
			param.setName("status");
			param.setCond(Conds.EQ);
			param.setVo(activo);
			filter.addDefined(param);
		}
		
		List<Prospecto> prospectos = (List<Prospecto>) filterManejador.findByHqlFilter(filter);
		List<AccesorioBean> access = new ArrayList<AccesorioBean>();
		for(Prospecto acc : prospectos)
		{
			access.add(mkAccessBean(acc));
		}
		return access;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.dominio.apertura.AccesorioService#mkAccessBean(finanmadrid.persistencia.pojo.Prospecto)
	 */
	public AccesorioBean mkAccessBean(Prospecto map)
	{
		AccesorioBean acc = new AccesorioBean();
		acc.setMap(map);
		switch(AperturaConstantes.TipoAccesorio.getTpAcces(map.getId().getCatAccesorios().getTipoAccesorio()))
		{
			case VEHICULO:
				acc.setVo((Vehiculos) findById(map.getId().getIdAccesorio(), Vehiculos.class));
				break;
			case COTIZACION:
				acc.setVo((Cotizaciones)findById(map.getId().getIdAccesorio(),Cotizaciones.class));
				break;
			case DOMICILIO:
				acc.setVo((Domicilios)findById(map.getId().getIdAccesorio(),Domicilios.class));
				break;
			case FACTURA:
				acc.setVo((FmatfTCatFacturar)findById(map.getId().getIdAccesorio(),FmatfTCatFacturar.class));
				break;
			case PROSPECTO_FISICO:
				acc.setVo((ProspectosFisicos)findById(map.getId().getIdAccesorio(),ProspectosFisicos.class));
				break;
			case PROSPECTOS_MORALES:
				acc.setVo((ProspectosMorales)findById(map.getId().getIdAccesorio(),ProspectosMorales.class));
				break;
			case TELEFONO:
				acc.setVo((Telefonos)findById(map.getId().getIdAccesorio(),Telefonos.class));
				break;
		}
		return acc;
	}
	
	@Override
	public Prospecto consultarAccesorio(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Rol rol, final TipoAccesorio tipoAccesorio, final Long idAccesorio, final String activo) throws FinanMadridException {
		log.debug("");
		try {
			Prospecto prospecto = (Prospecto) findUniqueByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.idPersona = ? and id.catPersonas.tipoPersona = ? and id.catAccesorios.tipoAccesorio = ? and id.idAccesorio = ? and statusActivo = ?", idProsOper, idPersona,tipoPersona.getId(),tipoAccesorio.getIdLong(),idAccesorio,activo);
			return prospecto;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Al consultar accesorio");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#guardarAccesorio(finanmadrid.persistencia.pojo.ProspectoId, java.lang.String)
	 */
	@Override
	public void guardarAccesorio(ProspectoId prospectoId, final String activo)  throws ValidationException, FinanMadridException {
		log.debug("Guardando accesorio de solicitud...");
		try {
			Prospecto accesorio = (Prospecto) findById(prospectoId, Prospecto.class);
			if (accesorio == null) {
				accesorio = new Prospecto(prospectoId, activo);
			}
			guardar(accesorio);
			validacionesIntegridadAccesorios(accesorio);
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general"," al guardar accesorio de solicitud.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#guardarAccesorio(finanmadrid.persistencia.pojo.ProspectoId)
	 */
	@Override
	public void guardarAccesorio(ProspectoId prospectoId)  throws ValidationException, FinanMadridException {
		guardarAccesorio(prospectoId, SiafaConstantes.ACTIVO);
	}
	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#guardarAccesorio(java.lang.Long, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, finanmadrid.constantes.AperturaConstantes.Rol, finanmadrid.constantes.AperturaConstantes.TipoAccesorio, java.lang.Long, java.lang.String)
	 */
	@Override
	public void guardarAccesorio(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Rol rol, final TipoAccesorio tipoAccesorio, final Long idAccesorio, final String activo)  throws ValidationException, FinanMadridException {
		log.debug("Guardando accesorio de solicitud...");
		try {
			ProspectoId prospectoId = new ProspectoId(idProsOper, idPersona, tipoPersona.getId(), idAccesorio, tipoAccesorio.getIdLong(), rol.getIdLong());
			guardarAccesorio(prospectoId, activo);
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al guardar accesorio de solicitud.");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#guardarAccesorio(java.lang.Long, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, finanmadrid.constantes.AperturaConstantes.Rol, finanmadrid.constantes.AperturaConstantes.TipoAccesorio, java.lang.Long)
	 */
	@Override
	public void guardarAccesorio(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Rol rol, final TipoAccesorio tipoAccesorio, final Long idAccesorio)  throws ValidationException, FinanMadridException {
		guardarAccesorio(idProsOper, idPersona, tipoPersona, rol, tipoAccesorio, idAccesorio, SiafaConstantes.ACTIVO);
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#eliminarAccesorio(java.lang.Long, java.lang.Long, finanmadrid.constantes.SiafaConstantes.TipoPersona, finanmadrid.constantes.AperturaConstantes.Rol, finanmadrid.constantes.AperturaConstantes.TipoAccesorio, java.lang.Long)
	 */
	@Override
	public void eliminarAccesorio(final Long idProsOper, final Long idPersona, final TipoPersona tipoPersona, final Rol rol, final TipoAccesorio tipoAccesorio, final Long idAccesorio)  throws FinanMadridException {
		log.debug("Eliminando accesorio "+tipoAccesorio.name()+" de solicitud "+idProsOper+"...");
		try {
			ProspectoId prospectoId = new ProspectoId(idProsOper, idPersona, tipoPersona.getId(), idAccesorio, tipoAccesorio.getIdLong(), rol.getIdLong());
			eliminarAccesorio(prospectoId);
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general"," al eliminar accesorio de solicitud.");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.solicitud.AccesorioService#eliminarAccesorio(finanmadrid.persistencia.pojo.ProspectoId)
	 */
	@Override
	public void eliminarAccesorio(ProspectoId prospectoId) throws FinanMadridException {
		log.debug("Eliminando accesorio de solicitud...");
		try {
			Prospecto accesorio = (Prospecto) findById(prospectoId, Prospecto.class);
			if (accesorio != null) {
				eliminar(accesorio);
			}
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general"," al eliminar accesorio de solicitud.");
		}
		
	}
	
	
	
	/**
	 * Validaciones de integridad generales de los accesorios de información de una solicitud
	 * 
	 * 
	 * @param prospecto - accesorio de información
	 * @throws ValidationException
	 * @throws FinanMadridException
	 */
	private void validacionesIntegridadAccesorios(Prospecto prospecto) throws ValidationException, FinanMadridException {
		log.debug("Validando reglas de integridad del accesorio...");
		try {
			Long tipoAccesorio = prospecto.getId().getCatAccesorios().getTipoAccesorio();
			
			if (TipoAccesorio.PROSPECTO_FISICO.getIdLong().equals(tipoAccesorio)) {
				validacionesProspectoFisico(prospecto.getId().getProspectoOperaciones().getIdProsOper(), prospecto.getId().getCatRoles().getIdRol(), prospecto.getId().getIdPersona());
			} else if (TipoAccesorio.DOMICILIO.getIdLong().equals(tipoAccesorio)) {
				validacionesDomicilios(prospecto.getId().getProspectoOperaciones().getIdProsOper(), prospecto.getId().getCatRoles().getIdRol(), prospecto.getId().getIdPersona());
			}
				
		} catch (ValidationException e) {
			throw e;
		} catch (FinanMadridException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general"," al validar reglas de integridad del prospecto físico.");
		}
	}
	
	
	
	
	/**
	 * Validaciones para prospecto físico:
	 * 
	 *  - Solo debe existir un prospecto fisico ACTIVO por solicitante 
	 * 
	 * @param idProsOper - folio de la solicitud
	 * @param idRol - id del rol del solciante o accesorio, refiere a l campo id_rol de la tabla CAT_ROLES
	 * @param idPersona - Id refernecia del solicitante o accesorio al que pertenece el accesorio o subaccesorio a modificar
	 * @throws FinanMadridException
	 */
	private void validacionesProspectoFisico(final Long idProsOper, final Long idRol, final Long idPersona) throws ValidationException, FinanMadridException {
		log.debug("Validando reglas de integridad del prospecto físico...");
		try {
			
			List<Prospecto> prospectosList = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = ? and id.idPersona = ? and statusActivo = ? and id.catAccesorios.tipoAccesorio = ? ", idProsOper, idRol, idPersona, SiafaConstantes.ACTIVO, TipoAccesorio.PROSPECTO_FISICO.getIdLong());
			if (prospectosList.size() > 1) {
				throw new ValidationException("error.validacion","Error de integridad en prospecto físico, intentar nuevamente."); 
			}
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general"," al validar reglas de integridad del prospecto físico.");
		}
	}
	
	
	/**
	 * Validaciones para tipo accesosio domicilio:
	 * 
	 *  - Solo debe existir un domicilio ACTIVO por rol
	 *  - Solo podría existir un domicilio NO ACTIVO por rol, este indica domicilio anterior 
	 * 
	 * @param idProsOper - folio de la solicitud
	 * @param idRol - id del rol del solciante o accesorio, refiere a l campo id_rol de la tabla CAT_ROLES
	 * @param idPersona - Id refernecia del solicitante o accesorio al que pertenece el accesorio o subaccesorio a modificar
	 * 
	 * @throws FinanMadridException
	 */
	private void validacionesDomicilios(final Long idProsOper, final Long idRol, final Long idPersona) throws ValidationException, FinanMadridException {
		log.debug("Validando reglas de integridad del domicilio...");
		try {
			List<Prospecto> prospectosList = null;
			
			prospectosList = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = ? and id.idPersona = ? and statusActivo = ? and id.catAccesorios.tipoAccesorio = ? ", idProsOper, idRol, idPersona, SiafaConstantes.ACTIVO, TipoAccesorio.DOMICILIO.getIdLong());
			if (prospectosList.size() > 1) {
				throw new ValidationException("error.validacion","Error de integridad en domicilio, intentar nuevamente."); 
			}
			
			prospectosList = (List<Prospecto>) findByProperties(Prospecto.class, "id.prospectoOperaciones.idProsOper = ? and id.catRoles.idRol = ? and id.idPersona = ? and statusActivo = ? and id.catAccesorios.tipoAccesorio = ? ", idProsOper, idRol, idPersona, SiafaConstantes.NO_ACTIVO, TipoAccesorio.DOMICILIO.getIdLong());
			if (prospectosList.size() > 1) {
				throw new ValidationException("error.validacion","Error de integridad en domicilio anterior, intentar nuevamente."); 
			}

		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general"," al validar reglas de integridad del prospecto físico.");
		}
	}
	
	public FilterService getFilterManejador() {
		return filterManejador;
	}

	public void setFilterManejador(FilterService filterManejador) {
		this.filterManejador = filterManejador;
	}
}
