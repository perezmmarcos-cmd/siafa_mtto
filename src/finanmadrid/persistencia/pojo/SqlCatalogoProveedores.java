package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlCatalogoProveedores implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private Long idProveedor;
	private String contacto;
	private String nombre;
	private String rfc;
	private String email;
	private String numCuenta;
	private String activo;
	private Long   start;
	private boolean paginado;
	
	
	public Long getStart() {
		return start;
	}
	public void setStart(Long start) {
		this.start = start;
	}
	public boolean isPaginado() {
		return paginado;
	}
	public void setPaginado(boolean paginado) {
		this.paginado = paginado;
	}
	public Long getIdProveedor() {
		return idProveedor;
	}
	public void setIdProveedor(Long idProveedor) {
		this.idProveedor = idProveedor;
	}
	public String getContacto() {
		return contacto;
	}
	public void setContacto(String contacto) {
		this.contacto = contacto;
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
	public String getActivo() {
		return activo;
	}
	public void setActivo(String activo) {
		this.activo = activo;
	}
	
	
}
