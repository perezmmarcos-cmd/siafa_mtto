package finanmadrid.beans.comision;

import java.util.Date;



public class ReportePagoComisionistasBean {
	
	private String numeroContrato;
	private String nombreComisionista;
	private Date   fechaActivacion;
	private Double importePago;
	private String nombreCliente;
	private String cveBanco;
	private String fechaPago;
	private Long   tipoPersona;
	
	private Long idPagoComision;
	private Long idOper;
	private Long idComisionista;
	private Long idProsOper;
	

	
	public Date getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getNombreComisionista() {
		return nombreComisionista;
	}
	public void setNombreComisionista(String nombreComisionista) {
		this.nombreComisionista = nombreComisionista;
	}

	public Double getImportePago() {
		return importePago;
	}
	public void setImportePago(Double importePago) {
		this.importePago = importePago;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getCveBanco() {
		return cveBanco;
	}
	public void setCveBanco(String cveBanco) {
		this.cveBanco = cveBanco;
	}
	public String getFechaPago() {
		return fechaPago;
	}
	public void setFechaPago(String fechaPago) {
		this.fechaPago = fechaPago;
	}
	public Long getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	public Long getIdPagoComision() {
		return idPagoComision;
	}
	public void setIdPagoComision(Long idPagoComision) {
		this.idPagoComision = idPagoComision;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdComisionista() {
		return idComisionista;
	}
	public void setIdComisionista(Long idComisionista) {
		this.idComisionista = idComisionista;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
	

}
