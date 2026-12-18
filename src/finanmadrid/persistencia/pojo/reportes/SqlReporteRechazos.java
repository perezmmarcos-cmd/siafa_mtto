package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * 
 * @author MCHAVEZ	2/Oct/2015
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteRechazos implements Serializable {

	private Long idBitacoraFormatopago;
	private String contrato;   
	private String cliente;
	private String oficina;
	private String fechaRechazo;
	private String fechaFinal;
	private String duracion;
	private String motivo;
	private String observacion;
	private String asesor;
	private String formalizador;
	private String usuario;
	
	public SqlReporteRechazos(){
		super();
	}
	
	public SqlReporteRechazos(Long idBitacoraFormatopago){
		super();
		this.idBitacoraFormatopago = idBitacoraFormatopago;
	}

	public SqlReporteRechazos(Long idBitacoraFormatopago,
			String contrato, String cliente, String oficina, 
			String fechaRechazo, String motivo, String observacion) {
		super();
		this.idBitacoraFormatopago = idBitacoraFormatopago;
		this.contrato = contrato;
		this.cliente = cliente;
		this.oficina = oficina;
		this.fechaRechazo = fechaRechazo;
		this.motivo = motivo;
		this.observacion = observacion;
	}
	
	public String getFormalizador() {
		return formalizador;
	}

	public void setFormalizador(String formalizador) {
		this.formalizador = formalizador;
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

	public String getFechaRechazo() {
		return fechaRechazo;
	}

	public void setFechaRechazo(String fechaRechazo) {
		this.fechaRechazo = fechaRechazo;
	}

	public String getMotivo() {
		return motivo;
	}

	public void setMotivo(String motivo) {
		this.motivo = motivo;
	}

	public String getObservacion() {
		return observacion;
	}

	public void setObservacion(String observacion) {
		this.observacion = observacion;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

	public String getDuracion() {
		return duracion;
	}

	public void setDuracion(String duracion) {
		this.duracion = duracion;
	}

	public String getAsesor() {
		return asesor;
	}

	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	
}

