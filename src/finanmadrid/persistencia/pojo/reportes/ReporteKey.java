package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

public class ReporteKey implements Serializable {

	private static final long serialVersionUID = -749452827960400037L;
	
	private String contrato;
	private String fechaActivacion;
	private String status;
	private String fechaInicioCredito;
	private String fechaFinCredito;
	private Long   plazoCredito;
	private Double saldoInsoluto;
	private String asesorFmm;
	private String oficina;
	
	private Double plusKey;
	private Long keysFinanciado;
	private String fechaInicioKeys;
	private String cliente;
	private String rfc;
	private String marca;
	private String tipo;
	private String vehiculo;
	private Integer modelo;
	private String correo;
	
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

	public Double getPlusKey() {
		return plusKey;
	}
	public void setPlusKey(Double plusKey) {
		this.plusKey = plusKey;
	}
	public Long getKeysFinanciado() {
		return keysFinanciado;
	}
	public void setKeysFinanciado(Long keysFinanciado) {
		this.keysFinanciado = keysFinanciado;
	}
	public String getFechaInicioKeys() {
		return fechaInicioKeys;
	}
	public void setFechaInicioKeys(String fechaInicioKeys) {
		this.fechaInicioKeys = fechaInicioKeys;
	}
	public Integer getModelo() {
		return modelo;
	}
	public void setModelo(Integer modelo) {
		this.modelo = modelo;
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
	public String getCorreo() {
		return correo;
	}
	public void setCorreo(String correo) {
		this.correo = correo;
	}
	

}