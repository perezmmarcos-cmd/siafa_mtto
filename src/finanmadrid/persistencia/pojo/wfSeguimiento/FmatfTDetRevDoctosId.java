package finanmadrid.persistencia.pojo.wfSeguimiento;

/**
 * FmatfTDetRevDoctosId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTDetRevDoctosId implements java.io.Serializable {

	// Fields

	private Long idDocumento;
	private Long idUsuario;
	
	private Long idProsOper;

	// Constructors

	/** default constructor */
	public FmatfTDetRevDoctosId() {
	}

	/** full constructor */
	public FmatfTDetRevDoctosId(Long idDocumento, Long idUsuario,
			String nombreDocumento, Long idProsOper) {
		this.idDocumento = idDocumento;
		this.idUsuario = idUsuario;
//		this.nombreDocumento = nombreDocumento;
		this.idProsOper = idProsOper;
	}

	// Property accessors

	public Long getIdDocumento() {
		return this.idDocumento;
	}

	public void setIdDocumento(Long idDocumento) {
		this.idDocumento = idDocumento;
	}

	public Long getIdUsuario() {
		return this.idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

//	public String getNombreDocumento() {
//		return this.nombreDocumento;
//	}
//
//	public void setNombreDocumento(String nombreDocumento) {
//		this.nombreDocumento = nombreDocumento;
//	}

	public Long getIdProsOper() {
		return this.idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTDetRevDoctosId))
			return false;
		FmatfTDetRevDoctosId castOther = (FmatfTDetRevDoctosId) other;

		return ((this.getIdDocumento() == castOther.getIdDocumento()) || (this
				.getIdDocumento() != null
				&& castOther.getIdDocumento() != null && this.getIdDocumento()
				.equals(castOther.getIdDocumento())))
				&& ((this.getIdUsuario() == castOther.getIdUsuario()) || (this
						.getIdUsuario() != null
						&& castOther.getIdUsuario() != null && this
						.getIdUsuario().equals(castOther.getIdUsuario())))
				
				&& ((this.getIdProsOper() == castOther.getIdProsOper()) || (this
						.getIdProsOper() != null
						&& castOther.getIdProsOper() != null && this
						.getIdProsOper().equals(castOther.getIdProsOper())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getIdDocumento() == null ? 0 : this.getIdDocumento()
						.hashCode());
		result = 37 * result
				+ (getIdUsuario() == null ? 0 : this.getIdUsuario().hashCode());

		result = 37
				* result
				+ (getIdProsOper() == null ? 0 : this.getIdProsOper()
						.hashCode());
		return result;
	}

}