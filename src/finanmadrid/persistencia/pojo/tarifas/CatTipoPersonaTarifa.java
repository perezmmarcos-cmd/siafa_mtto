package finanmadrid.persistencia.pojo.tarifas;

import java.util.HashSet;
import java.util.Set;

/**
 * CatTipoPersonaTarifa entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class CatTipoPersonaTarifa implements java.io.Serializable {

	// Fields

	private Long idTipoPersonaTarifa;
	private String descripcion;
	private Set<CatTarifas> catTarifases = new HashSet<CatTarifas>(0);

	// Constructors

	/** default constructor */
	public CatTipoPersonaTarifa() {
	}

	/** minimal constructor */
	public CatTipoPersonaTarifa(Long idTipoPersonaTarifa) {
		this.idTipoPersonaTarifa = idTipoPersonaTarifa;
	}

	/** full constructor */
	public CatTipoPersonaTarifa(Long idTipoPersonaTarifa, String descripcion,
			Set<CatTarifas> catTarifases) {
		this.idTipoPersonaTarifa = idTipoPersonaTarifa;
		this.descripcion = descripcion;
		this.catTarifases = catTarifases;
	}

	// Property accessors

	public Long getIdTipoPersonaTarifa() {
		return this.idTipoPersonaTarifa;
	}

	public void setIdTipoPersonaTarifa(Long idTipoPersonaTarifa) {
		this.idTipoPersonaTarifa = idTipoPersonaTarifa;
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