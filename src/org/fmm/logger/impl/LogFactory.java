package org.fmm.logger.impl;

import org.fmm.logger.LoggerNiveles;

/**
 * Fabrica de Loggers, para generacion de logs configurados por niveles.
 * 
 * 
 * 
 * @author AMARROQUIN
 * @version 1.0.0
 * @since 2015/10/22
 * 
 */
public final class LogFactory {

	
	private static LoggerNiveles logger;
	

	public static Log getInstance(Class<?> clase) {
		return new LogImpl(clase,logger);
	}
	
	
	public void setLogger(LoggerNiveles logger) {
		LogFactory.logger = logger;
	}
	
}
