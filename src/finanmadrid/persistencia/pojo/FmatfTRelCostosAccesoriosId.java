package finanmadrid.persistencia.pojo;

/**
 * FmatfTRelCostosAccesoriosId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTRelCostosAccesoriosId implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = 3471006028506598389L;
	private Long idRelCosto;
	private Long idOpcionAccesorio;

	// Constructors

	/** default constructor */
	public FmatfTRelCostosAccesoriosId() {
	}

	/** full constructor */
	public FmatfTRelCostosAccesoriosId(Long idRelCosto, Long idOpcionAccesorio) {
		this.idRelCosto = idRelCosto;
		this.idOpcionAccesorio = idOpcionAccesorio;
	}

	// Property accessors

	public Long getIdRelCosto() {
		return this.idRelCosto;
	}

	public void setIdRelCosto(Long idRelCosto) {
		this.idRelCosto = idRelCosto;
	}

	public Long getIdOpcionAccesorio() {
		return this.idOpcionAccesorio;
	}

	public void setIdOpcionAccesorio(Long idOpcionAccesorio) {
		this.idOpcionAccesorio = idOpcionAccesorio;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTRelCostosAccesoriosId))
			return false;
		FmatfTRelCostosAccesoriosId castOther = (FmatfTRelCostosAccesoriosId) other;

		return ((this.getIdRelCosto() == castOther.getIdRelCosto()) || (this
				.getIdRelCosto() != null && castOther.getIdRelCosto() != null && this
				.getIdRelCosto().equals(castOther.getIdRelCosto())))
				&& ((this.getIdOpcionAccesorio() == castOther
						.getIdOpcionAccesorio()) || (this
						.getIdOpcionAccesorio() != null
						&& castOther.getIdOpcionAccesorio() != null && this
						.getIdOpcionAccesorio().equals(
								castOther.getIdOpcionAccesorio())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getIdRelCosto() == null ? 0 : this.getIdRelCosto()
						.hashCode());
		result = 37
				* result
				+ (getIdOpcionAccesorio() == null ? 0 : this
						.getIdOpcionAccesorio().hashCode());
		return result;
	}

}