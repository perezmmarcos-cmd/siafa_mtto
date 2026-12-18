package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import finanmadrid.persistencia.pojo.SqlReporteScreeningId;

/**
 * @author MCHAVEZ	
 * @since 19/02/2018
 * @version 1.0		Clase pojo encargada de relacionar columnas con propiedades java
 */

@SuppressWarnings("serial") 
public class SqlReporteScreening implements Serializable {

	private SqlReporteScreeningId screeningId;
	private String 	nombre;   
	private String 	rfc;
	private String 	fechaNacimiento;
	private String 	curp;
	private String 	numeroCliente;
	private String 	fechaIngreso;
	private String 	contrato;
	private String 	fechaContrato;
	private String 	descripcion;
	private String  propietario;
	private Long solicitud;
	private String tipoRelacion;
	
	public SqlReporteScreening(){
		super();
	}
	
	public SqlReporteScreening(SqlReporteScreeningId screeningId){
		super();
		this.screeningId = screeningId;
	}

	public SqlReporteScreening(SqlReporteScreeningId screeningId,
			String nombre, String rfc, String fechaNacimiento, String curp,
			String numeroCliente, String fechaIngreso, String contrato,
			String fechaContrato, String descripcion, String propietario) {
		super();
		this.screeningId = screeningId;
		this.nombre = nombre;
		this.rfc = rfc;
		this.fechaNacimiento = fechaNacimiento;
		this.curp = curp;
		this.numeroCliente = numeroCliente;
		this.fechaIngreso = fechaIngreso;
		this.contrato = contrato;
		this.fechaContrato = fechaContrato;
		this.descripcion = descripcion;
		this.propietario = propietario;
	}

	public SqlReporteScreeningId getScreeningId() {
		return screeningId;
	}

	public void setScreeningId(SqlReporteScreeningId screeningId) {
		this.screeningId = screeningId;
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

	public String getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public String getCurp() {
		return curp;
	}

	public void setCurp(String curp) {
		this.curp = curp;
	}

	public String getNumeroCliente() {
		return numeroCliente;
	}

	public void setNumeroCliente(String numeroCliente) {
		this.numeroCliente = numeroCliente;
	}

	public String getFechaIngreso() {
		return fechaIngreso;
	}

	public void setFechaIngreso(String fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public String getFechaContrato() {
		return fechaContrato;
	}

	public void setFechaContrato(String fechaContrato) {
		this.fechaContrato = fechaContrato;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public Long getSolicitud() {
		return solicitud;
	}

	public void setSolicitud(Long solicitud) {
		this.solicitud = solicitud;
	}

	public String getTipoRelacion() {
		return tipoRelacion;
	}

	public void setTipoRelacion(String tipoRelacion) {
		this.tipoRelacion = tipoRelacion;
	}


}

