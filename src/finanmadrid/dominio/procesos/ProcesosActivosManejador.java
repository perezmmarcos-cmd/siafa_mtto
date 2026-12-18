/**
 * 
 */
package finanmadrid.dominio.procesos;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.procesos.ProcesoNegocio;
import org.fmm.procesos.ProcesosActivos;
import org.fmm.procesos.ProcesosException;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.dominio.SiafaManejador;
import finanmadrid.persistencia.filters.Filter.SortDirection;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.filters.UniqueOperation;
import finanmadrid.persistencia.filters.soporte.ProcesosActivosSqlFilter;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.soporte.SqlProcesosActivos;
import finanmadrid.persistencia.servicios.FilterService;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class ProcesosActivosManejador extends SiafaManejador implements ProcesosActivosService {
	private static Log log = LogFactory.getLog(ProcesosActivosManejador.class);

	private FilterService filterService;
	
	/* (non-Javadoc)
	 * @see org.fmm.procesos.servicios.ProcesosActivosService#guardarInicioProceso(java.lang.Long, java.lang.Long)
	 */
	@Override
	public ProcesosActivos guardarInicioProceso(Long idProceso, Long idUsuario) throws ProcesosException {
		log.debug("Guardando estatus inicial de la ejecucion del proceso..."+idProceso);
		try {
			
			return guardarInicioProceso(idProceso, "", idUsuario);
		
		} catch (ProcesosException e) {
			throw e;
		} catch (Exception e) {
			throw new ProcesosException("Error al guardar estatus inicial de ejecucion de proceso " + idProceso);
		}
		
	}
	/**
	 * 
	 * @param idProceso
	 * @param descripcion
	 * @param idUsuario
	 * @return
	 * @throws ProcesosException
	 */
	@Override
	public ProcesosActivos guardarInicioProceso(Long idProceso, String descripcion, Long idUsuario) throws ProcesosException {
		log.debug("Guardando estatus inicial de la ejecucion del proceso..."+idProceso);
		try {
			ProcesosActivos procesoActivo = new ProcesosActivos();
			procesoActivo.setActivo(SiafaConstantes.ACTIVO);
			procesoActivo.setCatUsuarios(new CatUsuarios(idUsuario));
			procesoActivo.setInicio(new Date());
			procesoActivo.setDescripcion(descripcion);
			procesoActivo.setProcesosNegocio(new ProcesoNegocio(idProceso));
			
			guardar(procesoActivo);
			
			return procesoActivo;	
		} catch (Exception e) {
			throw new ProcesosException("Error al guardar estatus inicial de ejecucion de proceso " + idProceso);
		}
		
	}

	/* (non-Javadoc)
	 * @see org.fmm.procesos.servicios.ProcesosActivosService#guardarFinalizarProceso(java.lang.Long)
	 */
	@Override
	public void guardarFinalizarProceso(Long id) throws ProcesosException {
		log.debug("Guardando estatus Final de la ejecucion del proceso..."+id);
		try {
			ProcesosActivos procesoActivo = (ProcesosActivos) findById(id, ProcesosActivos.class);
			procesoActivo.setActivo(SiafaConstantes.NO_ACTIVO);
			procesoActivo.setFin(new Date());
			guardar(procesoActivo);
		} catch (Exception e) {
			throw new ProcesosException("Error al guardar estatus final de ejecucion de proceso " + id);
		}

	}

	/* (non-Javadoc)
	 * @see org.fmm.procesos.servicios.ProcesosActivosService#consultarProcesoActivo(java.lang.Long)
	 */
	@Override
	public ProcesosActivos consultarProcesoActivo(Long idProceso) throws ProcesosException {
		log.debug("Consultando estatus de la ejecucion del proceso..." + idProceso);
		try {
			ProcesosActivos procesoActivo = (ProcesosActivos) findUniqueByProperties(ProcesosActivos.class, "procesosNegocio.idProceso = ? and activo = ?", idProceso, SiafaConstantes.ACTIVO);
			return procesoActivo;
		} catch (Exception e) {
			throw new ProcesosException("Error al consultar estatus de la ejecucion del proceso " + idProceso);
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.ProcesosActivosService#consultarProcesoActivo(java.lang.Long, java.lang.Long)
	 */
	@Override
	public ProcesosActivos consultarProcesoActivo(Long idProceso, Long idUsuario) throws ProcesosException {
		log.debug("Consultando estatus de la ejecucion del proceso por usuario..." + idProceso + " usuario " + idUsuario);
		try {
			
			ProcesosActivos procesoActivo = (ProcesosActivos) findUniqueByProperties(ProcesosActivos.class, "procesosNegocio.idProceso = ? and catUsuarios.idUsuario= ? and activo = ?", idProceso, idUsuario, SiafaConstantes.ACTIVO);
			return procesoActivo;
		} catch (Exception e) {
			throw new ProcesosException("Error al consultar estatus de la ejecucion del proceso "+idProceso+" por usuario " + idUsuario);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.ProcesosActivosService#validarProcesoActivo(java.lang.Long)
	 */
	@Override
	public Boolean validarProcesoActivo(Long idProceso) throws ProcesosException {
		log.debug("Consultando estatus de la ejecucion del proceso..." + idProceso);
		try {
			ProcesosActivos procesoActivo = consultarProcesoActivo(idProceso);
			return procesoActivo != null;
		} catch (Exception e) {
			throw new ProcesosException(e,"Error al validar si el proceso " + idProceso+" se encuentra activo" + idProceso);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.ProcesosActivosService#validarProcesoActivo(java.lang.Long, java.lang.Long)
	 */
	@Override
	public Boolean validarProcesoActivo(Long idProceso, Long idUsuario) throws ProcesosException {
		log.debug("Consultando estatus de la ejecucion del proceso por usuario..." + idProceso + " usuario " + idUsuario);
		try {
			
			ProcesosActivos procesoActivo = consultarProcesoActivo(idProceso, idUsuario);
			return procesoActivo != null;
			
		} catch (Exception e) {
			throw new ProcesosException(e,"Error al validar si el proceso " + idProceso+" se encuentra activo para el usuario "+idUsuario);
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.ProcesosActivosService#ejecutarInicualizacion()
	 */
	@Override
	public void ejecutarInicualizacion() throws ProcesosException {
		log.info("Inicializando procesos activos");
		try {
			actualizar(ProcesosActivos.class, " activo = ? ", " activo = ? ", SiafaConstantes.NO_ACTIVO, SiafaConstantes.ACTIVO);
			
		} catch (Exception e) {
			throw new ProcesosException(e,"Error al inicializar procesos activos");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.ProcesosActivosService#consultarProcesosActivos(java.lang.Long, java.lang.String, java.lang.String)
	 */
	@Override
	public List<SqlProcesosActivos> consultarProcesosActivos(final Long idProceso, final String descripcion,final String activo, final int index, final int tamanioPagina) throws ProcesosException {
		log.debug("Consultando procesos activos...");
		try {
			
			SqlFilter filter = new ProcesosActivosSqlFilter(idProceso, descripcion, activo);
			filter.setSort("pa.inicio ", SortDirection.DESCENDENTE);
			List<SqlProcesosActivos> procesosActivosList = (List<SqlProcesosActivos>) filterService.findBySqlFilter(filter, index, tamanioPagina);

			return procesosActivosList;
			
		} catch (Exception e) {
			throw new ProcesosException(e,"Error al consultar procesos activos");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.ProcesosActivosService#contarProcesosActivos(java.lang.Long, java.lang.String, java.lang.String)
	 */
	@Override
	public Integer contarProcesosActivos(final Long idProceso, final String descripcion,final String activo) throws ProcesosException {
		log.debug("Contando procesos activos...");
		try {
			
			Integer conteo = 0;
			SqlFilter filter = new ProcesosActivosSqlFilter(idProceso, descripcion, activo);
			filter.setUniqueOperation(UniqueOperation.count());
			BigDecimal conteoBig = (BigDecimal) filterService.getUniqueResultBySqlFilter(filter);
			if (conteoBig != null) {
				conteo = conteoBig.intValue();
			}
			return conteo ;

			
		} catch (Exception e) {
			throw new ProcesosException(e,"Error al contar procesos activos");
		}
	}	
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.procesos.ProcesosActivosService#ejecutarDesactivacionProcesoActivo(java.lang.Long)
	 */
	@Override
	public void ejecutarDesactivacionProcesoActivo(final Long id) throws ProcesosException {
		log.debug("Desactivando proceso "+id+"...");
		try {
			ProcesosActivos procesosActivos = (ProcesosActivos) findById(id, ProcesosActivos.class);
			if (procesosActivos != null) {
				procesosActivos.setActivo(SiafaConstantes.NO_ACTIVO);
				procesosActivos.setFin(new Date());
				guardar(procesosActivos);
			}
		} catch (Exception e) {
			throw new ProcesosException(e,"Error al desactivar proceso "+id);
		}
	}
	
	
	
	public void setFilterService(FilterService filterService) {
		this.filterService = filterService;
	}

	
}
