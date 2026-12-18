package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;
import java.util.Date;

public class DomicilioVO implements Serializable {

	private static final long serialVersionUID = 2861915417292590688L;

	public DomicilioVO() {
		super();
	}

	private String direccion1;
	private String direccion2;
	private String coloniaoPoblacion;
	private String delegacionoMunicipio;
	private String ciudad;
	private String estado;
	private String codigoPostal;
	private Date fechadeResidencia;
	private String telefono;
	private String extencion;
	private String fax;
	private String tipoDomicilio;
	private String domicilioEspecial;
	private Date fechaReportedeDomicilio;

	public String getDireccion1() {
		return direccion1;
	}

	public void setDireccion1(String direccion1) {
		this.direccion1 = direccion1;
	}

	public String getDireccion2() {
		return direccion2;
	}

	public void setDireccion2(String direccion2) {
		this.direccion2 = direccion2;
	}

	public String getColoniaoPoblacion() {
		return coloniaoPoblacion;
	}

	public void setColoniaoPoblacion(String coloniaoPoblacion) {
		this.coloniaoPoblacion = coloniaoPoblacion;
	}

	public String getDelegacionoMunicipio() {
		return delegacionoMunicipio;
	}

	public void setDelegacionoMunicipio(String delegacionoMunicipio) {
		this.delegacionoMunicipio = delegacionoMunicipio;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getCodigoPostal() {
		return codigoPostal;
	}

	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}

	public Date getFechadeResidencia() {
		return fechadeResidencia;
	}

	public void setFechadeResidencia(Date fechadeResidencia) {
		this.fechadeResidencia = fechadeResidencia;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getExtencion() {
		return extencion;
	}

	public void setExtencion(String extencion) {
		this.extencion = extencion;
	}

	public String getFax() {
		return fax;
	}

	public void setFax(String fax) {
		this.fax = fax;
	}

	public String getTipoDomicilio() {
		return tipoDomicilio;
	}

	public void setTipoDomicilio(String tipoDomicilio) {
		this.tipoDomicilio = tipoDomicilio;
	}

	public String getDomicilioEspecial() {
		return domicilioEspecial;
	}

	public void setDomicilioEspecial(String domicilioEspecial) {
		this.domicilioEspecial = domicilioEspecial;
	}

	public Date getFechaReportedeDomicilio() {
		return fechaReportedeDomicilio;
	}

	public void setFechaReportedeDomicilio(Date fechaReportedeDomicilio) {
		this.fechaReportedeDomicilio = fechaReportedeDomicilio;
	}

}
