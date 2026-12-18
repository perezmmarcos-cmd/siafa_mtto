package finanmadrid.exceptions;

/**
 * 
 * @author amarroqu
 *
 */
public class ValidationException extends Exception {

	private static final long serialVersionUID = 1L;
	
	private String key;
	
	private String args[];
	
	private boolean exito;
	
	public ValidationException(String key, boolean exito) {
		this.key = key;
		this.exito = exito;
	}

	public ValidationException(String key, String... args) {
		this.key = key;
		this.args = args;
	}
	
	public ValidationException(String key, boolean exito, String... args) {
		this.key = key;
		this.exito = exito; 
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
	
	public boolean isExito() {
		return exito;
	}

	public void setExito(boolean exito) {
		this.exito = exito;
	}
	
}