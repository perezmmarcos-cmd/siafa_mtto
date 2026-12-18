package finanmadrid.persistencia.ext.pojo;

/**
 * VwProvisionComisiones entity.
 * 
 * @author MyEclipse Persistence Tools
 */

public class VwProvisionComisiones implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Long numeroRecibo;
	private Double comisionApertura;
	private Double comisionCedida;
	private Long cveStatus;
	private Long impInicialApertura;
	private Long impInicialCedida;

	// Constructors

	/** default constructor */
	public VwProvisionComisiones() {
	}

	/** minimal constructor */
	public VwProvisionComisiones(Long idOper, Long numeroRecibo,
			Long cveStatus) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.cveStatus = cveStatus;
	}

	/** full constructor */
	public VwProvisionComisiones(Long idOper, Long numeroRecibo,
			Double comisionApertura, Double comisionCedida, Long cveStatus,
			Long impInicialApertura, Long impInicialCedida) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.comisionApertura = comisionApertura;
		this.comisionCedida = comisionCedida;
		this.cveStatus = cveStatus;
		this.impInicialApertura = impInicialApertura;
		this.impInicialCedida = impInicialCedida;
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

	public Double getComisionApertura() {
		return this.comisionApertura;
	}

	public void setComisionApertura(Double comisionApertura) {
		this.comisionApertura = comisionApertura;
	}

	public Double getComisionCedida() {
		return this.comisionCedida;
	}

	public void setComisionCedida(Double comisionCedida) {
		this.comisionCedida = comisionCedida;
	}

	public Long getCveStatus() {
		return this.cveStatus;
	}

	public void setCveStatus(Long cveStatus) {
		this.cveStatus = cveStatus;
	}

	public Long getImpInicialApertura() {
		return this.impInicialApertura;
	}

	public void setImpInicialApertura(Long impInicialApertura) {
		this.impInicialApertura = impInicialApertura;
	}

	public Long getImpInicialCedida() {
		return this.impInicialCedida;
	}

	public void setImpInicialCedida(Long impInicialCedida) {
		this.impInicialCedida = impInicialCedida;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwProvisionComisiones))
			return false;
		VwProvisionComisiones castOther = (VwProvisionComisiones) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this
				.getIdOper() != null
				&& castOther.getIdOper() != null && this.getIdOper().equals(
				castOther.getIdOper())))
				&& ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this
						.getNumeroRecibo() != null
						&& castOther.getNumeroRecibo() != null && this
						.getNumeroRecibo().equals(castOther.getNumeroRecibo())))
				&& ((this.getComisionApertura() == castOther
						.getComisionApertura()) || (this.getComisionApertura() != null
						&& castOther.getComisionApertura() != null && this
						.getComisionApertura().equals(
								castOther.getComisionApertura())))
				&& ((this.getComisionCedida() == castOther.getComisionCedida()) || (this
						.getComisionCedida() != null
						&& castOther.getComisionCedida() != null && this
						.getComisionCedida().equals(
								castOther.getComisionCedida())))
				&& ((this.getCveStatus() == castOther.getCveStatus()) || (this
						.getCveStatus() != null
						&& castOther.getCveStatus() != null && this
						.getCveStatus().equals(castOther.getCveStatus())))
				&& ((this.getImpInicialApertura() == castOther
						.getImpInicialApertura()) || (this
						.getImpInicialApertura() != null
						&& castOther.getImpInicialApertura() != null && this
						.getImpInicialApertura().equals(
								castOther.getImpInicialApertura())))
				&& ((this.getImpInicialCedida() == castOther
						.getImpInicialCedida()) || (this.getImpInicialCedida() != null
						&& castOther.getImpInicialCedida() != null && this
						.getImpInicialCedida().equals(
								castOther.getImpInicialCedida())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result
				+ (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37
				* result
				+ (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo()
						.hashCode());
		result = 37
				* result
				+ (getComisionApertura() == null ? 0 : this
						.getComisionApertura().hashCode());
		result = 37
				* result
				+ (getComisionCedida() == null ? 0 : this.getComisionCedida()
						.hashCode());
		result = 37 * result
				+ (getCveStatus() == null ? 0 : this.getCveStatus().hashCode());
		result = 37
				* result
				+ (getImpInicialApertura() == null ? 0 : this
						.getImpInicialApertura().hashCode());
		result = 37
				* result
				+ (getImpInicialCedida() == null ? 0 : this
						.getImpInicialCedida().hashCode());
		return result;
	}


}