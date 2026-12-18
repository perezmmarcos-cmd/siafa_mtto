package finanmadrid.persistencia.pojo.pucBuc;

import java.util.List;

public class DomiPersona implements java.io.Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2762218121747840991L;
	
	Integer	numDireccion	;
	Integer	nacional	;
	Integer	tipoDireccion	;
	Integer	swDefault	;
	Integer	estado	;
	String	numInterior	;
	String	numExterior	;
			
	Integer	arraigo	;
	Integer	arraigomeses	;
	Integer	visitado	;
	String	estadostr	;
	Integer	tipoinmueble	;
	Integer	id	;
	Integer	cvePais	;
			
			
	String	calle	;
	String	codigoPostal	;
	String	colonia	;
	String	ciudadPoblacion	;
	String	delegMunicipio	;
	
	
	public Integer getNumDireccion() {
		return numDireccion;
	}
	public void setNumDireccion(Integer numDireccion) {
		this.numDireccion = numDireccion;
	}
	public Integer getNacional() {
		return nacional;
	}
	public void setNacional(Integer nacional) {
		this.nacional = nacional;
	}
	public Integer getTipoDireccion() {
		return tipoDireccion;
	}
	public void setTipoDireccion(Integer tipoDireccion) {
		this.tipoDireccion = tipoDireccion;
	}
	public Integer getSwDefault() {
		return swDefault;
	}
	public void setSwDefault(Integer swDefault) {
		this.swDefault = swDefault;
	}
	public Integer getEstado() {
		return estado;
	}
	public void setEstado(Integer estado) {
		this.estado = estado;
	}
	
	public String getNumInterior() {
		return numInterior;
	}
	public void setNumInterior(String numInterior) {
		this.numInterior = numInterior;
	}
	public String getNumExterior() {
		return numExterior;
	}
	public void setNumExterior(String numExterior) {
		this.numExterior = numExterior;
	}
	public Integer getArraigo() {
		return arraigo;
	}
	public void setArraigo(Integer arraigo) {
		this.arraigo = arraigo;
	}
	public Integer getArraigomeses() {
		return arraigomeses;
	}
	public void setArraigomeses(Integer arraigomeses) {
		this.arraigomeses = arraigomeses;
	}
	public Integer getVisitado() {
		return visitado;
	}
	public void setVisitado(Integer visitado) {
		this.visitado = visitado;
	}
	public String getEstadostr() {
		return estadostr;
	}
	public void setEstadostr(String estadostr) {
		this.estadostr = estadostr;
	}
	public Integer getTipoinmueble() {
		return tipoinmueble;
	}
	public void setTipoinmueble(Integer tipoinmueble) {
		this.tipoinmueble = tipoinmueble;
	}
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public Integer getCvePais() {
		return cvePais;
	}
	public void setCvePais(Integer cvePais) {
		this.cvePais = cvePais;
	}
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getCodigoPostal() {
		return codigoPostal;
	}
	public void setCodigoPostal(String codigoPostal) {
		this.codigoPostal = codigoPostal;
	}
	public String getColonia() {
		return colonia;
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}
	public String getCiudadPoblacion() {
		return ciudadPoblacion;
	}
	public void setCiudadPoblacion(String ciudadPoblacion) {
		this.ciudadPoblacion = ciudadPoblacion;
	}
	public String getDelegMunicipio() {
		return delegMunicipio;
	}
	public void setDelegMunicipio(String delegMunicipio) {
		this.delegMunicipio = delegMunicipio;
	}
	@Override
	public String toString() {
		return "DomiPersona ["
				+ (numDireccion != null ? "numDireccion=" + numDireccion + ", "
						: "")
				+ (nacional != null ? "nacional=" + nacional + ", " : "")
				+ (tipoDireccion != null ? "tipoDireccion=" + tipoDireccion
						+ ", " : "")
				+ (swDefault != null ? "swDefault=" + swDefault + ", " : "")
				+ (estado != null ? "estado=" + estado + ", " : "")
				+ (numInterior != null ? "numInterior=" + numInterior + ", "
						: "")
				+ (numExterior != null ? "numExterior=" + numExterior + ", "
						: "")
				+ (arraigo != null ? "arraigo=" + arraigo + ", " : "")
				+ (arraigomeses != null ? "arraigomeses=" + arraigomeses + ", "
						: "")
				+ (visitado != null ? "visitado=" + visitado + ", " : "")
				+ (estadostr != null ? "estadostr=" + estadostr + ", " : "")
				+ (tipoinmueble != null ? "tipoinmueble=" + tipoinmueble + ", "
						: "")
				+ (id != null ? "id=" + id + ", " : "")
				+ (cvePais != null ? "cvePais=" + cvePais + ", " : "")
				+ (calle != null ? "calle=" + calle + ", " : "")
				+ (codigoPostal != null ? "codigoPostal=" + codigoPostal + ", "
						: "")
				+ (colonia != null ? "colonia=" + colonia + ", " : "")
				+ (ciudadPoblacion != null ? "ciudadPoblacion="
						+ ciudadPoblacion + ", " : "")
				+ (delegMunicipio != null ? "delegMunicipio=" + delegMunicipio
						: "") + "]";
	}

	
	
}