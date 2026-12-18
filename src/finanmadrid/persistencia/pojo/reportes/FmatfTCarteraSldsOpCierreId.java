package finanmadrid.persistencia.pojo.reportes;

/**
 * FmatfTCarteraSldsOpCierreId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCarteraSldsOpCierreId implements java.io.Serializable {

	// Fields

	private Integer idPeriodo;
	private Integer idPropietario;
	private Integer idOper;

	// Constructors

	/** default constructor */
	public FmatfTCarteraSldsOpCierreId() {
	}

	/** full constructor */
	public FmatfTCarteraSldsOpCierreId(Integer idPeriodo,
			Integer idPropietario, Integer idOper) {
		this.idPeriodo = idPeriodo;
		this.idPropietario = idPropietario;
		this.idOper = idOper;
	}

	// Property accessors

	public Integer getIdPeriodo() {
		return this.idPeriodo;
	}

	public void setIdPeriodo(Integer idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Integer getIdPropietario() {
		return this.idPropietario;
	}

	public void setIdPropietario(Integer idPropietario) {
		this.idPropietario = idPropietario;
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
		if (!(other instanceof FmatfTCarteraSldsOpCierreId))
			return false;
		FmatfTCarteraSldsOpCierreId castOther = (FmatfTCarteraSldsOpCierreId) other;

		return ((this.getIdPeriodo() == castOther.getIdPeriodo()) || (this
				.getIdPeriodo() != null && castOther.getIdPeriodo() != null && this
				.getIdPeriodo().equals(castOther.getIdPeriodo())))
				&& ((this.getIdPropietario() == castOther.getIdPropietario()) || (this
						.getIdPropietario() != null
						&& castOther.getIdPropietario() != null && this
						.getIdPropietario()
						.equals(castOther.getIdPropietario())))
				&& ((this.getIdOper() == castOther.getIdOper()) || (this
						.getIdOper() != null && castOther.getIdOper() != null && this
						.getIdOper().equals(castOther.getIdOper())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getIdPeriodo() == null ? 0 : this.getIdPeriodo().hashCode());
		result = 37
				* result
				+ (getIdPropietario() == null ? 0 : this.getIdPropietario()
						.hashCode());
		result = 37 * result
				+ (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		return result;
	}

}