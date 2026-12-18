package org.fmm.archivos;

/**
 * Excepcion que describre errores en el procesamiento de archivos 
 * 
 * @author amarroqu
 * @version 1.0.1 28/07/2015
 * 
 */
@SuppressWarnings("serial")
public class ArchivoException extends Exception {

	public ArchivoException() {
		super();
	}

	public ArchivoException(Throwable t) {
		super(t);
	}

	public ArchivoException(String valor) {
		super(valor);
	}
	
	public ArchivoException(Throwable t, String valor) {
		super(valor,t);
	}
}
