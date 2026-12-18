/**
 * SapeeException.java  1.0	28/09/2004
 *
 * Copyright 2004 Hildebrando S.A. Todos los derechos reservados.
 */
package org.fmm.logger;

/**
 * Excepcion que describre errores en el registro de logs 
 * 
 * @author amarroqu
 * @version 1.0.0 31/08/2015
 * 
 */
public class LoggerException extends Exception {
	private static final long serialVersionUID = 1L;

	public LoggerException() {
		super();
	}

	public LoggerException(Throwable t) {
		super(t);
	}

	public LoggerException(String valor) {
		super(valor);
	}
}
