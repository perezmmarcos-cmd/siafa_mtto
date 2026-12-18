package org.fmm.sc;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ServerClientException extends Exception {

	private static final long serialVersionUID = 1L;

	public ServerClientException() {
		super();
	}

	public ServerClientException(Throwable t) {
		super(t);
	}

	public ServerClientException(String valor) {
		super(valor);
	}
	
	public ServerClientException(String valor, Throwable t) {
		super(valor, t);
	}
}
