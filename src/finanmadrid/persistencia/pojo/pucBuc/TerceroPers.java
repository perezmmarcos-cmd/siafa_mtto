package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

public class TerceroPers implements java.io.Serializable {
	
	

	/**
	 * 
	 */
	private static final long serialVersionUID = 6949958903629339242L;
	String	tipoasociado	;
	Integer	actuaxctapropia	;
	Integer	secuencial	;
	String	apellPaterno	;
	String	apellMaterno	;
	String	nombre	;
	Integer	idgenero	;
	String	fchnac	;
	Integer	idpais	;
	Integer	idpaisnacionalidad	;
	Integer	idestado	;
	String	rfc	;
	String	numidentiffiscal	;
	String	curp	;
	String	fiel	;
	String	numpasaporte	;
	String	numdocmigratorio	;
	Integer	residenciaenelpais	;
	Integer	residenciapermtemporal	;
	Integer	aniosresidenpais	;
	Integer	idocupacion	;
	Integer	cveActividadCnbv	;
	String	listanegra	;
	String	fchconslnegra	;
	String	origenlnegra	;
	Integer	idNacExt	;
	Integer	idparentesco	;
	String	estadoextr	;
	Integer	porcentaje	;
	Integer	tipopersona	;
	Integer	tiposociedad	;
	String	consideraproveedor	;
	Integer	id	;
	Object resDocs;
	
	List<DomiPersona> domicilios;
	List<TelefonoTerc> telefonos;
	List<CorreoTerc> correos;
	
	public String getTipoasociado() {
		return tipoasociado;
	}
	public void setTipoasociado(String tipoasociado) {
		this.tipoasociado = tipoasociado;
	}
	public Integer getActuaxctapropia() {
		return actuaxctapropia;
	}
	public void setActuaxctapropia(Integer actuaxctapropia) {
		this.actuaxctapropia = actuaxctapropia;
	}
	public Integer getSecuencial() {
		return secuencial;
	}
	public void setSecuencial(Integer secuencial) {
		this.secuencial = secuencial;
	}
	public String getApellPaterno() {
		return apellPaterno;
	}
	public void setApellPaterno(String apellPaterno) {
		this.apellPaterno = apellPaterno;
	}
	public String getApellMaterno() {
		return apellMaterno;
	}
	public void setApellMaterno(String apellMaterno) {
		this.apellMaterno = apellMaterno;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public Integer getIdgenero() {
		return idgenero;
	}
	public void setIdgenero(Integer idgenero) {
		this.idgenero = idgenero;
	}
	public String getFchnac() {
		return fchnac;
	}
	public void setFchnac(String fchnac) {
		this.fchnac = fchnac;
	}
	public Integer getIdpais() {
		return idpais;
	}
	public void setIdpais(Integer idpais) {
		this.idpais = idpais;
	}
	public Integer getIdpaisnacionalidad() {
		return idpaisnacionalidad;
	}
	public void setIdpaisnacionalidad(Integer idpaisnacionalidad) {
		this.idpaisnacionalidad = idpaisnacionalidad;
	}
	public Integer getIdestado() {
		return idestado;
	}
	public void setIdestado(Integer idestado) {
		this.idestado = idestado;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getNumidentiffiscal() {
		return numidentiffiscal;
	}
	public void setNumidentiffiscal(String numidentiffiscal) {
		this.numidentiffiscal = numidentiffiscal;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	public String getFiel() {
		return fiel;
	}
	public void setFiel(String fiel) {
		this.fiel = fiel;
	}
	public String getNumpasaporte() {
		return numpasaporte;
	}
	public void setNumpasaporte(String numpasaporte) {
		this.numpasaporte = numpasaporte;
	}
	public String getNumdocmigratorio() {
		return numdocmigratorio;
	}
	public void setNumdocmigratorio(String numdocmigratorio) {
		this.numdocmigratorio = numdocmigratorio;
	}
	public Integer getResidenciaenelpais() {
		return residenciaenelpais;
	}
	public void setResidenciaenelpais(Integer residenciaenelpais) {
		this.residenciaenelpais = residenciaenelpais;
	}
	public Integer getResidenciapermtemporal() {
		return residenciapermtemporal;
	}
	public void setResidenciapermtemporal(Integer residenciapermtemporal) {
		this.residenciapermtemporal = residenciapermtemporal;
	}
	public Integer getAniosresidenpais() {
		return aniosresidenpais;
	}
	public void setAniosresidenpais(Integer aniosresidenpais) {
		this.aniosresidenpais = aniosresidenpais;
	}
	public Integer getIdocupacion() {
		return idocupacion;
	}
	public void setIdocupacion(Integer idocupacion) {
		this.idocupacion = idocupacion;
	}
	public Integer getCveActividadCnbv() {
		return cveActividadCnbv;
	}
	public void setCveActividadCnbv(Integer cveActividadCnbv) {
		this.cveActividadCnbv = cveActividadCnbv;
	}
	public String getListanegra() {
		return listanegra;
	}
	public void setListanegra(String listanegra) {
		this.listanegra = listanegra;
	}
	public String getFchconslnegra() {
		return fchconslnegra;
	}
	public void setFchconslnegra(String fchconslnegra) {
		this.fchconslnegra = fchconslnegra;
	}
	public String getOrigenlnegra() {
		return origenlnegra;
	}
	public void setOrigenlnegra(String origenlnegra) {
		this.origenlnegra = origenlnegra;
	}
	public Integer getIdNacExt() {
		return idNacExt;
	}
	public void setIdNacExt(Integer idNacExt) {
		this.idNacExt = idNacExt;
	}
	public Integer getIdparentesco() {
		return idparentesco;
	}
	public void setIdparentesco(Integer idparentesco) {
		this.idparentesco = idparentesco;
	}
	public String getEstadoextr() {
		return estadoextr;
	}
	public void setEstadoextr(String estadoextr) {
		this.estadoextr = estadoextr;
	}
	public Integer getPorcentaje() {
		return porcentaje;
	}
	public void setPorcentaje(Integer porcentaje) {
		this.porcentaje = porcentaje;
	}
	public Integer getTipopersona() {
		return tipopersona;
	}
	public void setTipopersona(Integer tipopersona) {
		this.tipopersona = tipopersona;
	}
	public Integer getTiposociedad() {
		return tiposociedad;
	}
	public void setTiposociedad(Integer tiposociedad) {
		this.tiposociedad = tiposociedad;
	}
	public String getConsideraproveedor() {
		return consideraproveedor;
	}
	public void setConsideraproveedor(String consideraproveedor) {
		this.consideraproveedor = consideraproveedor;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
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
	public List<TelefonoTerc> getTelefonos() {
		return telefonos;
	}
	public void setTelefonos(List<TelefonoTerc> telefonos) {
		this.telefonos = telefonos;
	}
	public List<CorreoTerc> getCorreos() {
		return correos;
	}
	public void setCorreos(List<CorreoTerc> correos) {
		this.correos = correos;
	}
	@Override
	public String toString() {
		return "TerceroPers ["
				+ (tipoasociado != null ? "tipoasociado=" + tipoasociado + ", "
						: "")
				+ (actuaxctapropia != null ? "actuaxctapropia="
						+ actuaxctapropia + ", " : "")
				+ (secuencial != null ? "secuencial=" + secuencial + ", " : "")
				+ (apellPaterno != null ? "apellPaterno=" + apellPaterno + ", "
						: "")
				+ (apellMaterno != null ? "apellMaterno=" + apellMaterno + ", "
						: "")
				+ (nombre != null ? "nombre=" + nombre + ", " : "")
				+ (idgenero != null ? "idgenero=" + idgenero + ", " : "")
				+ (fchnac != null ? "fchnac=" + fchnac + ", " : "")
				+ (idpais != null ? "idpais=" + idpais + ", " : "")
				+ (idpaisnacionalidad != null ? "idpaisnacionalidad="
						+ idpaisnacionalidad + ", " : "")
				+ (idestado != null ? "idestado=" + idestado + ", " : "")
				+ (rfc != null ? "rfc=" + rfc + ", " : "")
				+ (numidentiffiscal != null ? "numidentiffiscal="
						+ numidentiffiscal + ", " : "")
				+ (curp != null ? "curp=" + curp + ", " : "")
				+ (fiel != null ? "fiel=" + fiel + ", " : "")
				+ (numpasaporte != null ? "numpasaporte=" + numpasaporte + ", "
						: "")
				+ (numdocmigratorio != null ? "numdocmigratorio="
						+ numdocmigratorio + ", " : "")
				+ (residenciaenelpais != null ? "residenciaenelpais="
						+ residenciaenelpais + ", " : "")
				+ (residenciapermtemporal != null ? "residenciapermtemporal="
						+ residenciapermtemporal + ", " : "")
				+ (aniosresidenpais != null ? "aniosresidenpais="
						+ aniosresidenpais + ", " : "")
				+ (idocupacion != null ? "idocupacion=" + idocupacion + ", "
						: "")
				+ (cveActividadCnbv != null ? "cveActividadCnbv="
						+ cveActividadCnbv + ", " : "")
				+ (listanegra != null ? "listanegra=" + listanegra + ", " : "")
				+ (fchconslnegra != null ? "fchconslnegra=" + fchconslnegra
						+ ", " : "")
				+ (origenlnegra != null ? "origenlnegra=" + origenlnegra + ", "
						: "")
				+ (idNacExt != null ? "idNacExt=" + idNacExt + ", " : "")
				+ (idparentesco != null ? "idparentesco=" + idparentesco + ", "
						: "")
				+ (estadoextr != null ? "estadoextr=" + estadoextr + ", " : "")
				+ (porcentaje != null ? "porcentaje=" + porcentaje + ", " : "")
				+ (tipopersona != null ? "tipopersona=" + tipopersona + ", "
						: "")
				+ (tiposociedad != null ? "tiposociedad=" + tiposociedad + ", "
						: "")
				+ (consideraproveedor != null ? "consideraproveedor="
						+ consideraproveedor + ", " : "")
				+ (id != null ? "id=" + id + ", " : "")
				+ (resDocs != null ? "resDocs=" + resDocs + ", " : "")
				+ (domicilios != null ? "domicilios=" + domicilios + ", " : "")
				+ (telefonos != null ? "telefonos=" + telefonos + ", " : "")
				+ (correos != null ? "correos=" + correos : "") + "]";
	}
	

	
}