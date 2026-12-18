package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatActividadCobranza entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class CatActividadCobranza implements java.io.Serializable {

	// Fields

	private Long idActividad;
	private String descripcion;
	private Set<AccionesCobranza> accionesCobranzas = new HashSet<AccionesCobranza>(0);

	// Constructors

	/** default constructor */
	public CatActividadCobranza() {
	}

	/** minimal constructor */
	public CatActividadCobranza(Long idActividad) {
		this.idActividad = idActividad;
	}

	/** full constructor */
	public CatActividadCobranza(Long idActividad, String descripcion,
			Set<AccionesCobranza> accionesCobranzas) {
		this.idActividad = idActividad;
		this.descripcion = descripcion;
		this.accionesCobranzas = accionesCobranzas;
	}

	// Property accessors

	public Long getIdActividad() {
		return this.idActividad;
	}

	public void setIdActividad(Long idActividad) {
		this.idActividad = idActividad;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<AccionesCobranza> getAccionesCobranzas() {
		return this.accionesCobranzas;
	}

	public void setAccionesCobranzas(Set<AccionesCobranza> accionesCobranzas) {
		this.accionesCobranzas = accionesCobranzas;
	}

}