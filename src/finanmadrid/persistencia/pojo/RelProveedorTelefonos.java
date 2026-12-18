package finanmadrid.persistencia.pojo;

/**
 * RelProveedorTelefonos entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class RelProveedorTelefonos implements java.io.Serializable {

	// Fields

	private RelProveedorTelefonosId id;

	// Constructors

	/** default constructor */
	public RelProveedorTelefonos() {
	}

	/** full constructor */
	public RelProveedorTelefonos(RelProveedorTelefonosId id) {
		this.id = id;
	}

	// Property accessors

	public RelProveedorTelefonosId getId() {
		return this.id;
	}

	public void setId(RelProveedorTelefonosId id) {
		this.id = id;
	}

}