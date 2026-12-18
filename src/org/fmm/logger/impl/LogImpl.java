package org.fmm.logger.impl;


import org.apache.commons.lang.StringUtils;
import org.apache.commons.logging.LogFactory;
import org.fmm.logger.LoggerNiveles;

/**
 * 
 * @author AMARROQUIN
 * @version 1.0.0
 * @since 2015/10/23
 */
public final class LogImpl implements Log {
	
	private LoggerNiveles logger;
	private org.apache.commons.logging.Log log;
	private Class<?> clase;
	
	protected LogImpl(Class<?> clase, LoggerNiveles logger) {
		this.clase = clase;
		this.logger = logger;
		log = LogFactory.getLog(clase);
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.logger.impl.Log#info(java.lang.String)
	 */
	@Override
	public void info(String mensaje) {
		try {
			if (logger == null) {
				log.warn("org.fmm.logger.LoggerNiveles no esta instanciado y es necesario para el funcionamiento de Logger Finanamdrid");
			} else {
				mensaje = logger.imprimir(clase, mensaje);
				if (StringUtils.isNotBlank(mensaje)) {
					log.info(mensaje);	
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.logger.impl.Log#info(java.lang.String, java.lang.Short)
	 */
	@Override
	public void info(String mensaje, ProcesosLog proceso) {
		try {
			if (logger == null) {
				log.warn("org.fmm.logger.LoggerNiveles no esta instanciado y es necesario para el funcionamiento de Logger Finanamdrid");
			} else {
				mensaje = logger.imprimirLog(clase, mensaje, proceso);
				if (StringUtils.isNotBlank(mensaje)) {
					log.info(mensaje);	
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * (non-Javadoc)
	 * @see org.fmm.logger.impl.Log#info(java.lang.String, java.lang.String)
	 */
	@Override
	public void info(String usuario, String mensaje) {
		try {
			if (logger == null) {
				log.warn("org.fmm.logger.LoggerNiveles no esta instanciado y es necesario para el funcionamiento de Logger Finanamdrid");
			} else {
				mensaje = logger.imprimirLog(clase, mensaje, usuario);
				if (StringUtils.isNotBlank(mensaje)) {
					log.info(mensaje);	
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * (non-Javadoc)
	 * @see org.fmm.logger.impl.Log#info(java.lang.String, java.lang.String, long)
	 */
	@Override
	public void info(String usuario, String mensaje, long tiempo) {
		try {
			if (logger == null) {
				log.warn("org.fmm.logger.LoggerNiveles no esta instanciado y es necesario para el funcionamiento de Logger Finanamdrid");
			} else {
				mensaje = logger.imprimirLog(clase, mensaje, tiempo, usuario);
				if (StringUtils.isNotBlank(mensaje)) {
					log.info(mensaje);	
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.logger.impl.Log#info(java.lang.String, java.lang.String, java.lang.String, long)
	 */
	@Override
	public void info(String ip, String usuario, String mensaje, long tiempo) {
		try {
			if (logger == null) {
				log.warn("org.fmm.logger.LoggerNiveles no esta instanciado y es necesario para el funcionamiento de Logger Finanamdrid");
			} else {
				mensaje = logger.imprimirLog(clase, mensaje, tiempo, usuario, ip);
				if (StringUtils.isNotBlank(mensaje)) {
					log.info(mensaje);	
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.logger.impl.Log#warn(java.lang.String)
	 */
	@Override
	public void warn(String mensaje) {
		try {
			if (logger == null) {
				log.warn("org.fmm.logger.LoggerNiveles no esta instanciado y es necesario para el funcionamiento de Logger Finanamdrid");
			} else {
				mensaje = logger.imprimir(clase, mensaje);
				if (StringUtils.isNotBlank(mensaje)) {
					log.warn(mensaje);	
				}	
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/*
	 * (non-Javadoc)
	 * @see org.fmm.logger.impl.Log#debug(java.lang.String)
	 */
	@Override
	public void debug(String mensaje) {
		try {
			if (logger == null) {
				log.warn("org.fmm.logger.LoggerNiveles no esta instanciado y es necesario para el funcionamiento de Logger Finanamdrid");
			} else {
				mensaje = logger.imprimir(clase, mensaje);
				if (StringUtils.isNotBlank(mensaje)) {
					log.debug(mensaje);	
				}	
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	
	@Override
	public void error(Object arg0) {
		log.error(arg0);	
	}
	
	@Override
	public void error(Object arg0, Throwable te) {
		log.error(arg0,te);	
	}

	@Override
	public void fatal(Object arg0) {
		log.fatal(arg0);
	}

	@Override
	public void trace(Object arg0) {
		log.trace(arg0);
	}


}
