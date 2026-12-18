package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlAvalFisicoMoralDatos implements Serializable{
	private static final long serialVersionUID = 1L;
	private Long idProsOper;
	private String nombre;
	private String rfc;
	private String calle;
	private String numInt;
	private String numExt;
	private String colonia;
	private String codiP;
	private String ciudad;
	private String estado;
	private String telefono;
	private Long   tipoAccesorio;
	
	public SqlAvalFisicoMoralDatos(){
		
	}
	
	public Long getTipoAccesorio() {
		return tipoAccesorio;
	}
	public void setTipoAccesorio(Long tipoAccesorio) {
		this.tipoAccesorio = tipoAccesorio;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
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
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getNumInt() {
		return numInt;
	}
	public void setNumInt(String numInt) {
		this.numInt = numInt;
	}
	public String getNumExt() {
		return numExt;
	}
	public void setNumExt(String numExt) {
		this.numExt = numExt;
	}
	public String getColonia() {
		return colonia;
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}
	public String getCodiP() {
		return codiP;
	}
	public void setCodiP(String codiP) {
		this.codiP = codiP;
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
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	
}
