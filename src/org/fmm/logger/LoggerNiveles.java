package org.fmm.logger;

import java.util.List;

import org.apache.commons.lang.StringUtils;
import org.fmm.archivos.ArchivoException;
import org.fmm.logger.impl.ProcesosLog;

/**
 * Generacion de logs configurados por niveles.
 * 
 * 
 * @author AMARROQUIN
 * @version 1.0.0
 * @since 2015/10/22
 * 
 */
public abstract class LoggerNiveles {
	
	private List<LoggerNivelesConf> loggerNivelesList;
	private List<LoggerPaquetesConf> loggerPaquetesList;
	private List<LoggerProcesosConf> loggerProcesosList;
	
	
	protected LoggerNiveles(List<LoggerNivelesConf> nivelesList, List<LoggerPaquetesConf> paquetesList, List<LoggerProcesosConf> procesosList) {
		super();
		this.loggerNivelesList = nivelesList;
		this.loggerPaquetesList = paquetesList;
		this.loggerProcesosList = procesosList;
	}

	
	/**
	 * 
	 * @param hojasList
	 * @return
	 * @throws ArchivoException
	 */
	public static LoggerNiveles getInstance(List<LoggerNivelesConf> nivelesList, List<LoggerPaquetesConf> paquetesList, List<LoggerProcesosConf> procesosList) throws LoggerException {
		return new LoggerNiveles(nivelesList,paquetesList,procesosList) {};
	}
	
	
	
	public String imprimirLog(Class<?> clase, String actividad, long time, String usuario) throws LoggerException {
		try {
			RegistroPorNivel registroPorNivel = new RegistroPorNivel();
			if(validarNivel(clase.getCanonicalName())) {
				registroPorNivel.setUsuario(usuario);
				registroPorNivel.setTipoProceso(identificarProceso(actividad));
				registroPorNivel.setMensaje(actividad);
				registroPorNivel.setTime(time);
			}
			return registroPorNivel.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new LoggerException("Error al validar si el log correspondiente a la firma del metodo es imprimible");
		}
	}
	
	public String imprimirLog(Class<?> clase, String actividad, long time, String usuario, String ip) throws LoggerException {
		try {
			RegistroPorNivel registroPorNivel = new RegistroPorNivel();
			if(validarNivel(clase.getCanonicalName())) {
				registroPorNivel.setIp(ip);
				registroPorNivel.setUsuario(usuario);
				registroPorNivel.setTipoProceso(identificarProceso(actividad));
				registroPorNivel.setMensaje(actividad);
				registroPorNivel.setTime(time);
			}
			return registroPorNivel.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new LoggerException("Error al validar si el log correspondiente a la firma del metodo es imprimible");
		}
	}
	
	public String imprimirLog(Class<?> clase, String actividad, String usuario) throws LoggerException {
		try {
			RegistroPorNivel registroPorNivel = new RegistroPorNivel();
			if(validarNivel(clase.getCanonicalName())) {
				registroPorNivel.setUsuario(usuario);
				registroPorNivel.setTipoProceso(identificarProceso(actividad));
				registroPorNivel.setMensaje(actividad);
			}
			return registroPorNivel.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new LoggerException("Error al validar si el log correspondiente a la firma del metodo es imprimible");
		}
	}
	
	public String imprimir(Class<?> clase, String actividad) throws LoggerException {
		try {
			RegistroPorNivel registroPorNivel = new RegistroPorNivel();
			if(validarNivel(clase.getCanonicalName())) {
				registroPorNivel.setTipoProceso(identificarProceso(actividad));
				registroPorNivel.setMensaje(actividad);
			}
			return registroPorNivel.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new LoggerException("Error al validar si el log correspondiente a la firma del metodo es imprimible");
		}
	}
	
	
	public String imprimir(Class<?> clase, String actividad, Long time) throws LoggerException {
		try {
			RegistroPorNivel registroPorNivel = new RegistroPorNivel();
			if(validarNivel(clase.getCanonicalName())) {
				registroPorNivel.setTipoProceso(identificarProceso(actividad));
				registroPorNivel.setMensaje(actividad);
				registroPorNivel.setTime(time);
			}
			return registroPorNivel.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new LoggerException("Error al validar si el log correspondiente a la firma del metodo es imprimible");
		}
	}
	
	public String imprimirLog(Class<?> clase, String actividad, Integer idNivel, Long time) throws LoggerException {
		try {
			RegistroPorNivel registroPorNivel = new RegistroPorNivel();
			if(validarNivel(idNivel)) {
				registroPorNivel.setTipoProceso(identificarProceso(actividad));
				registroPorNivel.setMensaje(actividad);
				registroPorNivel.setTime(time);
			}
			return registroPorNivel.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new LoggerException("Error al validar si el log correspondiente a la firma del metodo es imprimible");
		}
	}
	
	public String imprimirLog(Class<?> clase, String actividad, ProcesosLog proceso) throws LoggerException {
		try {
			RegistroPorNivel registroPorNivel = new RegistroPorNivel();
			if(validarNivel(proceso)) {
				registroPorNivel.setTipoProceso(identificarProceso(actividad));
				registroPorNivel.setMensaje(actividad);
				registroPorNivel.imprimir();
			}
			return registroPorNivel.imprimir();
		} catch (Exception e) {
			e.printStackTrace();
			throw new LoggerException("Al validar si el log correspondiente a la firma del metodo es imprimible");
		}
	}
	
	
	
	private boolean validarNivel(ProcesosLog proceso) throws LoggerException {
		try {
			Long nivel = 1000L;
			if (loggerProcesosList.isEmpty()){
				nivel = 1L;
			} else {
				for(LoggerProcesosConf procesoConf: loggerProcesosList) {
					if (procesoConf.getIdProceso().equals(proceso.getId())) {
						nivel = procesoConf.getIdNivel();
						break;
					}
				}
			}
			return (nivel <= obtenerNivelActivo());
		} catch (Exception e) {
			e.printStackTrace();
			throw new LoggerException("Error al validar si el log correspondiente a la firma del metodo es imprimible");
		}
	}
	
	private boolean validarNivel(String firmaMetodo) throws LoggerException {
		try {
			Long nivel = 1000L;
			
			if (loggerPaquetesList == null || loggerPaquetesList.isEmpty()) {
				nivel = 1L;
			} else {
				while(StringUtils.isNotBlank(firmaMetodo)) {
					
					for(LoggerPaquetesConf nivelDeLog: loggerPaquetesList) {
						
						if (firmaMetodo.equals(nivelDeLog.getNombreCanonico())) {
							nivel = nivelDeLog.getIdNivel();
							break;
						} 
					}
					firmaMetodo = hildebrando.framework.util.StringUtils.quitarUltimo(firmaMetodo);
				}
			}
			return (nivel <= obtenerNivelActivo());
		} catch (Exception e) {
			e.printStackTrace();
			throw new LoggerException("Al validar si el log correspondiente a la firma del metodo es imprimible");
		}
	}
	
		
	
	private boolean validarNivel(Integer nivel) throws LoggerException {
		try {
			return (nivel <= obtenerNivelActivo());
		} catch (Exception e) {
			throw new LoggerException("Error al validar si el log correspondiente a la firma del metodo es imprimible");
		}
	}
	
	
	private Long obtenerNivelActivo() throws LoggerException {
		try {
			Long nivel = 1L;
			if (loggerNivelesList == null || loggerNivelesList.isEmpty()) {
				nivel = 1000L;
			} else {
				for(LoggerNivelesConf nivelDeLog: loggerNivelesList) {
					if (nivelDeLog.getActivo()) {
						nivel = nivelDeLog.getIdNivel();
						break;
					}
				}
			}
			return nivel;
		} catch (Exception e) {
			throw new LoggerException("Error al nivel de log activo");
		}
	}
	
	private String identificarProceso(String metodo) throws LoggerException  {
		try {
			String procesoCad = ""; 
			
			if (loggerProcesosList != null) {
				for (LoggerProcesosConf procesoConf:loggerProcesosList) {
					if (StringUtils.isNotEmpty(procesoConf.getPrefijo())){
						
						String[] prefijosArray = procesoConf.getPrefijo().split(",");

						for (String prefijo : prefijosArray) {
							if(metodo.startsWith(prefijo)){
								procesoCad = procesoConf.getProceso();
							}	
						}
					}
					
				}
			}
			return procesoCad;
		} catch (Exception e) {
			e.printStackTrace();
			throw new LoggerException("Error al identificar que proceso se esta ejecuntado");
		}
		
	}
	

	public void setLoggerNivelesList(List<LoggerNivelesConf> loggerNivelesList) {
		this.loggerNivelesList = loggerNivelesList;
	}

	public void setLoggerPaquetesList(List<LoggerPaquetesConf> loggerPaquetesList) {
		this.loggerPaquetesList = loggerPaquetesList;
	}


	public void setLoggerProcesosList(List<LoggerProcesosConf> loggerProcesosList) {
		this.loggerProcesosList = loggerProcesosList;
	}
	
	
}
