package finanmadrid.persistencia.pojo.tarifas;

/**
 * RelTarifaCanalId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class RelTarifaCanalId implements java.io.Serializable {

	// Fields

	private CatTarifas catTarifas;
	private CatCanales catCanales;

	// Constructors

	/** default constructor */
	public RelTarifaCanalId() {
	}

	public RelTarifaCanalId(Long cveTarifa, Long cveCanal) {
		this.catTarifas = new CatTarifas(cveTarifa);
		this.catCanales = new CatCanales(cveCanal);
	}
	/** full constructor */
	public RelTarifaCanalId(CatTarifas catTarifas, CatCanales catCanales) {
		this.catTarifas = catTarifas;
		this.catCanales = catCanales;
	}

	
	// Property accessors

	public CatTarifas getCatTarifas() {
		return this.catTarifas;
	}

	public void setCatTarifas(CatTarifas catTarifas) {
		this.catTarifas = catTarifas;
	}

	public CatCanales getCatCanales() {
		return this.catCanales;
	}

	public void setCatCanales(CatCanales catCanales) {
		this.catCanales = catCanales;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof RelTarifaCanalId))
			return false;
		RelTarifaCanalId castOther = (RelTarifaCanalId) other;

		return ((this.getCatTarifas() == castOther.getCatTarifas()) || (this
				.getCatTarifas() != null
				&& castOther.getCatTarifas() != null && this.getCatTarifas()
				.equals(castOther.getCatTarifas())))
				&& ((this.getCatCanales() == castOther.getCatCanales()) || (this
						.getCatCanales() != null
						&& castOther.getCatCanales() != null && this
						.getCatCanales().equals(castOther.getCatCanales())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getCatTarifas() == null ? 0 : this.getCatTarifas()
						.hashCode());
		result = 37
				* result
				+ (getCatCanales() == null ? 0 : this.getCatCanales()
						.hashCode());
		return result;
	}

}