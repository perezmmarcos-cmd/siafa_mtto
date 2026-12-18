package finanmadrid.persistencia.pojo;

/**
 * RelProveedorDomicilios entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class RelProveedorDomicilios implements java.io.Serializable {

	// Fields

	private RelProveedorDomiciliosId id;

	// Constructors

	/** default constructor */
	public RelProveedorDomicilios() {
	}

	/** full constructor */
	public RelProveedorDomicilios(RelProveedorDomiciliosId id) {
		this.id = id;
	}

	// Property accessors

	public RelProveedorDomiciliosId getId() {
		return this.id;
	}

	public void setId(RelProveedorDomiciliosId id) {
		this.id = id;
	}

}