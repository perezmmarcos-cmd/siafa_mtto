package finanmadrid.persistencia.pojo.reportes;

import java.util.Objects;

import javax.persistence.Column;

/**
 * FmatfTCarteraSldsOpCierreId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTReporteCobranzaDesId implements java.io.Serializable {

	// Fields

	private static final long serialVersionUID = 2337390723773574084L;
	private Long idPeriodo;
	private Long idPropietario;
	private Long idOper;

	// Constructors

	/** default constructor */
	public FmatfTReporteCobranzaDesId() {
	}

	/** full constructor */
	public FmatfTReporteCobranzaDesId(Long idPeriodo,
			Long idPropietario, Long idOper) {
		this.idPeriodo = idPeriodo;
		this.idPropietario = idPropietario;
		this.idOper = idOper;
	}

	// Property accessors
	@Column(name="id_periodo")
	public Long getIdPeriodo() {
		return this.idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	@Column(name="id_propietario")
	public Long getIdPropietario() {
		return this.idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}
	@Column(name="id_oper")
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
		FmatfTReporteCobranzaDesId other = (FmatfTReporteCobranzaDesId) obj;
		return Objects.equals(idOper, other.idOper) && Objects.equals(idPeriodo, other.idPeriodo)
				&& Objects.equals(idPropietario, other.idPropietario);
	}

	

}