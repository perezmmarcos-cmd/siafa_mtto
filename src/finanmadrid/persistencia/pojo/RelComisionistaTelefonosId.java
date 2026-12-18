package finanmadrid.persistencia.pojo;


/**
 * RelComisionistaTelefonosId entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class RelComisionistaTelefonosId implements java.io.Serializable {

	// Fields

	private CatComisionistas catComisionistas;
	private Telefonos telefonos;

	// Constructors

	/** default constructor */
	public RelComisionistaTelefonosId() {
	}

	/** full constructor */
	public RelComisionistaTelefonosId(CatComisionistas catComisionistas,
			Telefonos telefonos) {
		this.catComisionistas = catComisionistas;
		this.telefonos = telefonos;
	}

	// Property accessors

	public CatComisionistas getCatComisionistas() {
		return this.catComisionistas;
	}

	public void setCatComisionistas(CatComisionistas catComisionistas) {
		this.catComisionistas = catComisionistas;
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
		if (!(other instanceof RelComisionistaTelefonosId))
			return false;
		RelComisionistaTelefonosId castOther = (RelComisionistaTelefonosId) other;

		return ((this.getCatComisionistas() == castOther.getCatComisionistas()) || (this
				.getCatComisionistas() != null
				&& castOther.getCatComisionistas() != null && this
				.getCatComisionistas().equals(castOther.getCatComisionistas())))
				&& ((this.getTelefonos() == castOther.getTelefonos()) || (this
						.getTelefonos() != null
						&& castOther.getTelefonos() != null && this
						.getTelefonos().equals(castOther.getTelefonos())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getCatComisionistas() == null ? 0 : this
						.getCatComisionistas().hashCode());
		result = 37 * result
				+ (getTelefonos() == null ? 0 : this.getTelefonos().hashCode());
		return result;
	}

}