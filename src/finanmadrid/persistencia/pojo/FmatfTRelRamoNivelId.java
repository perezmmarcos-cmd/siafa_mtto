package finanmadrid.persistencia.pojo;

/**
 * FmatfTRelRamoNivelId entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTRelRamoNivelId implements java.io.Serializable {

	// Fields

	private Short cveRamo;
	private Long idDatosPerNivel;

	// Constructors

	/** default constructor */
	public FmatfTRelRamoNivelId() {
	}

	/** full constructor */
	public FmatfTRelRamoNivelId(Short cveRamo, Long idDatosPerNivel) {
		this.cveRamo = cveRamo;
		this.idDatosPerNivel = idDatosPerNivel;
	}

	// Property accessors

	public Short getCveRamo() {
		return this.cveRamo;
	}

	public void setCveRamo(Short cveRamo) {
		this.cveRamo = cveRamo;
	}

	public Long getIdDatosPerNivel() {
		return this.idDatosPerNivel;
	}

	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTRelRamoNivelId))
			return false;
		FmatfTRelRamoNivelId castOther = (FmatfTRelRamoNivelId) other;

		return ((this.getCveRamo() == castOther.getCveRamo()) || (this.getCveRamo() != null && castOther.getCveRamo() != null && this.getCveRamo().equals(castOther.getCveRamo())))
				&& ((this.getIdDatosPerNivel() == castOther.getIdDatosPerNivel()) || (this.getIdDatosPerNivel() != null && castOther.getIdDatosPerNivel() != null && this.getIdDatosPerNivel().equals(castOther.getIdDatosPerNivel())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getCveRamo() == null ? 0 : this.getCveRamo().hashCode());
		result = 37 * result + (getIdDatosPerNivel() == null ? 0 : this.getIdDatosPerNivel().hashCode());
		return result;
	}

}