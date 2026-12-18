package finanmadrid.persistencia.pojo;


/**
 * VwRecibosPendientesId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwRecibosPendientesId implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Long numeroRecibo;

	// Constructors

	/** default constructor */
	public VwRecibosPendientesId() {
	}

	/** minimal constructor */
	public VwRecibosPendientesId(Long idOper, Long numeroRecibo) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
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

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwRecibosPendientesId))
			return false;
		VwRecibosPendientesId castOther = (VwRecibosPendientesId) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this
				.getIdOper() != null
				&& castOther.getIdOper() != null && this.getIdOper().equals(
				castOther.getIdOper())))
				&& ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this
						.getNumeroRecibo() != null
						&& castOther.getNumeroRecibo() != null && this
						.getNumeroRecibo().equals(castOther.getNumeroRecibo())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37
				* result
				+ (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo()
						.hashCode());
		return result;
	}

}