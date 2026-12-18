package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

public class ReporteServicioAsistencia implements Serializable {

	private static final long serialVersionUID = -749452827960400037L;
	
	private String contrato;
	private String fechaActivacion;
	private String status;
	private String fechaInicioCredito;
	private String fechaFinCredito;
	private Integer plazoCredito;
	private Double saldoInsoluto;
	private String asesorFmm;
	private String oficina;
	private Double montoServicioAsistencia;
	private Integer plazoServicioAsistencia;
	private String servicioAsistenciaFinan;
	private String fechaInicioVigServAsis;
	private String personaJuridica;
	private String nombreCliente;
	private String rfc;
	private String representateLegal;
	private String marca;
	private String tipo;
	private String vehiculo;
	private Integer modelo; 
	private String email;
	
	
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
	public Integer getPlazoCredito() {
		return plazoCredito;
	}
	public void setPlazoCredito(Integer plazoCredito) {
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
	public Double getMontoServicioAsistencia() {
		return montoServicioAsistencia;
	}
	public void setMontoServicioAsistencia(Double montoServicioAsistencia) {
		this.montoServicioAsistencia = montoServicioAsistencia;
	}
	public Integer getPlazoServicioAsistencia() {
		return plazoServicioAsistencia;
	}
	public void setPlazoServicioAsistencia(Integer plazoServicioAsistencia) {
		this.plazoServicioAsistencia = plazoServicioAsistencia;
	}
	public String getServicioAsistenciaFinan() {
		return servicioAsistenciaFinan;
	}
	public void setServicioAsistenciaFinan(String servicioAsistenciaFinan) {
		this.servicioAsistenciaFinan = servicioAsistenciaFinan;
	}
	public String getFechaInicioVigServAsis() {
		return fechaInicioVigServAsis;
	}
	public void setFechaInicioVigServAsis(String fechaInicioVigServAsis) {
		this.fechaInicioVigServAsis = fechaInicioVigServAsis;
	}
	public String getPersonaJuridica() {
		return personaJuridica;
	}
	public void setPersonaJuridica(String personaJuridica) {
		this.personaJuridica = personaJuridica;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getRepresentateLegal() {
		return representateLegal;
	}
	public void setRepresentateLegal(String representateLegal) {
		this.representateLegal = representateLegal;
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
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}

}