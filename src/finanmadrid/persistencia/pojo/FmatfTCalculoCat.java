package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCalculoCat entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCalculoCat implements java.io.Serializable {

	// Fields
	private static final long serialVersionUID = 3850215881711889828L;
	private Long idCat;
	private CatPeriodosContables catPeriodosContables;
	private Date fecha;
	private CatUsuarios catUsuarios;
	private Set<FmatfTCalculoCatDetalle> fmatfTCalculoCatDetalles = new HashSet<FmatfTCalculoCatDetalle>(0);

	// Constructors

	/** default constructor */
	public FmatfTCalculoCat() {
	}

	/** minimal constructor */
	public FmatfTCalculoCat(CatPeriodosContables catPeriodosContables, Date fecha, CatUsuarios catUsuarios) {
		this.catPeriodosContables = catPeriodosContables;
		this.fecha = fecha;
		this.catUsuarios = catUsuarios;
	}

	/** full constructor */
	public FmatfTCalculoCat(CatPeriodosContables catPeriodosContables, Date fecha, CatUsuarios catUsuarios, Set<FmatfTCalculoCatDetalle> fmatfTCalculoCatDetalles) {
		this.catPeriodosContables = catPeriodosContables;
		this.fecha = fecha;
		this.catUsuarios = catUsuarios;
		this.fmatfTCalculoCatDetalles = fmatfTCalculoCatDetalles;
	}

	// Property accessors

	public Long getIdCat() {
		return this.idCat;
	}

	public void setIdCat(Long idCat) {
		this.idCat = idCat;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return catPeriodosContables;
	}

	public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}

	public Date getFecha() {
		return this.fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}



	public Set<FmatfTCalculoCatDetalle> getFmatfTCalculoCatDetalles() {
		return this.fmatfTCalculoCatDetalles;
	}

	public void setFmatfTCalculoCatDetalles(Set<FmatfTCalculoCatDetalle> fmatfTCalculoCatDetalles) {
		this.fmatfTCalculoCatDetalles = fmatfTCalculoCatDetalles;
	}

}