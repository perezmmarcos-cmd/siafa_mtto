package finanmadrid.persistencia.pojo;


/**
 * RelComisionistaDomiciliosId entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class RelComisionistaDomiciliosId implements java.io.Serializable {

	// Fields

	private CatComisionistas catComisionistas;
	private Domicilios domicilios;

	// Constructors

	/** default constructor */
	public RelComisionistaDomiciliosId() {
	}

	/** full constructor */
	public RelComisionistaDomiciliosId(CatComisionistas catComisionistas,
			Domicilios domicilios) {
		this.catComisionistas = catComisionistas;
		this.domicilios = domicilios;
	}

	// Property accessors

	public CatComisionistas getCatComisionistas() {
		return this.catComisionistas;
	}

	public void setCatComisionistas(CatComisionistas catComisionistas) {
		this.catComisionistas = catComisionistas;
	}

	public Domicilios getDomicilios() {
		return this.domicilios;
	}

	public void setDomicilios(Domicilios domicilios) {
		this.domicilios = domicilios;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof RelComisionistaDomiciliosId))
			return false;
		RelComisionistaDomiciliosId castOther = (RelComisionistaDomiciliosId) other;

		return ((this.getCatComisionistas() == castOther.getCatComisionistas()) || (this
				.getCatComisionistas() != null
				&& castOther.getCatComisionistas() != null && this
				.getCatComisionistas().equals(castOther.getCatComisionistas())))
				&& ((this.getDomicilios() == castOther.getDomicilios()) || (this
						.getDomicilios() != null
						&& castOther.getDomicilios() != null && this
						.getDomicilios().equals(castOther.getDomicilios())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getCatComisionistas() == null ? 0 : this
						.getCatComisionistas().hashCode());
		result = 37
				* result
				+ (getDomicilios() == null ? 0 : this.getDomicilios()
						.hashCode());
		return result;
	}

}