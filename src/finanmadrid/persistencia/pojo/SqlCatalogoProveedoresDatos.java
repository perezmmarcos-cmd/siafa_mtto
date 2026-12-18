package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlCatalogoProveedoresDatos  implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private Long   idProveedor;
	private Long   idAccesorioFinanciado;
	private String nombre;
	private String contacto;
	private String provRfc;
	private String email;
	private String numCuenta;
	private Long   idBanco;
	private Long   cveTipoCalle;
	private String calle;
	private String numeroExt;
	private String numeroInt;
	private String cp;
	private String colonia;
	private Long   cveTipoTelefono;
	private String telefono;
	private String lada;
	private String extension;
	private String nombreCiudad;
	private String nombreEstado;
	private String activo;

	public String getNombreCiudad() {
		return nombreCiudad;
	}
	public void setNombreCiudad(String nombreCiudad) {
		this.nombreCiudad = nombreCiudad;
	}
	public String getNombreEstado() {
		return nombreEstado;
	}
	public void setNombreEstado(String nombreEstado) {
		this.nombreEstado = nombreEstado;
	}
	public Long getIdProveedor() {
		return idProveedor;
	}
	public void setIdProveedor(Long idProveedor) {
		this.idProveedor = idProveedor;
	}
	public Long getIdAccesorioFinanciado() {
		return idAccesorioFinanciado;
	}
	public void setIdAccesorioFinanciado(Long idAccesorioFinanciado) {
		this.idAccesorioFinanciado = idAccesorioFinanciado;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getContacto() {
		return contacto;
	}
	public void setContacto(String contacto) {
		this.contacto = contacto;
	}
	public String getProvRfc() {
		return provRfc;
	}
	public void setProvRfc(String provRfc) {
		this.provRfc = provRfc;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getNumCuenta() {
		return numCuenta;
	}
	public void setNumCuenta(String numCuenta) {
		this.numCuenta = numCuenta;
	}
	public Long getIdBanco() {
		return idBanco;
	}
	public void setIdBanco(Long idBanco) {
		this.idBanco = idBanco;
	}
	public Long getCveTipoCalle() {
		return cveTipoCalle;
	}
	public void setCveTipoCalle(Long cveTipoCalle) {
		this.cveTipoCalle = cveTipoCalle;
	}
	public String getCalle() {
		return calle;
	}
	public void setCalle(String calle) {
		this.calle = calle;
	}
	public String getNumeroExt() {
		return numeroExt;
	}
	public void setNumeroExt(String numeroExt) {
		this.numeroExt = numeroExt;
	}
	public String getNumeroInt() {
		return numeroInt;
	}
	public void setNumeroInt(String numeroInt) {
		this.numeroInt = numeroInt;
	}
	public String getCp() {
		return cp;
	}
	public void setCp(String cp) {
		this.cp = cp;
	}
	public String getColonia() {
		return colonia;
	}
	public void setColonia(String colonia) {
		this.colonia = colonia;
	}
	public Long getCveTipoTelefono() {
		return cveTipoTelefono;
	}
	public void setCveTipoTelefono(Long cveTipoTelefono) {
		this.cveTipoTelefono = cveTipoTelefono;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
	public String getLada() {
		return lada;
	}
	public void setLada(String lada) {
		this.lada = lada;
	}
	public String getExtension() {
		return extension;
	}
	public void setExtension(String extension) {
		this.extension = extension;
	}
	public String getActivo() {
		return activo;
	}
	public void setActivo(String activo) {
		this.activo = activo;
	}
	
}
