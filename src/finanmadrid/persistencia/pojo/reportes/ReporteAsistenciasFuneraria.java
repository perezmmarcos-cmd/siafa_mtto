package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

public class ReporteAsistenciasFuneraria implements Serializable {

	
	/**
	 * 
	 */
	private static final long serialVersionUID = -7703384279116475333L;

	private String contrato;
	private String fechaActivacion;
	private String status;
	private String fechaInicioCredito;
	private String fechaFinCredito;
	private Long   plazoCredito;
	private Double saldoInsoluto;
	private String asesorFmm;
	private String oficina;
	
	private Double asistenciaFuneraria;
	private Long   plazoAsistenciaFuneraria;
	private String fechaAsistenciaFuneraria;	
	private String cliente;
	private String rfc;
	private String marca;
	private String tipo;
	private String vehiculo;
	private Integer modelo;
	private String correo;
	
	private String representanteLegal;
	private String cartera;
	
	
	
	public String getRepresentanteLegal() {
		return representanteLegal;
	}
	public void setRepresentanteLegal(String representanteLegal) {
		this.representanteLegal = representanteLegal;
	}
	public String getCartera() {
		return cartera;
	}
	public void setCartera(String cartera) {
		this.cartera = cartera;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getFechaInicioCredito() {
		return fechaInicioCredito;
	}
	public void setFechaInicioCredito(String fechaInicioCredito) {
		this.fechaInicioCredito = fechaInicioCredito;
	}
	public String getFechaFinCredito() {
		return fechaFinCredito;
	}
	public void setFechaFinCredito(String fechaFinCredito) {
		this.fechaFinCredito = fechaFinCredito;
	}
	public Long getPlazoCredito() {
		return plazoCredito;
	}
	public void setPlazoCredito(Long plazoCredito) {
		this.plazoCredito = plazoCredito;
	}
	public Double getSaldoInsoluto() {
		return saldoInsoluto;
	}
	public void setSaldoInsoluto(Double saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}
	public String getAsesorFmm() {
		return asesorFmm;
	}
	public void setAsesorFmm(String asesorFmm) {
		this.asesorFmm = asesorFmm;
	}
	public String getOficina() {
		return oficina;
	}
	public void setOficina(String oficina) {
		this.oficina = oficina;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public String getVehiculo() {
		return vehiculo;
	}
	public void setVehiculo(String vehiculo) {
		this.vehiculo = vehiculo;
	}
	public Integer getModelo() {
		return modelo;
	}
	public void setModelo(Integer modelo) {
		this.modelo = modelo;
	}
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	public Double getAsistenciaFuneraria() {
		return asistenciaFuneraria;
	}
	public void setAsistenciaFuneraria(Double asistenciaFuneraria) {
		this.asistenciaFuneraria = asistenciaFuneraria;
	}
	public Long getPlazoAsistenciaFuneraria() {
		return plazoAsistenciaFuneraria;
	}
	public void setPlazoAsistenciaFuneraria(Long plazoAsistenciaFuneraria) {
		this.plazoAsistenciaFuneraria = plazoAsistenciaFuneraria;
	}
	public String getFechaAsistenciaFuneraria() {
		return fechaAsistenciaFuneraria;
	}
	public void setFechaAsistenciaFuneraria(String fechaAsistenciaFuneraria) {
		this.fechaAsistenciaFuneraria = fechaAsistenciaFuneraria;
	}


	
	

}