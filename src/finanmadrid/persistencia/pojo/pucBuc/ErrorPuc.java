package finanmadrid.persistencia.pojo.pucBuc;

public class ErrorPuc implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4242458430445161554L;
	Integer code;
	String message;
	public Integer getCode() {
		return code;
	}
	public void setCode(Integer code) {
		this.code = code;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	@Override
	public String toString() {
		return "ErrorPuc [" + (code != null ? "code=" + code + ", " : "")
				+ (message != null ? "message=" + message : "") + "]";
	}
	
}
