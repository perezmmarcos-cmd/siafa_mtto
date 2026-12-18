package org.fmm.procesos;

/**
 * Excepcion que describre errores en la ejecución de procesos 
 * 
 * @author amarroquin
 * @version 1.0 22/02/2017
 * 
 */
@SuppressWarnings("serial")
public class ProcesosException extends Exception {

	public ProcesosException() {
		super();
	}

	public ProcesosException(Throwable t) {
		super(t);
	}

	public ProcesosException(String valor) {
		super(valor);
	}
	
	public ProcesosException(Throwable e, String valor) {
		super(valor, e);
	}
}
