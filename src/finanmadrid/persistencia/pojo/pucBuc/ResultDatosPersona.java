package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

public class ResultDatosPersona implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8482493559996402782L;
	
	String	bucPuc;
	String	apellPaterno;
	String	apellidoMaterno;
	String	nombre;
	String	fechNac;
	String	sexo;
	String	curp;
	String	rfc;
	String	edoCivil;
	String	regimen;

	String	cveOcupacion;
	String	cvePais;
	
	String	cveEstado;
	String	paisnald;
	String	estadonald;	
	String	tiempoResid;
	String	usuariocrea;
	String	fchcreacion;
	String coderisk;
	String	tipoIncapacidad;
	GeoLocalSucursal	geoLocalSucursal;
	Object  resDocs;
	List <DomiPersona> domicilios;
	Empleo empleo;
	List <Correo> correos;
	List <Telefono> telefonos;
	List<RelacioneWeb> relsWeb;
	List<PaginaWeb> paginasWeb;
	List<TerceroPers> terceros;
	Pep pep;
	
	public Pep getPep() {
		return pep;
	}
	public void setPep(Pep pep) {
		this.pep = pep;
	}
	public List<PaginaWeb> getPaginasWeb() {
		return paginasWeb;
	}
	public void setPaginasWeb(List<PaginaWeb> paginasWeb) {
		this.paginasWeb = paginasWeb;
	}
	public String getBucPuc() {
		return bucPuc;
	}
	public void setBucPuc(String bucPuc) {
		this.bucPuc = bucPuc;
	}
	public String getApellPaterno() {
		return apellPaterno;
	}
	public void setApellPaterno(String apellPaterno) {
		this.apellPaterno = apellPaterno;
	}
	public String getApellidoMaterno() {
		return apellidoMaterno;
	}
	public void setApellidoMaterno(String apellidoMaterno) {
		this.apellidoMaterno = apellidoMaterno;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getFechNac() {
		return fechNac;
	}
	public void setFechNac(String fechNac) {
		this.fechNac = fechNac;
	}
	public String getSexo() {
		return sexo;
	}
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getEdoCivil() {
		return edoCivil;
	}
	public void setEdoCivil(String edoCivil) {
		this.edoCivil = edoCivil;
	}
	public String getRegimen() {
		return regimen;
	}
	public void setRegimen(String regimen) {
		this.regimen = regimen;
	}
	public String getCveOcupacion() {
		return cveOcupacion;
	}
	public void setCveOcupacion(String cveOcupacion) {
		this.cveOcupacion = cveOcupacion;
	}
	public String getCvePais() {
		return cvePais;
	}
	public void setCvePais(String cvePais) {
		this.cvePais = cvePais;
	}
	public String getCveEstado() {
		return cveEstado;
	}
	public void setCveEstado(String cveEstado) {
		this.cveEstado = cveEstado;
	}
	public String getPaisnald() {
		return paisnald;
	}
	public void setPaisnald(String paisnald) {
		this.paisnald = paisnald;
	}
	public String getEstadonald() {
		return estadonald;
	}
	public void setEstadonald(String estadonald) {
		this.estadonald = estadonald;
	}
	public String getTiempoResid() {
		return tiempoResid;
	}
	public void setTiempoResid(String tiempoResid) {
		this.tiempoResid = tiempoResid;
	}
	public String getUsuariocrea() {
		return usuariocrea;
	}
	public void setUsuariocrea(String usuariocrea) {
		this.usuariocrea = usuariocrea;
	}
	public String getFchcreacion() {
		return fchcreacion;
	}
	public void setFchcreacion(String fchcreacion) {
		this.fchcreacion = fchcreacion;
	}
	public String getCoderisk() {
		return coderisk;
	}
	public void setCoderisk(String coderisk) {
		this.coderisk = coderisk;
	}
	public String getTipoIncapacidad() {
		return tipoIncapacidad;
	}
	public void setTipoIncapacidad(String tipoIncapacidad) {
		this.tipoIncapacidad = tipoIncapacidad;
	}
	public GeoLocalSucursal getGeoLocalSucursal() {
		return geoLocalSucursal;
	}
	public void setGeoLocalSucursal(GeoLocalSucursal geoLocalSucursal) {
		this.geoLocalSucursal = geoLocalSucursal;
	}
	public Object getResDocs() {
		return resDocs;
	}
	public void setResDocs(Object resDocs) {
		this.resDocs = resDocs;
	}
	public List<DomiPersona> getDomicilios() {
		return domicilios;
	}
	public void setDomicilios(List<DomiPersona> domicilios) {
		this.domicilios = domicilios;
	}
	public Empleo getEmpleo() {
		return empleo;
	}
	public void setEmpleo(Empleo empleo) {
		this.empleo = empleo;
	}
	public List<Correo> getCorreos() {
		return correos;
	}
	public void setCorreos(List<Correo> correos) {
		this.correos = correos;
	}
	public List<Telefono> getTelefonos() {
		return telefonos;
	}
	public void setTelefonos(List<Telefono> telefonos) {
		this.telefonos = telefonos;
	}
	public List<RelacioneWeb> getRelsWeb() {
		return relsWeb;
	}
	public void setRelsWeb(List<RelacioneWeb> relsWeb) {
		this.relsWeb = relsWeb;
	}
	public List<TerceroPers> getTerceros() {
		return terceros;
	}
	public void setTerceros(List<TerceroPers> terceros) {
		this.terceros = terceros;
	}
	@Override
	public String toString() {
		return "ResultDatosPersona ["
				+ (bucPuc != null ? "bucPuc=" + bucPuc + ", " : "")
				+ (apellPaterno != null ? "apellPaterno=" + apellPaterno + ", "
						: "")
				+ (apellidoMaterno != null ? "apellidoMaterno="
						+ apellidoMaterno + ", " : "")
				+ (nombre != null ? "nombre=" + nombre + ", " : "")
				+ (fechNac != null ? "fechNac=" + fechNac + ", " : "")
				+ (sexo != null ? "sexo=" + sexo + ", " : "")
				+ (curp != null ? "curp=" + curp + ", " : "")
				+ (rfc != null ? "rfc=" + rfc + ", " : "")
				+ (edoCivil != null ? "edoCivil=" + edoCivil + ", " : "")
				+ (regimen != null ? "regimen=" + regimen + ", " : "")
				+ (cveOcupacion != null ? "cveOcupacion=" + cveOcupacion + ", "
						: "")
				+ (cvePais != null ? "cvePais=" + cvePais + ", " : "")
				+ (cveEstado != null ? "cveEstado=" + cveEstado + ", " : "")
				+ (paisnald != null ? "paisnald=" + paisnald + ", " : "")
				+ (estadonald != null ? "estadonald=" + estadonald + ", " : "")
				+ (tiempoResid != null ? "tiempoResid=" + tiempoResid + ", "
						: "")
				+ (usuariocrea != null ? "usuariocrea=" + usuariocrea + ", "
						: "")
				+ (fchcreacion != null ? "fchcreacion=" + fchcreacion + ", "
						: "")
				+ (coderisk != null ? "coderisk=" + coderisk + ", " : "")
				+ (tipoIncapacidad != null ? "tipoIncapacidad="
						+ tipoIncapacidad + ", " : "")
				+ (geoLocalSucursal != null ? "geoLocalSucursal="
						+ geoLocalSucursal + ", " : "")
				+ (resDocs != null ? "resDocs=" + resDocs + ", " : "");
//				+ (domicilios != null ? "domicilios=" + domicilios + ", " : "")
//				+ (empleo != null ? "empleo=" + empleo + ", " : "")
//				+ (correos != null ? "correos=" + correos + ", " : "")
//				+ (telefonos != null ? "telefonos=" + telefonos + ", " : "")
//				+ (relsWeb != null ? "relsWeb=" + relsWeb + ", " : "")
//				+ (paginasWeb != null ? "paginasWeb=" + paginasWeb + ", " : "")
//				+ (terceros != null ? "terceros=" + terceros + ", " : "")
//				+ (pep != null ? "pep=" + pep : "") + "]";
	}
	
	
}

