package finanmadrid.persistencia.pojo;

/**
 * RelProveedorDomiciliosId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class RelProveedorDomiciliosId implements java.io.Serializable {

	// Fields

	private CatProveedores catProveedores;
	private Domicilios domicilios;

	// Constructors

	/** default constructor */
	public RelProveedorDomiciliosId() {
	}

	/** full constructor */
	public RelProveedorDomiciliosId(CatProveedores catProveedores,
			Domicilios domicilios) {
		this.catProveedores = catProveedores;
		this.domicilios = domicilios;
	}

	// Property accessors

	public CatProveedores getCatProveedores() {
		return this.catProveedores;
	}

	public void setCatProveedores(CatProveedores catProveedores) {
		this.catProveedores = catProveedores;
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
		if (!(other instanceof RelProveedorDomiciliosId))
			return false;
		RelProveedorDomiciliosId castOther = (RelProveedorDomiciliosId) other;

		return ((this.getCatProveedores() == castOther.getCatProveedores()) || (this
				.getCatProveedores() != null
				&& castOther.getCatProveedores() != null && this
				.getCatProveedores().equals(castOther.getCatProveedores())))
				&& ((this.getDomicilios() == castOther.getDomicilios()) || (this
						.getDomicilios() != null
						&& castOther.getDomicilios() != null && this
						.getDomicilios().equals(castOther.getDomicilios())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getCatProveedores() == null ? 0 : this.getCatProveedores()
						.hashCode());
		result = 37
				* result
				+ (getDomicilios() == null ? 0 : this.getDomicilios()
						.hashCode());
		return result;
	}

}