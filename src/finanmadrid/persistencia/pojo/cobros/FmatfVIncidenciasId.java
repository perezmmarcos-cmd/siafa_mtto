package finanmadrid.persistencia.pojo.cobros;


/**
 * FmatfVIncidenciasId entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfVIncidenciasId implements java.io.Serializable {


	// Fields

	private Long numeroRecibo;
	private Long idOper;
	// Constructors

	/** default constructor */
	public FmatfVIncidenciasId() {
	}

	/** full constructor */
	public FmatfVIncidenciasId(Long numeroRecibo, Long idOper) {
		this.numeroRecibo = numeroRecibo;
		this.idOper = idOper;
	}
	// Property accessors

	
	public Long getNumeroRecibo() {
		return this.numeroRecibo;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}


	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfVIncidenciasId))
			return false;
		FmatfVIncidenciasId castOther = (FmatfVIncidenciasId) other;

		return ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this
				.getNumeroRecibo() != null
				&& castOther.getNumeroRecibo() != null && this
				.getNumeroRecibo().equals(castOther.getNumeroRecibo())))
				&& ((this.getIdOper() == castOther.getIdOper()) || (this
						.getIdOper() != null
						&& castOther.getIdOper() != null && this
						.getIdOper().equals(castOther.getIdOper())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo()
						.hashCode());
		result = 37
				* result
				+ (getIdOper() == null ? 0 : this.getIdOper()
						.hashCode());
		return result;
	}

	
}