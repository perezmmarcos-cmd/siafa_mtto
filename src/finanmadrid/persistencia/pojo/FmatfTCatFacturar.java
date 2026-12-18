package finanmadrid.persistencia.pojo;

import java.io.Serializable;

/**
 * FmatfTCatFacturar entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatFacturar implements Serializable 
{
	private static final long serialVersionUID = 1L;
	// Fields

	private Long idFacturar;
	private String descripcion;

	// Constructors

	/** default constructor */
	public FmatfTCatFacturar() {
	}


	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	public Long getIdFacturar() {
		return idFacturar;
	}


	public void setIdFacturar(Long idFacturar) {
		this.idFacturar = idFacturar;
	}


	public FmatfTCatFacturar(Long idFacturar, String descripcion) {
		super();
		this.idFacturar = idFacturar;
		this.descripcion = descripcion;
	}

}