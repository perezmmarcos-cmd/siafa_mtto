package finanmadrid.persistencia.pojo.reportes;

import java.util.Objects;

/**
 * FmatfTCarteraSldsOpCierreId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTReporteCobranzaId implements java.io.Serializable {

	// Fields

	private Long idPeriodo;
	private Long idPropietario;
	private Long idOper;

	// Constructors

	/** default constructor */
	public FmatfTReporteCobranzaId() {
	}

	/** full constructor */
	public FmatfTReporteCobranzaId(Long idPeriodo,
			Long idPropietario, Long idOper) {
		this.idPeriodo = idPeriodo;
		this.idPropietario = idPropietario;
		this.idOper = idOper;
	}

	// Property accessors

	public Long getIdPeriodo() {
		return this.idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getIdPropietario() {
		return this.idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}

	public Long getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idOper, idPeriodo, idPropietario);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		FmatfTReporteCobranzaId other = (FmatfTReporteCobranzaId) obj;
		return Objects.equals(idOper, other.idOper) && Objects.equals(idPeriodo, other.idPeriodo)
				&& Objects.equals(idPropietario, other.idPropietario);
	}

	
	
//	public boolean equals(Object other) {
//		if ((this == other))
//			return true;
//		if ((other == null))
//			return false;
//		if (!(other instanceof FmatfTReporteCobranzaId))
//			return false;
//		FmatfTReporteCobranzaId castOther = (FmatfTReporteCobranzaId) other;
//
//		return ((this.getIdPeriodo() == castOther.getIdPeriodo()) || (this
//				.getIdPeriodo() != null && castOther.getIdPeriodo() != null && this
//				.getIdPeriodo().equals(castOther.getIdPeriodo())))
//				&& ((this.getIdPropietario() == castOther.getIdPropietario()) || (this
//						.getIdPropietario() != null
//						&& castOther.getIdPropietario() != null && this
//						.getIdPropietario()
//						.equals(castOther.getIdPropietario())))
//				&& ((this.getIdOper() == castOther.getIdOper()) || (this
//						.getIdOper() != null && castOther.getIdOper() != null && this
//						.getIdOper().equals(castOther.getIdOper())));
//	}
//
//	public int hashCode() {
//		int result = 17;
//
//		result = 37 * result
//				+ (getIdPeriodo() == null ? 0 : this.getIdPeriodo().hashCode());
//		result = 37
//				* result
//				+ (getIdPropietario() == null ? 0 : this.getIdPropietario()
//						.hashCode());
//		result = 37 * result
//				+ (getIdOper() == null ? 0 : this.getIdOper().hashCode());
//		return result;
//	}

}