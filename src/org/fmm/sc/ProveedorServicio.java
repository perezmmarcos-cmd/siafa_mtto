package org.fmm.sc;

import java.io.Serializable;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
public class ProveedorServicio implements Serializable {
	
	private Long idProveedor;
	private String descripcion;
	
	public ProveedorServicio() {
		super();
	}

	public ProveedorServicio(Long idProveedor) {
		super();
		this.idProveedor = idProveedor;
	}
	
	public ProveedorServicio(Long idProveedor, String descripcion) {
		super();
		this.idProveedor = idProveedor;
		this.descripcion = descripcion;
	}

	public Long getIdProveedor() {
		return idProveedor;
	}

	public void setIdProveedor(Long idProveedor) {
		this.idProveedor = idProveedor;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}
