package finanmadrid.dominio.procesos;

import java.util.List;

import org.fmm.procesos.ProcesosActivos;
import org.fmm.procesos.ProcesosException;

import finanmadrid.persistencia.pojo.soporte.SqlProcesosActivos;

/**
 * @author AMARROQUIN
 *
 */
public interface ProcesosActivosService {

	/**
	 * 
	 * 
	 * @param idProceso
	 * @param idUsuario
	 * @throws ProcesosException
	 */
	public ProcesosActivos guardarInicioProceso(final Long idProceso, final Long idUsuario) throws ProcesosException;
	
	/**
	 * 
	 * @param idProceso
	 * @param descripcion
	 * @param idUsuario
	 * @return
	 * @throws ProcesosException
	 */
	public ProcesosActivos guardarInicioProceso(Long idProceso, String descripcion, Long idUsuario) throws ProcesosException;
	
	/**
	 * 
	 * @param id
	 * @throws ProcesosException
	 */
	public void guardarFinalizarProceso(final Long id) throws ProcesosException;
	
	/**
	 * 
	 * @param idProceso
	 * @throws ProcesosException
	 */
	public ProcesosActivos consultarProcesoActivo(final Long idProceso) throws ProcesosException;
	
	/**
	 * 
	 * @param idProceso
	 * @param idUsuario
	 * @return
	 * @throws ProcesosException
	 */
	public ProcesosActivos consultarProcesoActivo(Long idProceso, Long idUsuario) throws ProcesosException;

	/**
	 * 
	 * @param idProceso
	 * @return
	 * @throws ProcesosException
	 */
	public Boolean validarProcesoActivo(Long idProceso) throws ProcesosException;
	
	/**
	 * 
	 * @param idProceso
	 * @param idUsuario
	 * @return
	 * @throws ProcesosException
	 */
	public Boolean validarProcesoActivo(Long idProceso, Long idUsuario) throws ProcesosException;
	
	/**
	 * 
	 * @throws ProcesosException
	 */
	public void ejecutarInicualizacion() throws ProcesosException;

	/**
	 * 
	 * @param idProceso
	 * @param descripcion
	 * @param activo
	 * @return
	 * @throws ProcesosException
	 */
	public List<SqlProcesosActivos> consultarProcesosActivos(final Long idProceso, final String descripcion,final String activo, final int index, final int tamanioPagina) throws ProcesosException;
	
	/**
	 * 
	 * @param idProceso
	 * @param descripcion
	 * @param activo
	 * @return
	 * @throws ProcesosException
	 */
	public Integer contarProcesosActivos(final Long idProceso, final String descripcion,final String activo) throws ProcesosException;
	
	/**
	 * 
	 * @param id
	 * @throws ProcesosException
	 */
	public void ejecutarDesactivacionProcesoActivo(final Long id) throws ProcesosException;
}
