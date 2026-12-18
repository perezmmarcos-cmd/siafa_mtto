package finanmadrid.persistencia.pojo.cobros;

/**
 * FmatfTCobroAmortizaDetalleId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCobroAmortizaDetalleId implements java.io.Serializable {

	private static final long serialVersionUID = -4980471406077968316L;
	
	private Long idOper;
	private Long numeroRecibo;
	private Long idAccesorio;
	private Long idDetCobro;

	// Constructors

	/** default constructor */
	public FmatfTCobroAmortizaDetalleId() {
	}

	/** full constructor */
	public FmatfTCobroAmortizaDetalleId(Long idOper, Long numeroRecibo, Long idAccesorio, Long idDetCobro) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idAccesorio = idAccesorio;
		this.idDetCobro = idDetCobro;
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

	public Long getIdAccesorio() {
		return this.idAccesorio;
	}

	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
	}

	public Long getIdDetCobro() {
		return this.idDetCobro;
	}

	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTCobroAmortizaDetalleId))
			return false;
		FmatfTCobroAmortizaDetalleId castOther = (FmatfTCobroAmortizaDetalleId) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this.getIdOper() != null && castOther.getIdOper() != null && this.getIdOper().equals(castOther.getIdOper())))
				&& ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this.getNumeroRecibo() != null && castOther.getNumeroRecibo() != null && this.getNumeroRecibo().equals(
						castOther.getNumeroRecibo())))
				&& ((this.getIdAccesorio() == castOther.getIdAccesorio()) || (this.getIdAccesorio() != null && castOther.getIdAccesorio() != null && this.getIdAccesorio().equals(
						castOther.getIdAccesorio())))
				&& ((this.getIdDetCobro() == castOther.getIdDetCobro()) || (this.getIdDetCobro() != null && castOther.getIdDetCobro() != null && this.getIdDetCobro().equals(castOther.getIdDetCobro())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37 * result + (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo().hashCode());
		result = 37 * result + (getIdAccesorio() == null ? 0 : this.getIdAccesorio().hashCode());
		result = 37 * result + (getIdDetCobro() == null ? 0 : this.getIdDetCobro().hashCode());
		return result;
	}

}