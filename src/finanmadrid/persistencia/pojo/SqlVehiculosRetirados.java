package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.beans.apertura.Personable;
import finanmadrid.beans.apertura.VehiculoDescriptivo;
import finanmadrid.comun.dominio.Decora;
import finanmadrid.comun.dominio.parser.Parser;


public class SqlVehiculosRetirados implements Serializable, Personable, VehiculoDescriptivo {

	private static final long serialVersionUID = 1L;

	private String numeroContrato;
	private String marca;
	private String modelo;
	private String anio;
	private String estatus;// 1 y 2
	private Long idOper;
	private Long montoVenta;
	private Long idProsOper;
	private String nombre;
	private String paterno;
	private String materno;
	private Long idStatusRetirado;//venta en garantia y venta definitiva
	private Long idStatusDefinitivo;//venta directa y venta referenciada
	//private Long idProsOperAnterior;
	private String descripcionEstatusDefinitivo;// 3 y 4
	private Date fechaVenta;
	
	public SqlVehiculosRetirados() {

	}

	public SqlVehiculosRetirados(String numeroContrato, String nombreVehiculo,
			String estatus, Long idOper, Long montoVenta, Long idProsOper,
			String nombre, String paterno, String materno,
			Long idStatusRetirado, Long idStatusDefinitivo, Date fechaVenta,
			String marca, String modelo, String anio, String descripcionEstatusDefinitivo) {
		this.numeroContrato = numeroContrato;
		this.marca = marca;
		this.modelo = modelo;
		this.anio = anio;
		this.estatus = estatus;
		this.idOper = idOper;
		this.montoVenta = montoVenta;
		this.idProsOper = idProsOper;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.idStatusRetirado = idStatusRetirado;
		this.idStatusDefinitivo = idStatusDefinitivo;
		//this.idProsOperAnterior = idProsOperAnterior;
		this.descripcionEstatusDefinitivo = descripcionEstatusDefinitivo;
		this.fechaVenta = fechaVenta;
	}
	
	public String getFechaTxt()
	{
	return Parser.shDate(getFechaVenta());
	}

	public String getNombreFull()
	{
	return Decora.getFullName(this);
	}
	
	public String getNombreFullAuto()
	{
	return Decora.getFullNameVehiculo(this);
	}
	
	public Date getFechaVenta() {
		return fechaVenta;
	}

	public void setFechaVenta(Date fechaVenta) {
		this.fechaVenta = fechaVenta;
	}

	public String getDescripcionEstatusDefinitivo() {
		return descripcionEstatusDefinitivo;
	}

	public void setDescripcionEstatusDefinitivo(String descripcionEstatusDefinitivo) {
		this.descripcionEstatusDefinitivo = descripcionEstatusDefinitivo;
	}

	public Long getIdStatusDefinitivo() {
		return idStatusDefinitivo;
	}


	public void setIdStatusDefinitivo(Long idStatusDefinitivo) {
		this.idStatusDefinitivo = idStatusDefinitivo;
	}




	public Long getIdStatusRetirado() {
		return idStatusRetirado;
	}

	public void setIdStatusRetirado(Long idStatusRetirado) {
		this.idStatusRetirado = idStatusRetirado;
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

	public String getAnio() {
		return anio;
	}

	public void setAnio(String anio) {
		this.anio = anio;
	}

	public String getPaterno() {
		return paterno;
	}


	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}


	public String getMaterno() {
		return materno;
	}


	public void setMaterno(String materno) {
		this.materno = materno;
	}


	public Long getMontoVenta() {
		return montoVenta;
	}


	public void setMontoVenta(Long montoVenta) {
		this.montoVenta = montoVenta;
	}


	public Long getIdProsOper() {
		return idProsOper;
	}


	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}


	public Long getIdOper() {
		return idOper;
	}


	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public String getEstatus() {
		return estatus;
	}


	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}


	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	
	
}
