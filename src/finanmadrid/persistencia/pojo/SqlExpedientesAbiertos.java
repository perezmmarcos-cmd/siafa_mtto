package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlExpedientesAbiertos implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Long idOper;
	private String numeroContrato;
	private String nombreCliente;
	private String estatus;
	private String validar; 
	
	public SqlExpedientesAbiertos(Long idOper, String numeroContrato,
			String nombreCliente, String estatus, String validar) {
		super();
		this.idOper = idOper;
		this.numeroContrato = numeroContrato;
		this.nombreCliente = nombreCliente;
		this.estatus = estatus;
		this.validar = validar;
	}
	
	public SqlExpedientesAbiertos() {
	}


	
	
	public String getValidar() {
		return validar;
	}

	public void setValidar(String validar) {
		this.validar = validar;
	}

	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	
}
