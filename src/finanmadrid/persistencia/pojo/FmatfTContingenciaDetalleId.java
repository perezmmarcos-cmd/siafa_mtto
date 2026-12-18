package finanmadrid.persistencia.pojo;

/**
 * FmatfTContingenciaDetalleId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTContingenciaDetalleId implements java.io.Serializable {

	// Fields

	private Short idContingencia;
	private Integer idOper;

	// Constructors

	/** default constructor */
	public FmatfTContingenciaDetalleId() {
	}

	/** full constructor */
	public FmatfTContingenciaDetalleId(Short idContingencia, Integer idOper) {
		this.idContingencia = idContingencia;
		this.idOper = idOper;
	}

	// Property accessors

	public Short getIdContingencia() {
		return this.idContingencia;
	}

	public void setIdContingencia(Short idContingencia) {
		this.idContingencia = idContingencia;
	}

	public Integer getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Integer idOper) {
		this.idOper = idOper;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTContingenciaDetalleId))
			return false;
		FmatfTContingenciaDetalleId castOther = (FmatfTContingenciaDetalleId) other;

		return ((this.getIdContingencia() == castOther.getIdContingencia()) || (this
				.getIdContingencia() != null
				&& castOther.getIdContingencia() != null && this
				.getIdContingencia().equals(castOther.getIdContingencia())))
				&& ((this.getIdOper() == castOther.getIdOper()) || (this
						.getIdOper() != null && castOther.getIdOper() != null && this
						.getIdOper().equals(castOther.getIdOper())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getIdContingencia() == null ? 0 : this.getIdContingencia()
						.hashCode());
		result = 37 * result
				+ (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		return result;
	}

}