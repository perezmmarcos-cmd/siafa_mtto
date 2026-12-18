package finanmadrid.persistencia.pojo;

/**
 * RelComisionistaTelefonos entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class RelComisionistaTelefonos implements java.io.Serializable {

	// Fields

	private RelComisionistaTelefonosId id;

	// Constructors

	/** default constructor */
	public RelComisionistaTelefonos() {
	}
	public RelComisionistaTelefonos(CatComisionistas catComisionistas, Telefonos telefonos) {
		this.id = new RelComisionistaTelefonosId(catComisionistas, telefonos);
	}
	
	/** full constructor */
	public RelComisionistaTelefonos(RelComisionistaTelefonosId id) {
		this.id = id;
	}

	// Property accessors

	public RelComisionistaTelefonosId getId() {
		return this.id;
	}

	public void setId(RelComisionistaTelefonosId id) {
		this.id = id;
	}

}