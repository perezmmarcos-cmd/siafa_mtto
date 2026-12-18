package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTContingencias entity. @author MyEclipse Persistence Tools
 */

public class FmatfTContingencias implements java.io.Serializable {

	// Fields

	private Short id;
	private String nombre;
	private Date fechaCreacion;
	private Set fmatfTContingenciaDetalles = new HashSet(0);

	// Constructors

	/** default constructor */
	public FmatfTContingencias() {
	}

	/** minimal constructor */
	public FmatfTContingencias(Short id) {
		this.id = id;
	}

	/** full constructor */
	public FmatfTContingencias(Short id, String nombre, Date fechaCreacion,
			Set fmatfTContingenciaDetalles) {
		this.id = id;
		this.nombre = nombre;
		this.fechaCreacion = fechaCreacion;
		this.fmatfTContingenciaDetalles = fmatfTContingenciaDetalles;
	}

	// Property accessors

	public Short getId() {
		return this.id;
	}

	public void setId(Short id) {
		this.id = id;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public Set getFmatfTContingenciaDetalles() {
		return this.fmatfTContingenciaDetalles;
	}

	public void setFmatfTContingenciaDetalles(Set fmatfTContingenciaDetalles) {
		this.fmatfTContingenciaDetalles = fmatfTContingenciaDetalles;
	}

}