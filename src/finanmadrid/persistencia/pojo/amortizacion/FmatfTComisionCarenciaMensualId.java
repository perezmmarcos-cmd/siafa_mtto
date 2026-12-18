package finanmadrid.persistencia.pojo.amortizacion;

/**
 * FmatfTComisionCarenciaMensualId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTComisionCarenciaMensualId  implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = 7228051789963175980L;
	private Long idOper;
	private Integer mes;

	// Constructors

	/** default constructor */
	public FmatfTComisionCarenciaMensualId() {
	}

	/** full constructor */
	public FmatfTComisionCarenciaMensualId(Long idOper, Integer mes) {
		this.idOper = idOper;
		this.mes = mes;
	}

	// Property accessors

	public Long getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Integer getMes() {
		return this.mes;
	}

	public void setMes(Integer mes) {
		this.mes = mes;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTComisionCarenciaMensualId))
			return false;
		FmatfTComisionCarenciaMensualId castOther = (FmatfTComisionCarenciaMensualId) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this
				.getIdOper() != null && castOther.getIdOper() != null && this
				.getIdOper().equals(castOther.getIdOper())))
				&& ((this.getMes() == castOther.getMes()) || (this.getMes() != null
						&& castOther.getMes() != null && this.getMes().equals(
						castOther.getMes())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37 * result
				+ (getMes() == null ? 0 : this.getMes().hashCode());
		return result;
	}

}