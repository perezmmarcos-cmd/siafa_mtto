package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class VwConsultaEstadoCuentaId implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private String numeroContrato;
	private String rfc;
	private String vehiculo;

	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getVehiculo() {
		return vehiculo;
	}
	public void setVehiculo(String vehiculo) {
		this.vehiculo = vehiculo;
	}

	
	
}
