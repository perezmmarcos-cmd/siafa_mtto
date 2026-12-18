package finanmadrid.persistencia.pojo;

/**
 * RelProveedorTelefonosId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class RelProveedorTelefonosId implements java.io.Serializable {

	// Fields

	private CatProveedores catProveedores;
	private Telefonos telefonos;

	// Constructors

	/** default constructor */
	public RelProveedorTelefonosId() {
	}

	/** full constructor */
	public RelProveedorTelefonosId(CatProveedores catProveedores,
			Telefonos telefonos) {
		this.catProveedores = catProveedores;
		this.telefonos = telefonos;
	}

	// Property accessors

	public CatProveedores getCatProveedores() {
		return this.catProveedores;
	}

	public void setCatProveedores(CatProveedores catProveedores) {
		this.catProveedores = catProveedores;
	}

	public Telefonos getTelefonos() {
		return this.telefonos;
	}

	public void setTelefonos(Telefonos telefonos) {
		this.telefonos = telefonos;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof RelProveedorTelefonosId))
			return false;
		RelProveedorTelefonosId castOther = (RelProveedorTelefonosId) other;

		return ((this.getCatProveedores() == castOther.getCatProveedores()) || (this
				.getCatProveedores() != null
				&& castOther.getCatProveedores() != null && this
				.getCatProveedores().equals(castOther.getCatProveedores())))
				&& ((this.getTelefonos() == castOther.getTelefonos()) || (this
						.getTelefonos() != null
						&& castOther.getTelefonos() != null && this
						.getTelefonos().equals(castOther.getTelefonos())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getCatProveedores() == null ? 0 : this.getCatProveedores()
						.hashCode());
		result = 37 * result
				+ (getTelefonos() == null ? 0 : this.getTelefonos().hashCode());
		return result;
	}

}