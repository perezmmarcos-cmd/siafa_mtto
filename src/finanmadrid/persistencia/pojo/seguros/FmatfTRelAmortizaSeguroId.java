package finanmadrid.persistencia.pojo.seguros;


/**
 * FmatfTRelAmortizaSeguroId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTRelAmortizaSeguroId implements java.io.Serializable {

	private static final long serialVersionUID = -5172076468337764501L;
	
	// Fields
	private Long idOper;
	private Long numeroRecibo;
	private Long idPolizaSeguros;

	// Constructors

	/** default constructor */
	public FmatfTRelAmortizaSeguroId() {
	}

	/** full constructor */
	public FmatfTRelAmortizaSeguroId(Long idOper, Long numeroRecibo, Long idPolizaSeguros) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idPolizaSeguros = idPolizaSeguros;
	}

	// Property accessors

	public Long getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getNumeroRecibo() {
		return this.numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Long getIdPolizaSeguros() {
		return this.idPolizaSeguros;
	}

	public void setIdPolizaSeguros(Long idPolizaSeguros) {
		this.idPolizaSeguros = idPolizaSeguros;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTRelAmortizaSeguroId))
			return false;
		FmatfTRelAmortizaSeguroId castOther = (FmatfTRelAmortizaSeguroId) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this.getIdOper() != null && castOther.getIdOper() != null && this.getIdOper().equals(castOther.getIdOper())))
				&& ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this.getNumeroRecibo() != null && castOther.getNumeroRecibo() != null && this.getNumeroRecibo().equals(
						castOther.getNumeroRecibo())))
				&& ((this.getIdPolizaSeguros() == castOther.getIdPolizaSeguros()) || (this.getIdPolizaSeguros() != null && castOther.getIdPolizaSeguros() != null && this.getIdPolizaSeguros().equals(
						castOther.getIdPolizaSeguros())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37 * result + (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo().hashCode());
		result = 37 * result + (getIdPolizaSeguros() == null ? 0 : this.getIdPolizaSeguros().hashCode());
		return result;
	}

}