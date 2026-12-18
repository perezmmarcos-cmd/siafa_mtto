package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlDatosClienteVehiculoBeneficia implements Serializable {
	
	private static final long serialVersionUID = 1252917052925498425L;
	
	private Long idProsOper;
	private String contrato;
	private String nombre;
	private String rfc;
	private Long tipoPersona;
	private String fechaInicio;
	private String fechaFin;
	private Long plazo;
	private Double valorVehiculo;
	private Double enganche;
	private Double mensualidad;
	private String serie;
	private String numMotor;
	private String anio;
	private String marca;
	private String modelo;
	private String tipoVehiculo;
	private Double monto;
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public Long getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(Long tipoPersona) {
		this.tipoPersona = tipoPersona;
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
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	public Double getValorVehiculo() {
		return valorVehiculo;
	}
	public void setValorVehiculo(Double valorVehiculo) {
		this.valorVehiculo = valorVehiculo;
	}
	public Double getEnganche() {
		return enganche;
	}
	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}
	public Double getMensualidad() {
		return mensualidad;
	}
	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}
	public String getSerie() {
		return serie;
	}
	public void setSerie(String serie) {
		this.serie = serie;
	}
	public String getNumMotor() {
		return numMotor;
	}
	public void setNumMotor(String numMotor) {
		this.numMotor = numMotor;
	}
	public String getAnio() {
		return anio;
	}
	public void setAnio(String anio) {
		this.anio = anio;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getTipoVehiculo() {
		return tipoVehiculo;
	}
	public void setTipoVehiculo(String tipoVehiculo) {
		this.tipoVehiculo = tipoVehiculo;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	
}
