package finanmadrid.persistencia.pojo;

/**
 * VwRecibosDia1 entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwRecibosDia1 implements java.io.Serializable {

	// Fields

	private VwRecibosDia1Id id;

	// Constructors

	/** default constructor */
	public VwRecibosDia1() {
	}

	/** full constructor */
	public VwRecibosDia1(VwRecibosDia1Id id) {
		this.id = id;
	}

	// Property accessors

	public VwRecibosDia1Id getId() {
		return this.id;
	}

	public void setId(VwRecibosDia1Id id) {
		this.id = id;
	}

}