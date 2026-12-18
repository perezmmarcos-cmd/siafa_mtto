package finanmadrid.persistencia.pojo.tarifas;

import java.util.HashSet;
import java.util.Set;

/**
 * CatTipoAutoTarifa entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class CatTipoAutoTarifa implements java.io.Serializable {

	// Fields

	private Long idTipoAutoTarifa;
	private String descripcion;
	private Set<CatTarifas> catTarifases = new HashSet<CatTarifas>(0);

	// Constructors

	/** default constructor */
	public CatTipoAutoTarifa() {
	}

	/** minimal constructor */
	public CatTipoAutoTarifa(Long idTipoAutoTarifa) {
		this.idTipoAutoTarifa = idTipoAutoTarifa;
	}

	/** full constructor */
	public CatTipoAutoTarifa(Long idTipoAutoTarifa, String descripcion,
			Set<CatTarifas> catTarifases) {
		this.idTipoAutoTarifa = idTipoAutoTarifa;
		this.descripcion = descripcion;
		this.catTarifases = catTarifases;
	}

	// Property accessors

	public Long getIdTipoAutoTarifa() {
		return this.idTipoAutoTarifa;
	}

	public void setIdTipoAutoTarifa(Long idTipoAutoTarifa) {
		this.idTipoAutoTarifa = idTipoAutoTarifa;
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