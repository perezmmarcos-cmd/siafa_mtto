package finanmadrid.exceptions;

public class UserException extends Exception {

	private static final long serialVersionUID = 1L;
	
	private String key;
	
	public UserException(String key, String mensaje) {
		super(mensaje);
		this.key = key;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}
	
	
	
}
