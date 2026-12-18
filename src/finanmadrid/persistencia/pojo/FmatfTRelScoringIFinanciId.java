package finanmadrid.persistencia.pojo;


/**
 * FmatfTRelScorMercaCambiaId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTRelScoringIFinanciId implements java.io.Serializable {

	private static final long serialVersionUID = 6009878884974788180L;
	
	// Fields
	private Long idScoringPerfil;
	private Long idMcv;

	// Constructors

	/** default constructor */
	public FmatfTRelScoringIFinanciId() {
	}

	/** full constructor */
	public FmatfTRelScoringIFinanciId(Long idScoringPerfil, Long idMcv) {
		this.idScoringPerfil = idScoringPerfil;
		this.idMcv = idMcv;
	}

	// Property accessors

	public Long getIdScoringPerfil() {
		return this.idScoringPerfil;
	}

	public void setIdScoringPerfil(Long idScoringPerfil) {
		this.idScoringPerfil = idScoringPerfil;
	}

	public Long getIdMcv() {
		return this.idMcv;
	}

	public void setIdMcv(Long idMcv) {
		this.idMcv = idMcv;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTRelScoringIFinanciId))
			return false;
		FmatfTRelScoringIFinanciId castOther = (FmatfTRelScoringIFinanciId) other;

		return ((this.getIdScoringPerfil() == castOther.getIdScoringPerfil()) || (this.getIdScoringPerfil() != null && castOther.getIdScoringPerfil() != null && this.getIdScoringPerfil().equals(
				castOther.getIdScoringPerfil())))
				&& ((this.getIdMcv() == castOther.getIdMcv()) || (this.getIdMcv() != null && castOther.getIdMcv() != null && this.getIdMcv().equals(castOther.getIdMcv())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdScoringPerfil() == null ? 0 : this.getIdScoringPerfil().hashCode());
		result = 37 * result + (getIdMcv() == null ? 0 : this.getIdMcv().hashCode());
		return result;
	}

}