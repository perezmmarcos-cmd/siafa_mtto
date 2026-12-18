package finanmadrid.comun.dominio.buroCredito.autenticacion.elementosRespuesta;

/**
 * FmatfTCatExclusionBcs entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCatExclusionBcs  implements
		java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = -2607582202552298946L;
	private Short codigo;
	private String descripcionExclusion;

	// Constructors

	/** default constructor */
	public FmatfTCatExclusionBcs() {
	}

	/** full constructor */
	public FmatfTCatExclusionBcs(Short codigo, String descripcionExclusion) {
		this.codigo = codigo;
		this.descripcionExclusion = descripcionExclusion;
	}

	// Property accessors

	public Short getCodigo() {
		return this.codigo;
	}

	public void setCodigo(Short codigo) {
		this.codigo = codigo;
	}

	public String getDescripcionExclusion() {
		return this.descripcionExclusion;
	}

	public void setDescripcionExclusion(String descripcionExclusion) {
		this.descripcionExclusion = descripcionExclusion;
	}

}