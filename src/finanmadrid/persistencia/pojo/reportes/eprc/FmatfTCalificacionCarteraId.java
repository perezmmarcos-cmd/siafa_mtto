package finanmadrid.persistencia.pojo.reportes.eprc;

/**
 * FmatfTCalificacionCarteraId entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTCalificacionCarteraId implements java.io.Serializable {

	// Fields

	private Integer idOper;
	private Integer idPeriodo;

	// Constructors

	/** default constructor */
	public FmatfTCalificacionCarteraId() {
	}

	/** full constructor */
	public FmatfTCalificacionCarteraId(Integer idOper, Integer idPeriodo) {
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
		if (!(other instanceof FmatfTCalificacionCarteraId))
			return false;
		FmatfTCalificacionCarteraId castOther = (FmatfTCalificacionCarteraId) other;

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