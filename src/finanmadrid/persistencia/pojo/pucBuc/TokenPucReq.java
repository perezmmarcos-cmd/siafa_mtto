package finanmadrid.persistencia.pojo.pucBuc;

public class TokenPucReq implements java.io.Serializable {
	
	public TokenPucReq() {
	
		// TODO Auto-generated constructor stub
	}
	public TokenPucReq(String user, String password) {
		super();
		this.user = user;
		this.password = password;
	}
	/**
	 * 
	 */
	private static final long serialVersionUID = -8556917987569539532L;
	String user;
	String password;
	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
}
