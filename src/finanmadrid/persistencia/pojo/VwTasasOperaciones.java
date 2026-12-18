package finanmadrid.persistencia.pojo;

import java.math.BigDecimal;

/**
 * VwTasasOperaciones entity. @author MyEclipse Persistence Tools
 */

public class VwTasasOperaciones implements java.io.Serializable {

private static final long serialVersionUID = -4177379004319718157L;
	
	private Integer idOper;
	private Integer idProsOper;
	private BigDecimal tasaAnual;

	// Constructors

	/** default constructor */
	public VwTasasOperaciones() {
	}

	/** minimal constructor */
	public VwTasasOperaciones(Integer idOper, Integer idProsOper) {
		this.idOper = idOper;
		this.idProsOper = idProsOper;
	}

	/** full constructor */
	public VwTasasOperaciones(Integer idOper, Integer idProsOper, BigDecimal tasaAnual) {
		this.idOper = idOper;
		this.idProsOper = idProsOper;
		this.tasaAnual = tasaAnual;
	}

	// Property accessors

	public Integer getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Integer idOper) {
		this.idOper = idOper;
	}

	public Integer getIdProsOper() {
		return this.idProsOper;
	}

	public void setIdProsOper(Integer idProsOper) {
		this.idProsOper = idProsOper;
	}

	public BigDecimal getTasaAnual() {
		return this.tasaAnual;
	}

	public void setTasaAnual(BigDecimal tasaAnual) {
		this.tasaAnual = tasaAnual;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof VwTasasOperaciones))
			return false;
		VwTasasOperaciones castOther = (VwTasasOperaciones) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this.getIdOper() != null && castOther.getIdOper() != null && this.getIdOper().equals(castOther.getIdOper())))
				&& ((this.getIdProsOper() == castOther.getIdProsOper()) || (this.getIdProsOper() != null && castOther.getIdProsOper() != null && this.getIdProsOper().equals(castOther.getIdProsOper())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37 * result + (getIdProsOper() == null ? 0 : this.getIdProsOper().hashCode());		
		return result;
	}

}