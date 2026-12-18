package finanmadrid.persistencia.pojo;

/**
 * FmatfTRptDetFacturaId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTRptDetFacturaId implements java.io.Serializable {

	// Fields

	private Long idUsuario;
	private Long idRptDetFactura;

	// Constructors

	/** default constructor */
	public FmatfTRptDetFacturaId() {
	}

	/** full constructor */
	public FmatfTRptDetFacturaId(Long idUsuario, Long idRptDetFactura) {
		this.idUsuario = idUsuario;
		this.idRptDetFactura = idRptDetFactura;
	}

	// Property accessors

	public Long getIdUsuario() {
		return this.idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Long getIdRptDetFactura() {
		return this.idRptDetFactura;
	}

	public void setIdRptDetFactura(Long idRptDetFactura) {
		this.idRptDetFactura = idRptDetFactura;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTRptDetFacturaId))
			return false;
		FmatfTRptDetFacturaId castOther = (FmatfTRptDetFacturaId) other;

		return ((this.getIdUsuario() == castOther.getIdUsuario()) || (this
				.getIdUsuario() != null
				&& castOther.getIdUsuario() != null && this.getIdUsuario()
				.equals(castOther.getIdUsuario())))
				&& ((this.getIdRptDetFactura() == castOther
						.getIdRptDetFactura()) || (this.getIdRptDetFactura() != null
						&& castOther.getIdRptDetFactura() != null && this
						.getIdRptDetFactura().equals(
								castOther.getIdRptDetFactura())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getIdUsuario() == null ? 0 : this.getIdUsuario().hashCode());
		result = 37
				* result
				+ (getIdRptDetFactura() == null ? 0 : this.getIdRptDetFactura()
						.hashCode());
		return result;
	}

}