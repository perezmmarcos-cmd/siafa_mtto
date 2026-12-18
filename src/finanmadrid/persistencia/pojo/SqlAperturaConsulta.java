package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlAperturaConsulta implements Serializable{
		
	private Long idProsOper;
	private Date fechaSolicitud;
	private String cliente;
	private String prescriptor;
	private Long cveEstatus;
	private String estatus;
	private Long idPersona;
	private Long tipoPersona;
	private Double importeFinanciado;
	private String observaciones;
	private String pendientes;
	
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Date getFechaSolicitud() {
		return fechaSolicitud;
	}
	public void setFechaSolicitud(Date fechaSolicitud) {
		this.fechaSolicitud = fechaSolicitud;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getPrescriptor() {
		return prescriptor;
	}
	public void setPrescriptor(String prescriptor) {
		this.prescriptor = prescriptor;
	}
	public Long getCveEstatus() {
		return cveEstatus;
	}
	public void setCveEstatus(Long cveEstatus) {
		this.cveEstatus = cveEstatus;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public Long getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	public Double getImporteFinanciado() {
		return importeFinanciado;
	}
	public void setImporteFinanciado(Double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}
	public String getObservaciones() {
		return observaciones;
	}
	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	public String getPendientes() {
		return pendientes;
	}
	public void setPendientes(String pendientes) {
		this.pendientes = pendientes;
	}
	
}
