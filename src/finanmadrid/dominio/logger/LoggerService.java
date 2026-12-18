package finanmadrid.dominio.logger;

import java.util.List;

import org.fmm.logger.LoggerNivelesConf;
import org.fmm.logger.LoggerPaquetesConf;
import org.fmm.logger.LoggerProcesosConf;

import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * 
 * @author AMARROQUIN
 *
 */
public interface LoggerService {

	/**
	 * 
	 * @param nombreCanonico
	 * @param descripcion
	 * @param nivel
	 * @throws FinanMadridException
	 */
	public void guardarPaquete(String nombreCanonico, String descripcion, Long nivel) throws FinanMadridException;
	
	/**
	 * 
	 * @param idPaquete
	 * @throws FinanMadridException
	 * @throws ValidationException
	 */
	public void eliminarPaquete(Long idPaquete) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param nivel
	 * @param activo
	 * @throws FinanMadridException
	 */
	public void guardarNivel(Long nivel, Boolean activo) throws FinanMadridException;
	
	/**
	 * 
	 * @param nivel
	 * @throws FinanMadridException
	 */
	public void eliminarNivel(Long idNivel) throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param nivel
	 * @param activo
	 * @throws FinanMadridException
	 */
	public void guardarProceso(String proceso, String descripcion, String prefijo, Long nivel) throws FinanMadridException;
	
	/**
	 * 
	 * @param nivel
	 * @throws FinanMadridException
	 */
	public void eliminarProceso(Long idProceso) throws FinanMadridException, ValidationException;
	
	
	/**
	 * 
	 * @param nivel
	 * @throws FinanMadridException
	 */
	public void activarNivel(Long... nivel) throws FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void guardarNivel() throws FinanMadridException, ValidationException;
	
	/**
	 * 
	 * @param nivel
	 * @throws FinanMadridException
	 */
	public void desactivarNivel(Long... nivel) throws FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public List<LoggerNivelesConf> consultarNiveles()  throws FinanMadridException;
	
	/**
	 * 
	 * @throws FinanMadridException
	 */
	public List<LoggerPaquetesConf> consultarPaquetes()  throws FinanMadridException;
	
	/**
	 * 
	 * @return
	 * @throws FinanMadridException
	 */
	public List<LoggerProcesosConf> consultarProcesos() throws FinanMadridException;
	
	/**
	 * 
	 * @param nombreCanonico
	 * @throws FinanMadridException
	 */
	public List<LoggerPaquetesConf> consultarPaquetes(String nombreCanonico	) throws FinanMadridException;

	/**
	 * 
	 * @throws FinanMadridException
	 */
	public void actualizarLoggerSingleton() throws FinanMadridException;
}
