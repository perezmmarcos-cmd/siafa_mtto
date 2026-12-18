package finanmadrid.beans.apertura.pdf;

import finanmadrid.bo.VO.ValueObject;

public class SolicitudBuroFaxBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private String idPersona = "";
	private String idProsOper = "";
	private String rol ="";
	//cliente
	private String paterno = "";
	private String materno = "";
	private String nombre = "";
	private String rfc = "";
	//domicilio
	private String calle = "";
	private String numExt = "";
	private String numInt = "";
	private String cp = "";
	private String colonia = "";
	private String cd = "";
	private String edo = "";	
	//telefonos
	private String lada[] = null;
	private String telefono[] = null;
	private String extension[] = null;
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getCd() {
		return cd;
	}
	public void setCd(String cd) {
		this.cd = cd;
	}
	public String getColonia() {
		return colonia;
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}
	public String getEdo() {
		return edo;
	}
	public void setEdo(String edo) {
		this.edo = edo;
	}
	public String[] getExtension() {
		return extension;
	}
	public void setExtension(String[] extension) {
		this.extension = extension;
	}
	public String getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(String idPersona) {
		this.idPersona = idPersona;
	}
	public String[] getLada() {
		return lada;
	}
	public void setLada(String[] lada) {
		this.lada = lada;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getNumExt() {
		return numExt;
	}
	public void setNumExt(String numExt) {
		this.numExt = numExt;
	}
	public String getNumInt() {
		return numInt;
	}
	public void setNumInt(String numInt) {
		this.numInt = numInt;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String[] getTelefono() {
		return telefono;
	}
	public void setTelefono(String[] telefono) {
		this.telefono = telefono;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getRol() {
		return rol;
	}
	public void setRol(String rol) {
		this.rol = rol;
	}
}
