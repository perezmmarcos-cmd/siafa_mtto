package finanmadrid.persistencia.pojo;

/**
 * EmpresaCarteraSubzona entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class EmpresaCarteraSubzona implements java.io.Serializable {

	// Fields

	private EmpresaCarteraSubzonaId id;

	// Constructors

	/** default constructor */
	public EmpresaCarteraSubzona() {
	}

	/** full constructor */
	public EmpresaCarteraSubzona(EmpresaCarteraSubzonaId id) {
		this.id = id;
	}

	// Property accessors

	public EmpresaCarteraSubzonaId getId() {
		return this.id;
	}

	public void setId(EmpresaCarteraSubzonaId id) {
		this.id = id;
	}

}