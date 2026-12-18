package finanmadrid.persistencia.pojo.pucBuc;

public class TokenPucRes implements java.io.Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = -1733769766806496536L;
	
	/**
	 * 
	 */
	String 	user;
	String 	token;
	Integer resCodigo;
	String	mensaje;
	
	public String getUser() {
		return user;
	}
	public void setUser(String resUser) {
		this.user = resUser;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String resToken) {
		this.token = resToken;
	}
	public Integer getCodigo() {
		return resCodigo;
	}
	public void setCodigo(Integer resCodigo) {
		this.resCodigo = resCodigo;
	}
	public String getMensaje() {
		return mensaje;
	}
	public void setMensaje(String resMensaje) {
		this.mensaje = resMensaje;
	}
	@Override
	public String toString() {
		return "TokenPucRes [" + (user != null ? "user=" + user + ", " : "")
				+ (token != null ? "token=" + token + ", " : "")
				+ (resCodigo != null ? "resCodigo=" + resCodigo + ", " : "")
				+ (mensaje != null ? "mensaje=" + mensaje : "") + "]";
	}
	
	
}
