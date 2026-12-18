package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlComisionApertura implements Serializable{

	private static final long serialVersionUID = 1L;

	private SqlComisionAperturaId id;
	
	private Double apertura;
	private Double provision;
	

	public SqlComisionAperturaId getId() {
		return id;
	}
	public void setId(SqlComisionAperturaId id) {
		this.id = id;
	}
	public Double getApertura() {
		return apertura;
	}
	public void setApertura(Double apertura) {
		this.apertura = apertura;
	}
	public Double getProvision() {
		return provision;
	}
	public void setProvision(Double provision) {
		this.provision = provision;
	}
	
}
