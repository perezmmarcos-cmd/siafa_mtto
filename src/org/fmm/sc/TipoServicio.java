/**
 * 
 */
package org.fmm.sc;

import java.io.Serializable;

/**
 * @author AMARROQUIN
 *
 */
public class TipoServicio implements Serializable {
	
	private static final long serialVersionUID = -3490507430433277815L;

	private Long idTipoServicio;
	private String descripcion;
	
	
	public TipoServicio() {
		super();
	}

	public TipoServicio(Long idTipoServicio) {
		super();
		this.idTipoServicio = idTipoServicio;
	}

	public TipoServicio(Long idTipoServicio, String descripcion) {
		super();
		this.idTipoServicio = idTipoServicio;
		this.descripcion = descripcion;
	}

	public Long getIdTipoServicio() {
		return idTipoServicio;
	}


	public void setIdTipoServicio(Long idTipoServicio) {
		this.idTipoServicio = idTipoServicio;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
