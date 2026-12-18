package finanmadrid.persistencia.pojo;

import java.sql.Timestamp;

/**
 * ScoringBuroId entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class ScoringBuroId implements java.io.Serializable {

	// Fields

	private Long idprosoper;
	private String cveProducto;
	private String tipopersona;
	private Timestamp fechaEvaluacion;

	// Constructors

	/** default constructor */
	public ScoringBuroId() {
	}

	/** full constructor */
	public ScoringBuroId(Long idprosoper, String cveProducto, String tipopersona, Timestamp fechaEvaluacion) {
		this.idprosoper = idprosoper;
		this.cveProducto = cveProducto;
		this.tipopersona = tipopersona;
		this.fechaEvaluacion = fechaEvaluacion;
	}

	// Property accessors

	public Long getIdprosoper() {
		return this.idprosoper;
	}

	public void setIdprosoper(Long idprosoper) {
		this.idprosoper = idprosoper;
	}

	public String getCveProducto() {
		return this.cveProducto;
	}

	public void setCveProducto(String cveProducto) {
		this.cveProducto = cveProducto;
	}

	public String getTipopersona() {
		return this.tipopersona;
	}

	public void setTipopersona(String tipopersona) {
		this.tipopersona = tipopersona;
	}

	public Timestamp getFechaEvaluacion() {
		return this.fechaEvaluacion;
	}

	public void setFechaEvaluacion(Timestamp fechaEvaluacion) {
		this.fechaEvaluacion = fechaEvaluacion;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof ScoringBuroId))
			return false;
		ScoringBuroId castOther = (ScoringBuroId) other;

		return ((this.getIdprosoper() == castOther.getIdprosoper()) || (this.getIdprosoper() != null && castOther.getIdprosoper() != null && this.getIdprosoper().equals(castOther.getIdprosoper())))
				&& ((this.getCveProducto() == castOther.getCveProducto()) || (this.getCveProducto() != null && castOther.getCveProducto() != null && this.getCveProducto().equals(
						castOther.getCveProducto())))
				&& ((this.getTipopersona() == castOther.getTipopersona()) || (this.getTipopersona() != null && castOther.getTipopersona() != null && this.getTipopersona().equals(
						castOther.getTipopersona())))
				&& ((this.getFechaEvaluacion() == castOther.getFechaEvaluacion()) || (this.getFechaEvaluacion() != null && castOther.getFechaEvaluacion() != null && this.getFechaEvaluacion().equals(
						castOther.getFechaEvaluacion())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdprosoper() == null ? 0 : this.getIdprosoper().hashCode());
		result = 37 * result + (getCveProducto() == null ? 0 : this.getCveProducto().hashCode());
		result = 37 * result + (getTipopersona() == null ? 0 : this.getTipopersona().hashCode());
		result = 37 * result + (getFechaEvaluacion() == null ? 0 : this.getFechaEvaluacion().hashCode());
		return result;
	}

}