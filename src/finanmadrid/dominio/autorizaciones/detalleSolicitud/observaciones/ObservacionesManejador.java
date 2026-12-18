package finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones;

import java.util.Date;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import finanmadrid.comun.dominio.catalogos.StringUtils;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.autorizaciones.observaciones.ConsultaObservacionesPerfilSqlFilter;
import finanmadrid.persistencia.filters.autorizaciones.observaciones.ConsultaObservacionesSqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.SqlObservacionPerfil;
import finanmadrid.persistencia.servicios.FilterService;

@SuppressWarnings("unchecked")
public class ObservacionesManejador extends SiafaManejador implements ObservacionesService {
	private static final Logger log = LogManager.getLogger(ObservacionesManejador.class);
	
	private FilterService filterService;
		
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService#consultaObservaciones(java.lang.Long)
	 */
	@Override
	public List<ObservacionOperaciones> consultaObservaciones(final Long idProsOper) throws FinanMadridException {
		log.debug("Consultando observaciones...");
		try {
			ConsultaObservacionesSqlFilter sqlFilter = new ConsultaObservacionesSqlFilter(idProsOper);
			sqlFilter.setSort("oo.fecha_observacion", SortDirection.DESCENDENTE);
			List<ObservacionOperaciones> obsOperaciones = (List<ObservacionOperaciones>) filterService.findBySqlFilter(sqlFilter);
			return obsOperaciones;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar las Observaciones");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService#consultaObservacionesPerfil(java.lang.Long)
	 */
	@Override
	public List<SqlObservacionPerfil> consultaObservacionesPerfil(Long idProsOper,Long cvePerfil) throws FinanMadridException {
		log.debug("Consultando observaciones con perfil...");
		try {
			ConsultaObservacionesPerfilSqlFilter sqlFilter = new ConsultaObservacionesPerfilSqlFilter(idProsOper,cvePerfil);
			sqlFilter.setSort("oo.fecha_observacion", SortDirection.DESCENDENTE);
			List<SqlObservacionPerfil> obsOperaciones = (List<SqlObservacionPerfil>) filterService.findBySqlFilter(sqlFilter);
			return obsOperaciones;
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al consultar las Observaciones");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.autorizaciones.detalleSolicitud.observaciones.ObservacionesService#guardarObservaciones(finanmadrid.persistencia.pojo.ObservacionOperaciones, finanmadrid.persistencia.pojo.Prospecto)
	 */
	@Override
	public void guardarObservaciones(final ObservacionOperaciones observacionOperaciones, final Prospecto prospecto) throws FinanMadridException {
		log.debug("Guardando observaciones...");
		try {
			observacionOperaciones.setFechaObservacion(new Date());
			guardar(observacionOperaciones);

			prospecto.getId().setIdAccesorio(observacionOperaciones.getIdObservacionOperacion());
			prospecto.setStatusActivo(SiafaConstantes.ACTIVO);
			guardar(prospecto);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al guardar la observación");
		}
	}
	
	@Override
	public void guardarNotas(ObservacionOperaciones observacionOperaciones,
			Prospecto prospecto) throws FinanMadridException {
		log.debug("Guardando notas...");
		try {
			observacionOperaciones.setFechaObservacion(new Date());
			guardar(observacionOperaciones);

			prospecto.getId().setIdAccesorio(observacionOperaciones.getIdObservacionOperacion());
			prospecto.setStatusActivo(SiafaConstantes.ACTIVO);
			guardar(prospecto);
			
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general","Error al guardar la notas");
		}
		
	}
	
	public ObservacionOperaciones observacionGeneral(String observacion, Long idUsuario) throws FinanMadridException{
		log.debug("Construyendo una observacionGeneral...");
		try {
			ObservacionOperaciones observacionOperaciones = new ObservacionOperaciones();
			CatUsuarios catUsuarios = (CatUsuarios) findUniqueByProperties(CatUsuarios.class, "idUsuario = ? ", idUsuario);
			observacionOperaciones.setUsuario(catUsuarios.getUsuario());
			StringBuffer stringBuffer = new StringBuffer();
		
			if (StringUtils.isNotEmpty(observacion)){
				stringBuffer.append(" / COMENTARIOS: " + observacion);
			}
			observacionOperaciones.setObservacion(stringBuffer.toString());
			observacionOperaciones.setReferenciasPersonales("");
			observacionOperaciones.setReferenciasLaborales("");
			observacionOperaciones.setReferenciasAval("");
			observacionOperaciones.setResultadoEstudioSocio("");
			observacionOperaciones.setResultadoBuroMoral("");
			observacionOperaciones.setResultadoTelefonicoMoral("");
			
			return observacionOperaciones;	
		} catch (Exception e) {
			throw new FinanMadridException(e,"error.general", "Error al construir la observacionGeneral");
		}
	}
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}



}
