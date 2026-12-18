package finanmadrid.beans.pld;

public class ConsultaAltoRiesgoPldBean {
	
	private String 	contrato;
	private Long   	idProsOper;
	private Long	estatus; 
	private String 	paternoCliente;
	private String 	maternoCliente;
	private String 	nombreCliente;	
	private String 	fechaActivacion;
	private String 	fechaVencimiento;
	
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getEstatus() {
		return estatus;
	}
	public void setEstatus(Long estatus) {
		this.estatus = estatus;
	}
	public String getPaternoCliente() {
		return paternoCliente;
	}
	public void setPaternoCliente(String paternoCliente) {
		this.paternoCliente = paternoCliente;
	}
	public String getMaternoCliente() {
		return maternoCliente;
	}
	public void setMaternoCliente(String maternoCliente) {
		this.maternoCliente = maternoCliente;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public String getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(String fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

}
