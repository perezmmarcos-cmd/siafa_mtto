package finanmadrid.persistencia.pojo;

/**
 * VwProspectosDomicilio entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwProspectosDomicilio implements java.io.Serializable {

	// Fields

	private VwProspectosDomicilioId id;

	// Constructors

	/** default constructor */
	public VwProspectosDomicilio() {
	}

	/** full constructor */
	public VwProspectosDomicilio(VwProspectosDomicilioId id) {
		this.id = id;
	}

	// Property accessors

	public VwProspectosDomicilioId getId() {
		return this.id;
	}

	public void setId(VwProspectosDomicilioId id) {
		this.id = id;
	}

}