package finanmadrid.persistencia.pojo;

/**
 * FmatfTAmortizacionesDetalleId entity. @author MyEclipse Persistence Tools
 */

public class FmatfTAmortizacionesDetalleId implements java.io.Serializable {

	private static final long serialVersionUID = -2876079300490007347L;
	
	private Long idOper;
	private Long numeroRecibo;
	private Long idAccesorio;

	// Constructors

	/** default constructor */
	public FmatfTAmortizacionesDetalleId() {
	}

	/** full constructor */
	public FmatfTAmortizacionesDetalleId(Long idOper, Long numeroRecibo, Long idAccesorio) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idAccesorio = idAccesorio;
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

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof FmatfTAmortizacionesDetalleId))
			return false;
		FmatfTAmortizacionesDetalleId castOther = (FmatfTAmortizacionesDetalleId) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this.getIdOper() != null && castOther.getIdOper() != null && this.getIdOper().equals(castOther.getIdOper())))
				&& ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this.getNumeroRecibo() != null && castOther.getNumeroRecibo() != null && this.getNumeroRecibo().equals(
						castOther.getNumeroRecibo())))
				&& ((this.getIdAccesorio() == castOther.getIdAccesorio()) || (this.getIdAccesorio() != null && castOther.getIdAccesorio() != null && this.getIdAccesorio().equals(
						castOther.getIdAccesorio())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37 * result + (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo().hashCode());
		result = 37 * result + (getIdAccesorio() == null ? 0 : this.getIdAccesorio().hashCode());
		return result;
	}

}