package finanmadrid.persistencia.pojo;

/**
 * FmatfTCalificacionCarteraId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCalificaBuroConsumoId implements java.io.Serializable {

	// Fields
	private static final long serialVersionUID = 816640094396835138L;
	
	private Integer idOper;
	private Integer idPeriodo;

	// Constructors

	/** default constructor */
	public FmatfTCalificaBuroConsumoId() {
	}

	/** full constructor */
	public FmatfTCalificaBuroConsumoId(Integer idOper, Integer idPeriodo) {
		this.idOper = idOper;
		this.idPeriodo = idPeriodo;
	}

	// Property accessors

	public Integer getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Integer idOper) {
		this.idOper = idOper;
	}

	public Integer getIdPeriodo() {
		return this.idPeriodo;
	}

	public void setIdPeriodo(Integer idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTCalificaBuroConsumoId))
			return false;
		FmatfTCalificaBuroConsumoId castOther = (FmatfTCalificaBuroConsumoId) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this
				.getIdOper() != null && castOther.getIdOper() != null && this
				.getIdOper().equals(castOther.getIdOper())))
				&& ((this.getIdPeriodo() == castOther.getIdPeriodo()) || (this
						.getIdPeriodo() != null
						&& castOther.getIdPeriodo() != null && this
						.getIdPeriodo().equals(castOther.getIdPeriodo())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37 * result
				+ (getIdPeriodo() == null ? 0 : this.getIdPeriodo().hashCode());
		return result;
	}

}