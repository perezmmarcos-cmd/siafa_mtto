package finanmadrid.persistencia.pojo;

/**
 * RelComisionistaDomicilios entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class RelComisionistaDomicilios implements java.io.Serializable {

	// Fields

	private RelComisionistaDomiciliosId id;

	// Constructors

	/** default constructor */
	public RelComisionistaDomicilios() {
	}

	public RelComisionistaDomicilios(CatComisionistas catComisionistas, Domicilios domicilios) {
		this.id = new RelComisionistaDomiciliosId(catComisionistas, domicilios);
	}
	
	/** full constructor */
	public RelComisionistaDomicilios(RelComisionistaDomiciliosId id) {
		this.id = id;
	}

	// Property accessors

	public RelComisionistaDomiciliosId getId() {
		return this.id;
	}

	public void setId(RelComisionistaDomiciliosId id) {
		this.id = id;
	}

}