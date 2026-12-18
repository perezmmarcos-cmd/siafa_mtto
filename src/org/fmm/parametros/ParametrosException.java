/**
 * SapeeException.java  1.0	28/09/2004
 *
 * Copyright 2004 Hildebrando S.A. Todos los derechos reservados.
 */
package org.fmm.parametros;

/**
 * Excepcion que describre errores en el registro de logs 
 * 
 * @author amarroqu
 * @version 1.0.0 31/08/2015
 * 
 */
public class ParametrosException extends Exception {
	private static final long serialVersionUID = 1L;

	public ParametrosException() {
		super();
	}

	public ParametrosException(Throwable t) {
		super(t);
	}

	public ParametrosException(String valor) {
		super(valor);
	}
}
