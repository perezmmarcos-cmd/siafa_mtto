package finanmadrid.persistencia.pojo;

/**
 * VwProspectosTelefono entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwProspectosTelefono implements java.io.Serializable {

	// Fields

	private VwProspectosTelefonoId id;

	// Constructors

	/** default constructor */
	public VwProspectosTelefono() {
	}

	/** full constructor */
	public VwProspectosTelefono(VwProspectosTelefonoId id) {
		this.id = id;
	}

	// Property accessors

	public VwProspectosTelefonoId getId() {
		return this.id;
	}

	public void setId(VwProspectosTelefonoId id) {
		this.id = id;
	}

}