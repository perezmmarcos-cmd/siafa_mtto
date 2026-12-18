package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlDatosInscripcion implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private 
		String Nombre,
			   ApellidoPaterno,
			   ApellidoMaterno,
			   Curp,
			   FechaCelebracion,
			   ActoContrato,
			   FechaTerminacion,
			   Plazo,
			   
			   FolioElectronico,
			   DenominacionRazonSocial,
			   marca,
			   modelo, 
			   anio,
			   serie,
			   rfc
			   ;

	private Double MontoMaximo;
	
	public String getFolioElectronico() {
		return FolioElectronico;
	}
	public void setFolioElectronico(String folioElectronico) {
		FolioElectronico = folioElectronico;
	}
	public String getDenominacionRazonSocial() {
		return DenominacionRazonSocial;
	}
	public void setDenominacionRazonSocial(String denominacionRazonSocial) {
		DenominacionRazonSocial = denominacionRazonSocial;
	}
	public String getNombre() {
		return Nombre;
	}
	public void setNombre(String nombre) {
		Nombre = nombre;
	}
	public String getApellidoPaterno() {
		return ApellidoPaterno;
	}
	public void setApellidoPaterno(String apellidoPaterno) {
		ApellidoPaterno = apellidoPaterno;
	}
	public String getApellidoMaterno() {
		return ApellidoMaterno;
	}
	public void setApellidoMaterno(String apellidoMaterno) {
		ApellidoMaterno = apellidoMaterno;
	}
	public String getCurp() {
		return Curp;
	}
	public void setCurp(String curp) {
		Curp = curp;
	}
	public String getFechaCelebracion() {
		return FechaCelebracion;
	}
	public void setFechaCelebracion(String fechaCelebracion) {
		FechaCelebracion = fechaCelebracion;
	}
	public String getActoContrato() {
		return ActoContrato;
	}
	public void setActoContrato(String actoContrato) {
		ActoContrato = actoContrato;
	}
	public String getFechaTerminacion() {
		return FechaTerminacion;
	}
	public void setFechaTerminacion(String fechaTerminacion) {
		FechaTerminacion = fechaTerminacion;
	}
	public String getPlazo() {
		return Plazo;
	}
	public void setPlazo(String plazo) {
		Plazo = plazo;
	}
	public Double getMontoMaximo() {
		return MontoMaximo;
	}
	public void setMontoMaximo(Double montoMaximo) {
		MontoMaximo = montoMaximo;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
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
	public String getSerie() {
		return serie;
	}
	public void setSerie(String serie) {
		this.serie = serie;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	
}
