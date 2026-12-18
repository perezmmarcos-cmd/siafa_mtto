package finanmadrid.persistencia.pojo.seguros;


/**
 * FmatfTRelAmortizaSeguro entity. @author MyEclipse Persistence Tools
 */

public class FmatfTRelAmortizaSeguro implements java.io.Serializable {

	private static final long serialVersionUID = 6018638253955943809L;
	
	// Fields
	private FmatfTRelAmortizaSeguroId id;

	// Constructors

	/** default constructor */
	public FmatfTRelAmortizaSeguro() {
	}

	/** full constructor */
	public FmatfTRelAmortizaSeguro(FmatfTRelAmortizaSeguroId id) {
		this.id = id;
	}

	public FmatfTRelAmortizaSeguro(Long idOper, Long numeroRecibo, Long idPolizaSeguros) {
		this.id = new FmatfTRelAmortizaSeguroId(idOper, numeroRecibo, idPolizaSeguros);
	}
	// Property accessors

	public FmatfTRelAmortizaSeguroId getId() {
		return this.id;
	}

	public void setId(FmatfTRelAmortizaSeguroId id) {
		this.id = id;
	}

}