package finanmadrid.persistencia.pojo;

import java.util.HashSet;
import java.util.Set;

/**
 * CatSeguimientoCobranza entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatSeguimientoCobranza implements java.io.Serializable {

	// Fields

	private Short idSeguimiento;
	private String descripcion;
	private Set<AccionesCobranza> accionesCobranzas = new HashSet<AccionesCobranza>(0);

	// Constructors

	/** default constructor */
	public CatSeguimientoCobranza() {
	}

	/** minimal constructor */
	public CatSeguimientoCobranza(Short idSeguimiento) {
		this.idSeguimiento = idSeguimiento;
	}

	/** full constructor */
	public CatSeguimientoCobranza(Short idSeguimiento, String descripcion,
			Set<AccionesCobranza> accionesCobranzas) {
		this.idSeguimiento = idSeguimiento;
		this.descripcion = descripcion;
		this.accionesCobranzas = accionesCobranzas;
	}

	// Property accessors

	public Short getIdSeguimiento() {
		return this.idSeguimiento;
	}

	public void setIdSeguimiento(Short idSeguimiento) {
		this.idSeguimiento = idSeguimiento;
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