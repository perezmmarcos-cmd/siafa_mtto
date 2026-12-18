package finanmadrid.beans.apertura.solicitud.fisica;

import finanmadrid.bo.VO.ValueObject;

public class DomiciliaBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private String status = "";
	private String banco = "";
	private String tCta = "";
	private String nCta = "";
	private String clabe = "";
	public String getBanco() {
		return banco;
	}
	public void setBanco(String banco) {
		this.banco = banco;
	}
	public String getTCta() {
		return tCta;
	}
	public void setTCta(String cta) {
		tCta = cta;
	}
	public String getNCta() {
		return nCta;
	}
	public void setNCta(String cta) {
		nCta = cta;
	}
	public String getClabe() {
		return clabe;
	}
	public void setClabe(String clabe) {
		this.clabe = clabe;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
}
