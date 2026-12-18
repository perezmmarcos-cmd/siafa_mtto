package finanmadrid.persistencia.pojo;

/**
 * FmatfTRefPolizas entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTRefPolizas implements java.io.Serializable {

	// Fields

	private FmatfTRefPolizasId id;
	private String refPoliza;

	// Constructors

	/** default constructor */
	public FmatfTRefPolizas() {
	}

	/** full constructor */
	public FmatfTRefPolizas(FmatfTRefPolizasId id, String refPoliza) {
		this.id = id;
		this.refPoliza = refPoliza;
	}

	// Property accessors

	public FmatfTRefPolizasId getId() {
		return this.id;
	}

	public void setId(FmatfTRefPolizasId id) {
		this.id = id;
	}

	public String getRefPoliza() {
		return this.refPoliza;
	}

	public void setRefPoliza(String refPoliza) {
		this.refPoliza = refPoliza;
	}

}