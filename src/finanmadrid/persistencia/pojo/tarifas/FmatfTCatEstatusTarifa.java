package finanmadrid.persistencia.pojo.tarifas;

import java.util.HashSet;
import java.util.Set;

/**
 * FmatfTCatEstatusTarifa entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTCatEstatusTarifa implements java.io.Serializable {

	// Fields

	private Long idEstatus;
	private String descripcion;
	private Set<CatTarifas> catTarifases = new HashSet<CatTarifas>(0);

	// Constructors

	/** default constructor */
	public FmatfTCatEstatusTarifa() {
	}

	/** minimal constructor */
	public FmatfTCatEstatusTarifa(Long idEstatus) {
		this.idEstatus = idEstatus;
	}
	
	public FmatfTCatEstatusTarifa(Long idEstatus, String descripcion) {
		this.idEstatus = idEstatus;
		this.descripcion = descripcion;
	}

	/** full constructor */
	public FmatfTCatEstatusTarifa(Long idEstatus, String descripcion, Set<CatTarifas> catTarifases) {
		this.idEstatus = idEstatus;
		this.descripcion = descripcion;
		this.catTarifases = catTarifases;
	}

	// Property accessors

	public Long getIdEstatus() {
		return this.idEstatus;
	}

	public void setIdEstatus(Long idEstatus) {
		this.idEstatus = idEstatus;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Set<CatTarifas> getCatTarifases() {
		return this.catTarifases;
	}

	public void setCatTarifases(Set<CatTarifas> catTarifases) {
		this.catTarifases = catTarifases;
	}

}