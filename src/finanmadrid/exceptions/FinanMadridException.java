
package finanmadrid.exceptions;

/**
 * Excepcion general de sistema SIAFA
 * 
 * @author Oliver Murillo Cornejo
 * @version 1.0.0, 19/09/2003
 * 
 * @author amarroqu
 * @version 1.0.1 15/02/2012
 * 
 */
public class FinanMadridException extends Exception {
	private static final long serialVersionUID = 1L;

	private String key;

	private String args[];

	public FinanMadridException() {
		super();
	}

	public FinanMadridException(Throwable t) {
		super(t);
	}

	public FinanMadridException(String valor) {
		this.key = "error.general";
		this.args = new String[1];
		args[0] = valor;
	}

	public FinanMadridException(String key, String... args) {
		this.key = key;
		this.args = args;
	}

	public FinanMadridException(Throwable t, String key, String... args) {
		super(t);
			this.key = key;
			this.args = args;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}

	public String[] getArgs() {
		return args;
	}

	public void setArgs(String[] args) {
		this.args = args;
	}

}
