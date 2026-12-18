package finanmadrid.persistencia.pojo.pucBuc;

public class Correo implements java.io.Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 3853681077651708679L;
	/**
	 * 
	 */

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
		return "Correo ["
				+ (numcontacto != null ? "numcontacto=" + numcontacto + ", "
						: "") + (email != null ? "email=" + email + ", " : "")
				+ (tipoemail != null ? "tipoemail=" + tipoemail : "") + "]";
	}

	
}