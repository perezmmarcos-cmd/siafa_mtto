/**
 * 
 */
package finanmadrid.exceptions;

/**
 * @author AMARROQUIN
 *
 */
public class PersistenciaException extends Exception {

	private static final long serialVersionUID = 1L;

	private String key;

	private String args[];

	public PersistenciaException() {
		super();
	}

	public PersistenciaException(Throwable t) {
		super(t);
	}

	public PersistenciaException(String valor) {
		this.key = "error.general";
		this.args = new String[1];
		args[0] = valor;
	}

	public PersistenciaException(String key, String... args) {
		this.key = key;
		this.args = args;
	}

	public PersistenciaException(Throwable t, String key, String... args) {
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
