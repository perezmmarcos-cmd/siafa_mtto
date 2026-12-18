package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SqlContratosSubPrime implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long   solicitud;
	private String fechaActivacion;
	private String numeroContrato;
	private String cliente;
	private String valorVehiculo;
	private String porcentajeEnganche;
	private Double enganche;
	private String importeFinanciado;
	private String tasa;
	private Long plazo;
	private String proveedor;
	private String oficina;
	
	private String tipoPersonalidad;
	private String unidad;
	private String modelo;
	private String motor;
	
	public SqlContratosSubPrime() {

	}	

	public SqlContratosSubPrime(Long solicitud, String fechaActivacion,
			String numeroContrato, String cliente, String valorVehiculo,
			String porcentajeEnganche, Double enganche,
			String importeFinanciado, String tasa, Long plazo,
			String proveedor, String oficina, String tipoPersonalidad,
			String unidad, String modelo, String motor) {
		super();
		this.solicitud = solicitud;
		this.fechaActivacion = fechaActivacion;
		this.numeroContrato = numeroContrato;
		this.cliente = cliente;
		this.valorVehiculo = valorVehiculo;
		this.porcentajeEnganche = porcentajeEnganche;
		this.enganche = enganche;
		this.importeFinanciado = importeFinanciado;
		this.tasa = tasa;
		this.plazo = plazo;
		this.proveedor = proveedor;
		this.oficina = oficina;
		this.tipoPersonalidad = tipoPersonalidad;
		this.unidad = unidad;
		this.modelo = modelo;
		this.motor = motor;
	}




	public String getValorVehiculo() {
		return valorVehiculo;
	}

	public void setValorVehiculo(String valorVehiculo) {
		this.valorVehiculo = valorVehiculo;
	}

	public String getTasa() {
		return tasa;
	}

	public void setTasa(String tasa) {
		this.tasa = tasa;
	}

	public String getTipoPersonalidad() {
		return tipoPersonalidad;
	}

	public void setTipoPersonalidad(String tipoPersonalidad) {
		this.tipoPersonalidad = tipoPersonalidad;
	}

	public String getUnidad() {
		return unidad;
	}

	public void setUnidad(String unidad) {
		this.unidad = unidad;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getMotor() {
		return motor;
	}

	public void setMotor(String motor) {
		this.motor = motor;
	}

	public String getFechaActivacion() {
		return fechaActivacion;
	}



	public void setFechaActivacion(String fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}



	public Long getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}

	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getCliente() {
		return cliente;
	}

	public void setCliente(String cliente) {
		this.cliente = cliente;
	}


	public String getPorcentajeEnganche() {
		return porcentajeEnganche;
	}

	public void setPorcentajeEnganche(String porcentajeEnganche) {
		this.porcentajeEnganche = porcentajeEnganche;
	}

	public Double getEnganche() {
		return enganche;
	}

	public void setEnganche(Double enganche) {
		this.enganche = enganche;
	}

	public String getImporteFinanciado() {
		return importeFinanciado;
	}


	public void setImporteFinanciado(String importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}


	public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	
	
	
	
	

}
