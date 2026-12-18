package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SqlSolicitudesSubPrime implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long solicitud;
	private String fechaCapturaSistema;
	private String fechaAsignacionAnalisis;
	private String rfc;
	private String cliente;
	private String prescriptor;
	private String oficina;
	private String asesor;
	private String importeFinanciado;
	private String estatusSolicitud;
	private String marca;
	private String unidad;
	private Long modelo;
	private Long plazo;
	private String porcentajeEnganche;
	private String proveedor;
	
	private String tipoPersonalidad;
	private String valorVehiculo;
	private String planTarifa;
	private String tasa;
	private String tipoSeguro;
	private String formaPago;
	private String nombreAseguradora;
	private String areaInterna;
	private String costoSeguro;
	
	public SqlSolicitudesSubPrime() {

	}
	
	public SqlSolicitudesSubPrime(Long solicitud, String fechaCapturaSistema,
			String fechaAsignacionAnalisis, String rfc, String cliente,
			String prescriptor, String oficina, String asesor,
			String importeFinanciado, String estatusSolicitud, String marca,
			String unidad, Long modelo, Long plazo, String porcentajeEnganche,
			String proveedor, String tipoPersonalidad, String valorVehiculo,
			String planTarifa, String tasa, String tipoSeguro,
			String formaPago, String nombreAseguradora, String areaInterna,
			String costoSeguro) {
		super();
		this.solicitud = solicitud;
		this.fechaCapturaSistema = fechaCapturaSistema;
		this.fechaAsignacionAnalisis = fechaAsignacionAnalisis;
		this.rfc = rfc;
		this.cliente = cliente;
		this.prescriptor = prescriptor;
		this.oficina = oficina;
		this.asesor = asesor;
		this.importeFinanciado = importeFinanciado;
		this.estatusSolicitud = estatusSolicitud;
		this.marca = marca;
		this.unidad = unidad;
		this.modelo = modelo;
		this.plazo = plazo;
		this.porcentajeEnganche = porcentajeEnganche;
		this.proveedor = proveedor;
		this.tipoPersonalidad = tipoPersonalidad;
		this.valorVehiculo = valorVehiculo;
		this.planTarifa = planTarifa;
		this.tasa = tasa;
		this.tipoSeguro = tipoSeguro;
		this.formaPago = formaPago;
		this.nombreAseguradora = nombreAseguradora;
		this.areaInterna = areaInterna;
		this.costoSeguro = costoSeguro;
	}





	public String getTasa() {
		return tasa;
	}

	public void setTasa(String tasa) {
		this.tasa = tasa;
	}
	public String getCostoSeguro() {
		return costoSeguro;
	}

	public void setCostoSeguro(String costoSeguro) {
		this.costoSeguro = costoSeguro;
	}

	public String getTipoPersonalidad() {
		return tipoPersonalidad;
	}


	public void setTipoPersonalidad(String tipoPersonalidad) {
		this.tipoPersonalidad = tipoPersonalidad;
	}


	public String getValorVehiculo() {
		return valorVehiculo;
	}


	public void setValorVehiculo(String valorVehiculo) {
		this.valorVehiculo = valorVehiculo;
	}


	public String getPlanTarifa() {
		return planTarifa;
	}


	public void setPlanTarifa(String planTarifa) {
		this.planTarifa = planTarifa;
	}

	public String getTipoSeguro() {
		return tipoSeguro;
	}


	public void setTipoSeguro(String tipoSeguro) {
		this.tipoSeguro = tipoSeguro;
	}


	public String getFormaPago() {
		return formaPago;
	}


	public void setFormaPago(String formaPago) {
		this.formaPago = formaPago;
	}


	public String getNombreAseguradora() {
		return nombreAseguradora;
	}


	public void setNombreAseguradora(String nombreAseguradora) {
		this.nombreAseguradora = nombreAseguradora;
	}


	public String getAreaInterna() {
		return areaInterna;
	}


	public void setAreaInterna(String areaInterna) {
		this.areaInterna = areaInterna;
	}


	public Long getModelo() {
		return modelo;
	}


	public void setModelo(Long modelo) {
		this.modelo = modelo;
	}

	public Long getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}

	public String getFechaCapturaSistema() {
		return fechaCapturaSistema;
	}

	public void setFechaCapturaSistema(String fechaCapturaSistema) {
		this.fechaCapturaSistema = fechaCapturaSistema;
	}

	public String getFechaAsignacionAnalisis() {
		return fechaAsignacionAnalisis;
	}

	public void setFechaAsignacionAnalisis(String fechaAsignacionAnalisis) {
		this.fechaAsignacionAnalisis = fechaAsignacionAnalisis;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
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

	public String getOficina() {
		return oficina;
	}

	public void setOficina(String oficina) {
		this.oficina = oficina;
	}

	public String getAsesor() {
		return asesor;
	}

	public void setAsesor(String asesor) {
		this.asesor = asesor;
	}
	
	

	public String getImporteFinanciado() {
		return importeFinanciado;
	}

	public void setImporteFinanciado(String importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}

	public String getEstatusSolicitud() {
		return estatusSolicitud;
	}

	public void setEstatusSolicitud(String estatusSolicitud) {
		this.estatusSolicitud = estatusSolicitud;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getUnidad() {
		return unidad;
	}

	public void setUnidad(String unidad) {
		this.unidad = unidad;
	}

		public Long getPlazo() {
		return plazo;
	}

	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}

	public String getPorcentajeEnganche() {
		return porcentajeEnganche;
	}

	public void setPorcentajeEnganche(String porcentajeEnganche) {
		this.porcentajeEnganche = porcentajeEnganche;
	}

	public String getProveedor() {
		return proveedor;
	}

	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}


	
	
	
	

}
