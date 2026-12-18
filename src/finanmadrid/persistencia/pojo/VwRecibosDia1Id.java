package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwRecibosDia1Id entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwRecibosDia1Id implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Long numeroRecibo;
	private Double saldoAmortiza;
	private Double saldoInteres;
	private Double saldoIva;
	private Double insoluto;
	private Date fechaFin;

	// Constructors

	/** default constructor */
	public VwRecibosDia1Id() {
	}

	/** minimal constructor */
	public VwRecibosDia1Id(Long idOper, Long numeroRecibo) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	/** full constructor */
	public VwRecibosDia1Id(Long idOper, Long numeroRecibo, Double saldoAmortiza,
			Double saldoInteres, Double saldoIva, Double insoluto, Date fechaFin) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.saldoAmortiza = saldoAmortiza;
		this.saldoInteres = saldoInteres;
		this.saldoIva = saldoIva;
		this.insoluto = insoluto;
		this.fechaFin = fechaFin;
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

	public Double getSaldoAmortiza() {
		return this.saldoAmortiza;
	}

	public void setSaldoAmortiza(Double saldoAmortiza) {
		this.saldoAmortiza = saldoAmortiza;
	}

	public Double getSaldoInteres() {
		return this.saldoInteres;
	}

	public void setSaldoInteres(Double saldoInteres) {
		this.saldoInteres = saldoInteres;
	}

	public Double getSaldoIva() {
		return this.saldoIva;
	}

	public void setSaldoIva(Double saldoIva) {
		this.saldoIva = saldoIva;
	}

	public Double getInsoluto() {
		return this.insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}

	public Date getFechaFin() {
		return this.fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwRecibosDia1Id))
			return false;
		VwRecibosDia1Id castOther = (VwRecibosDia1Id) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this
				.getIdOper() != null
				&& castOther.getIdOper() != null && this.getIdOper().equals(
				castOther.getIdOper())))
				&& ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this
						.getNumeroRecibo() != null
						&& castOther.getNumeroRecibo() != null && this
						.getNumeroRecibo().equals(castOther.getNumeroRecibo())))
				&& ((this.getSaldoAmortiza() == castOther.getSaldoAmortiza()) || (this
						.getSaldoAmortiza() != null
						&& castOther.getSaldoAmortiza() != null && this
						.getSaldoAmortiza()
						.equals(castOther.getSaldoAmortiza())))
				&& ((this.getSaldoInteres() == castOther.getSaldoInteres()) || (this
						.getSaldoInteres() != null
						&& castOther.getSaldoInteres() != null && this
						.getSaldoInteres().equals(castOther.getSaldoInteres())))
				&& ((this.getSaldoIva() == castOther.getSaldoIva()) || (this
						.getSaldoIva() != null
						&& castOther.getSaldoIva() != null && this
						.getSaldoIva().equals(castOther.getSaldoIva())))
				&& ((this.getInsoluto() == castOther.getInsoluto()) || (this
						.getInsoluto() != null
						&& castOther.getInsoluto() != null && this
						.getInsoluto().equals(castOther.getInsoluto())))
				&& ((this.getFechaFin() == castOther.getFechaFin()) || (this
						.getFechaFin() != null
						&& castOther.getFechaFin() != null && this
						.getFechaFin().equals(castOther.getFechaFin())));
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
				+ (getSaldoAmortiza() == null ? 0 : this.getSaldoAmortiza()
						.hashCode());
		result = 37
				* result
				+ (getSaldoInteres() == null ? 0 : this.getSaldoInteres()
						.hashCode());
		result = 37 * result
				+ (getSaldoIva() == null ? 0 : this.getSaldoIva().hashCode());
		result = 37 * result
				+ (getInsoluto() == null ? 0 : this.getInsoluto().hashCode());
		result = 37 * result
				+ (getFechaFin() == null ? 0 : this.getFechaFin().hashCode());
		return result;
	}

}