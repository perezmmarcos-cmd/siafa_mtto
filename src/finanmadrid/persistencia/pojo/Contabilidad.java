package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * Contabilidad entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class Contabilidad implements java.io.Serializable {

	// Fields

	private Long idContabilidad;
	private CatPeriodosContables catPeriodosContables;
	private Date fechaContable;
	private Set<AsientosContables> asientosContableses = new HashSet<AsientosContables>(0);

	// Constructors

	/** default constructor */
	public Contabilidad() {
	}

	/** minimal constructor */
	public Contabilidad(Long idContabilidad) {
		this.idContabilidad = idContabilidad;
	}

	/** full constructor */
	public Contabilidad(Long idContabilidad,
			CatPeriodosContables catPeriodosContables, Date fechaContable,
			Set<AsientosContables> asientosContableses) {
		this.idContabilidad = idContabilidad;
		this.catPeriodosContables = catPeriodosContables;
		this.fechaContable = fechaContable;
		this.asientosContableses = asientosContableses;
	}

	// Property accessors

	public Long getIdContabilidad() {
		return this.idContabilidad;
	}

	public void setIdContabilidad(Long idContabilidad) {
		this.idContabilidad = idContabilidad;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return this.catPeriodosContables;
	}

	public void setCatPeriodosContables(
			CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}

	public Date getFechaContable() {
		return this.fechaContable;
	}

	public void setFechaContable(Date fechaContable) {
		this.fechaContable = fechaContable;
	}

	public Set<AsientosContables> getAsientosContableses() {
		return this.asientosContableses;
	}

	public void setAsientosContableses(Set<AsientosContables> asientosContableses) {
		this.asientosContableses = asientosContableses;
	}

}