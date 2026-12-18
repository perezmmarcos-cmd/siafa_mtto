package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

public class RptBuroMenBcFmIntfPf implements Serializable{

	private static final long serialVersionUID = 1L;
	
	private Long idOper;
	private String idPeriodo;
	private String idPersona;
	private String cadenaIntf;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getIdPeriodo() {
		return idPeriodo;
	}
	public void setIdPeriodo(String idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	public String getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(String idPersona) {
		this.idPersona = idPersona;
	}
	public String getCadenaIntf() {
		return cadenaIntf;
	}
	public void setCadenaIntf(String cadenaIntf) {
		this.cadenaIntf = cadenaIntf;
	}
	
}
