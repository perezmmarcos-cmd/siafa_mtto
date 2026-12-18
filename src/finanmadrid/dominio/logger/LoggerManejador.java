package finanmadrid.dominio.logger;

import java.util.List;

import org.apache.commons.lang.ArrayUtils;
import org.fmm.logger.LoggerNiveles;
import org.fmm.logger.LoggerNivelesConf;
import org.fmm.logger.LoggerPaquetesConf;
import org.fmm.logger.LoggerProcesosConf;
import org.springframework.beans.factory.annotation.Autowired;

import finanmadrid.dominio.SiafaManejador;
import finanmadrid.exceptions.FinanMadridException;
import finanmadrid.exceptions.ValidationException;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("unchecked")
public class LoggerManejador extends SiafaManejador implements LoggerService {

	@Autowired
	private LoggerNiveles logger;
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#guardarPaquete(java.lang.String, java.lang.String, java.lang.Long)
	 */
	@Override
	public void guardarPaquete(String nombreCanonico, String descripcion, Long nivel) throws FinanMadridException {
		try {
			LoggerPaquetesConf paquete = (LoggerPaquetesConf) findUniqueByProperty("nombreCanonico", nombreCanonico, LoggerPaquetesConf.class);
			if (paquete == null) {
				paquete = new LoggerPaquetesConf();
			}
			paquete.setNombreCanonico(nombreCanonico);
			paquete.setDescripcion(descripcion);
			paquete.setIdNivel(nivel);
			guardar(paquete);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar configuración de Logger");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#eliminarPaquete(java.lang.String)
	 */
	@Override
	public void eliminarPaquete(Long idPaquete) throws FinanMadridException, ValidationException {
		try {
			LoggerPaquetesConf paquete = (LoggerPaquetesConf) findById(idPaquete, LoggerPaquetesConf.class);
			if (paquete == null) {
				throw new ValidationException("error.validacion","EL paquete "+idPaquete+" NO existe");
			}
			eliminar(paquete);
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al eliminar paquete en configuracion de Logger");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#guardarNivel(java.lang.Long, java.lang.Boolean)
	 */
	@Override
	public void guardarNivel(Long idNivel, Boolean activo) throws FinanMadridException {
		try {
			LoggerNivelesConf nivel = null;
			
			if (idNivel != null) {
				nivel = (LoggerNivelesConf) findById(idNivel, LoggerNivelesConf.class);
			}
			
			if (nivel == null) {
				nivel = new LoggerNivelesConf();
				nivel.setIdNivel(getMaxID(LoggerNivelesConf.class, "idNivel"));
			}
			nivel.setActivo(activo);
			
			guardar(nivel);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al guardar nivel en configuracion de Logger");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#guardarNivel()
	 */
	@Override
	public void guardarNivel() throws FinanMadridException {
		try {
			guardarNivel(null, false);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al agregar un nuevo nivel al Logger");
		}
		
	}


	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#eliminarNivel(java.lang.Long)
	 */
	@Override
	public void eliminarNivel(Long idNivel) throws FinanMadridException, ValidationException {
		try {
			LoggerNivelesConf nivel = (LoggerNivelesConf) findById(idNivel, LoggerNivelesConf.class);
			if (nivel == null) {
				throw new ValidationException("error.validacion","EL nivel "+idNivel+" NO existe");
			}
			
			List<LoggerPaquetesConf> paquetesList = (List<LoggerPaquetesConf>) findByProperty("idNivel", idNivel, LoggerPaquetesConf.class);
			if (!paquetesList.isEmpty()) {
				throw new ValidationException("error.validacion","No es posible eliminar el nivel "+idNivel+" porque mantiene paquetes relacionados");
			}

			List<LoggerProcesosConf> procesosList = (List<LoggerProcesosConf>) findByProperty("idNivel", idNivel, LoggerProcesosConf.class);
			if (!procesosList.isEmpty()) {
				throw new ValidationException("error.validacion","No es posible eliminar el nivel "+idNivel+" porque mantiene procesos relacionados");
			}
			
			eliminar(nivel);
			
		} catch (ValidationException e) {
			throw e;
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al eliminar ");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#consultarNiveles()
	 */
	@Override
	public List<LoggerNivelesConf> consultarNiveles() throws FinanMadridException {
		try {
			return (List<LoggerNivelesConf>) findAll(LoggerNivelesConf.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#consultarPaquetes()
	 */
	@Override
	public List<LoggerPaquetesConf> consultarPaquetes() throws FinanMadridException {
		try {
			return (List<LoggerPaquetesConf>) findAll(LoggerPaquetesConf.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","");
		}
		
	}
	
	@Override
	public List<LoggerProcesosConf> consultarProcesos() throws FinanMadridException {
		try {
			return (List<LoggerProcesosConf>) findAll(LoggerProcesosConf.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","");
		}
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#consultarPaquetes(java.lang.String)
	 */
	@Override
	public List<LoggerPaquetesConf> consultarPaquetes(String nombreCanonico) throws FinanMadridException {
		try {
			return (List<LoggerPaquetesConf>) findByProperty(nombreCanonico, "%"+nombreCanonico+"%", LoggerPaquetesConf.class);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#guardarProceso(java.lang.String, java.lang.String, java.lang.String, java.lang.Long)
	 */
	@Override
	public void guardarProceso(String proceso, String descripcion, String prefijo, Long nivel) throws FinanMadridException {
		try {
			LoggerProcesosConf loggerProceso = (LoggerProcesosConf) findUniqueByProperty("proceso", proceso, LoggerProcesosConf.class);
			if (loggerProceso == null ){
				loggerProceso = new LoggerProcesosConf();
			}
			loggerProceso.setProceso(proceso);
			loggerProceso.setDescripcion(descripcion);
			loggerProceso.setPrefijo(prefijo);
			loggerProceso.setIdNivel(nivel);
			guardar(loggerProceso);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al actualizar Logger Singleton");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#eliminarProceso(java.lang.Long)
	 */
	@Override
	public void eliminarProceso(Long idProceso) throws FinanMadridException, ValidationException {
		try {
			LoggerProcesosConf loggerProceso = (LoggerProcesosConf) findById(idProceso, LoggerProcesosConf.class);
			if (loggerProceso == null ){
				throw new ValidationException("error.validacion", "El proceso no se puede eliminar, dado que no existe.");
			}
			eliminar(loggerProceso);
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al actualizar Logger Singleton");
		}
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#activarNivel(java.lang.Long[])
	 */
	@Override
	public void activarNivel(Long... niveles) throws FinanMadridException {
		try {
			List<LoggerNivelesConf> nivelesList = (List<LoggerNivelesConf>) findAll(LoggerNivelesConf.class);
			for (LoggerNivelesConf nivel : nivelesList) {
				if (ArrayUtils.contains(niveles, nivel.getIdNivel())) {
					nivel.setActivo(true);	
				} else {
					nivel.setActivo(false);
				}
				guardar(nivel);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al activar nivel en configuracion de Logger");
		}		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#desactivarNivel(java.lang.Long[])
	 */
	@Override
	public void desactivarNivel(Long... niveles) throws FinanMadridException {
		try {
			for (Long idNivel : niveles) {
				LoggerNivelesConf nivel = (LoggerNivelesConf) findById(idNivel, LoggerNivelesConf.class);
				nivel.setActivo(false);
				guardar(nivel);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al deactivar nivel en configuracion de Logger");
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.dominio.logger.LoggerService#actualizarLoggerSingleton()
	 */
	@Override
	public void actualizarLoggerSingleton() throws FinanMadridException {
		try {
			logger.setLoggerNivelesList(consultarNiveles());
			logger.setLoggerPaquetesList(consultarPaquetes());
			logger.setLoggerProcesosList(consultarProcesos());
		} catch (Exception e) {
			e.printStackTrace();
			throw new FinanMadridException("error.general","Al actualizar Logger Singleton");
		}
	}

	
	public void setLogger(LoggerNiveles logger) {
		this.logger = logger;
	}



	


	
}
