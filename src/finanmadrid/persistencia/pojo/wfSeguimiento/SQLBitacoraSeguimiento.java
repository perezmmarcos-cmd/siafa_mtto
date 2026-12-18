package finanmadrid.persistencia.pojo.wfSeguimiento;

import java.util.Date;

/**
 * FmatfTBitacoraSeguimOper entity. @author MyEclipse Persistence Tools
 */

public class SQLBitacoraSeguimiento implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = -6849886116468885920L;
	/**
	 * 
	 */
	private Long idBitacoraSeguimiento;
	private String numeroContrato;
	private Long idProsOper;
	private String cliente;
	private String oficina;
	private Date fechaEstatus;
	private Short idStatusSeguimiento;
	private String statusSeguimiento;
	private String area;
	private Long idCategoriaObs;
	private String categoriaObs;
	private String observacion;
	private Long idUsuario;
	private String usuario;
	
	
	public Long getIdBitacoraSeguimiento() {
		return idBitacoraSeguimiento;
	}
	public void setIdBitacoraSeguimiento(Long idBitacoraSeguimiento) {
		this.idBitacoraSeguimiento = idBitacoraSeguimiento;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	public Date getFechaEstatus() {
		return fechaEstatus;
	}
	public void setFechaEstatus(Date fechaEstatus) {
		this.fechaEstatus = fechaEstatus;
	}
	public Short getIdStatusSeguimiento() {
		return idStatusSeguimiento;
	}
	public void setIdStatusSeguimiento(Short idStatusSeguimiento) {
		this.idStatusSeguimiento = idStatusSeguimiento;
	}
	public String getStatusSeguimiento() {
		return statusSeguimiento;
	}
	public void setStatusSeguimiento(String statusSeguimiento) {
		this.statusSeguimiento = statusSeguimiento;
	}
	public String getArea() {
		return area;
	}
	public void setArea(String area) {
		this.area = area;
	}
	public Long getIdCategoriaObs() {
		return idCategoriaObs;
	}
	public void setIdCategoriaObs(Long idCategoriaObs) {
		this.idCategoriaObs = idCategoriaObs;
	}
	public String getObservacion() {
		return observacion;
	}
	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}
	public Long getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getCategoriaObs() {
		return categoriaObs;
	}
	public void setCategoriaObs(String categoriaObs) {
		this.categoriaObs = categoriaObs;
	}
	
	

}