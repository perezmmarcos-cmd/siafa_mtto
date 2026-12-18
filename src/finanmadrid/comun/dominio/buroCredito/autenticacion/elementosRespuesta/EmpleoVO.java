package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

import java.io.Serializable;
import java.util.Date;

public class EmpleoVO implements Serializable {

	private static final long serialVersionUID = -6651252678099575188L;

	public EmpleoVO() {
		super();
	}

	private String nombrepatronoempresa;
	private String direccion1;
	private String direccion2;
	private String coloniaoPoblacion;
	private String delegacionoMunicipio;
	private String ciudad;
	private String estado;
	private String codigoPostal;
	private String telefono;
	private String extension;
	private String fAX;
	private String cargo;
	private Date fechadeContratacion;
	private String clavedeMonedaSalario;
	private String salario;
	private String baseSalarial;
	private String numerodeEmpleado;
	private Date fechaUltimoDiaEmpleo;
	private Date fechaReporteEmpleo;
	private Date fechaVerificacion;
	private String mododeVerificacion;
	private String pais = "MX";

	public String getNombrepatronoempresa() {
		return nombrepatronoempresa;
	}

	public void setNombrepatronoempresa(String nombrepatronoempresa) {
		this.nombrepatronoempresa = nombrepatronoempresa;
	}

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

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getExtension() {
		return extension;
	}

	public void setExtension(String extension) {
		this.extension = extension;
	}

	public String getFAX() {
		return fAX;
	}

	public void setFAX(String fax) {
		fAX = fax;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public Date getFechadeContratacion() {
		return fechadeContratacion;
	}

	public void setFechadeContratacion(Date fechadeContratacion) {
		this.fechadeContratacion = fechadeContratacion;
	}

	public String getClavedeMonedaSalario() {
		return clavedeMonedaSalario;
	}

	public void setClavedeMonedaSalario(String clavedeMonedaSalario) {
		this.clavedeMonedaSalario = clavedeMonedaSalario;
	}

	public String getSalario() {
		return salario;
	}

	public void setSalario(String salario) {
		this.salario = salario;
	}

	public String getBaseSalarial() {
		return baseSalarial;
	}

	public void setBaseSalarial(String baseSalarial) {
		this.baseSalarial = baseSalarial;
	}

	public String getNumerodeEmpleado() {
		return numerodeEmpleado;
	}

	public void setNumerodeEmpleado(String numerodeEmpleado) {
		this.numerodeEmpleado = numerodeEmpleado;
	}

	public Date getFechaUltimoDiaEmpleo() {
		return fechaUltimoDiaEmpleo;
	}

	public void setFechaUltimoDiaEmpleo(Date fechaUltimoDiaEmpleo) {
		this.fechaUltimoDiaEmpleo = fechaUltimoDiaEmpleo;
	}

	public Date getFechaReporteEmpleo() {
		return fechaReporteEmpleo;
	}

	public void setFechaReporteEmpleo(Date fechaReporteEmpleo) {
		this.fechaReporteEmpleo = fechaReporteEmpleo;
	}

	public Date getFechaVerificacion() {
		return fechaVerificacion;
	}

	public void setFechaVerificacion(Date fechaVerificacion) {
		this.fechaVerificacion = fechaVerificacion;
	}

	public String getMododeVerificacion() {
		return mododeVerificacion;
	}

	public void setMododeVerificacion(String mododeVerificacion) {
		this.mododeVerificacion = mododeVerificacion;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

}
