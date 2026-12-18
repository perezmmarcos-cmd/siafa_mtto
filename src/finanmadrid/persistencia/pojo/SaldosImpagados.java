package finanmadrid.persistencia.pojo;

import java.math.BigDecimal;

/**
 * SaldosImpagados entity. @author MyEclipse Persistence Tools
 */

public class SaldosImpagados implements java.io.Serializable 
{
	private static final long serialVersionUID = 1L;
	// Fields
	private Long idOper;
	private Operaciones operaciones;
	private BigDecimal saldosImpagados;
	private BigDecimal recibosImpagados;
	private Long numReciboRia;

	// Constructors

	/** default constructor */
	public SaldosImpagados() {
	}

	/** minimal constructor */
	public SaldosImpagados(Long idOper, Operaciones operaciones) {
		this.idOper = idOper;
		this.operaciones = operaciones;
	}

	/** full constructor */
	public SaldosImpagados(Long idOper, Operaciones operaciones,
			BigDecimal saldosImpagados, BigDecimal recibosImpagados,
			Long numReciboRia) {
		this.idOper = idOper;
		this.operaciones = operaciones;
		this.saldosImpagados = saldosImpagados;
		this.recibosImpagados = recibosImpagados;
		this.numReciboRia = numReciboRia;
	}

	public Long getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public BigDecimal getSaldosImpagados() {
		return this.saldosImpagados;
	}

	public void setSaldosImpagados(BigDecimal saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}

	public BigDecimal getRecibosImpagados() {
		return this.recibosImpagados;
	}

	public void setRecibosImpagados(BigDecimal recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

	public Long getNumReciboRia() {
		return this.numReciboRia;
	}

	public void setNumReciboRia(Long numReciboRia) {
		this.numReciboRia = numReciboRia;
	}

}