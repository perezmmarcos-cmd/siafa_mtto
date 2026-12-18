package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author MCHAVEZ	
 * @since 30/07/2019
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteAvales implements Serializable {

	private Long 	solicitud;
	private String 	contrato;
	private String	estatus;
	private String 	nombreAval;
	private String 	paternoAval;
	private String 	maternoAval;
	private String 	fechaNacimiento;
	private String 	rfc;
	private String 	nacionalidad;
	private String 	estadoCivil;
	private String	sexo;
	private String 	direccion;
	private String 	colonia;
	private String 	municipio;
	private String 	estado;
	private String 	cp;
	private String 	propietario;
	private String 	titular;
	
	
	public SqlReporteAvales(){
		super();
	}
	
	public SqlReporteAvales(Long solicitud){
		super();
		this.solicitud = solicitud;
	}

	public SqlReporteAvales(Long solicitud, String contrato, String estatus,
			String nombreAval, String paternoAval, String maternoAval,
			String fechaNacimiento, String rfc, String nacionalidad,
			String estadoCivil, String sexo, String direccion, String colonia,
			String municipio, String estado, String cp, String propietario,
			String titular) {
		super();
		this.solicitud = solicitud;
		this.contrato = contrato;
		this.estatus = estatus;
		this.nombreAval = nombreAval;
		this.paternoAval = paternoAval;
		this.maternoAval = maternoAval;
		this.fechaNacimiento = fechaNacimiento;
		this.rfc = rfc;
		this.nacionalidad = nacionalidad;
		this.estadoCivil = estadoCivil;
		this.sexo = sexo;
		this.direccion = direccion;
		this.colonia = colonia;
		this.municipio = municipio;
		this.estado = estado;
		this.cp = cp;
		this.propietario = propietario;
		this.titular = titular;
	}

	public Long getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public String getNombreAval() {
		return nombreAval;
	}

	public void setNombreAval(String nombreAval) {
		this.nombreAval = nombreAval;
	}

	public String getPaternoAval() {
		return paternoAval;
	}

	public void setPaternoAval(String paternoAval) {
		this.paternoAval = paternoAval;
	}

	public String getMaternoAval() {
		return maternoAval;
	}

	public void setMaternoAval(String maternoAval) {
		this.maternoAval = maternoAval;
	}

	public String getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getRfc() {
		return rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNacionalidad() {
		return nacionalidad;
	}

	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}

	public String getEstadoCivil() {
		return estadoCivil;
	}

	public void setEstadoCivil(String estadoCivil) {
		this.estadoCivil = estadoCivil;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getColonia() {
		return colonia;
	}

	public void setColonia(String colonia) {
		this.colonia = colonia;
	}

	public String getMunicipio() {
		return municipio;
	}

	public void setMunicipio(String municipio) {
		this.municipio = municipio;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getCp() {
		return cp;
	}

	public void setCp(String cp) {
		this.cp = cp;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

}

