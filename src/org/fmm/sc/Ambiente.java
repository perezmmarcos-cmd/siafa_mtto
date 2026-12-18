package org.fmm.sc;

import java.io.Serializable;

/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
public class Ambiente implements Serializable {

	private Long idAmbiente;
	private String descripcion;
	
	public Ambiente() {
		super();
	}

	public Ambiente(Long idAmbiente) {
		super();
		this.idAmbiente = idAmbiente;
	}

	public Ambiente(Long idAmbiente, String descripcion) {
		super();
		this.idAmbiente = idAmbiente;
		this.descripcion = descripcion;
	}

	public Long getIdAmbiente() {
		return idAmbiente;
	}

	public void setIdAmbiente(Long idAmbiente) {
		this.idAmbiente = idAmbiente;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
