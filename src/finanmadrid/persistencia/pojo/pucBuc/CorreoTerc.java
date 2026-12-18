package finanmadrid.persistencia.pojo.pucBuc;

public class CorreoTerc implements java.io.Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -4287195486427953312L;
	Integer	numcontacto;
	String	email;
	Integer	tipoemail;

	public Integer getNumcontacto() {
		return numcontacto;
	}
	public void setNumcontacto(Integer numcontacto) {
		this.numcontacto = numcontacto;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Integer getTipoemail() {
		return tipoemail;
	}
	public void setTipoemail(Integer tipoemail) {
		this.tipoemail = tipoemail;
	}
	@Override
	public String toString() {
		return "CorreoTerc ["
				+ (numcontacto != null ? "numcontacto=" + numcontacto + ", "
						: "") + (email != null ? "email=" + email + ", " : "")
				+ (tipoemail != null ? "tipoemail=" + tipoemail : "") + "]";
	}

	
}