package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ	30/Sep/2015
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteTiemposRevision implements Serializable {

	private Long idBitacoraFormatopago;
	private String contrato;   
	private String cliente;
	private String oficina;
	private String area;
	private String fechaInicio;
	private String fechaFin;
	private String duracion;
	private String estatus;
	private String formalizador;
	private String motivo;
	
	
	public SqlReporteTiemposRevision(){
		super();
	}
	
	public SqlReporteTiemposRevision(Long idBitacoraFormatopago){
		super();
		this.idBitacoraFormatopago = idBitacoraFormatopago;
	}

	public SqlReporteTiemposRevision(Long idBitacoraFormatopago,
			String contrato, String cliente, String oficina, String area,
			String fechaInicio, String fechaFin, String duracion, String estatus) {
		super();
		this.idBitacoraFormatopago = idBitacoraFormatopago;
		this.contrato = contrato;
		this.cliente = cliente;
		this.oficina = oficina;
		this.area = area;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.duracion = duracion;
		this.estatus = estatus;
	}

	public Long getIdBitacoraFormatopago() {
		return idBitacoraFormatopago;
	}

	public void setIdBitacoraFormatopago(Long idBitacoraFormatopago) {
		this.idBitacoraFormatopago = idBitacoraFormatopago;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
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

	public String getArea() {
		return area;
	}

	public void setArea(String area) {
		this.area = area;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getDuracion() {
		return duracion;
	}

	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getFormalizador() {
		return formalizador;
	}

	public void setFormalizador(String formalizador) {
		this.formalizador = formalizador;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}
	
}

