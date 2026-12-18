package finanmadrid.persistencia.pojo;

import java.math.BigDecimal;
import java.util.Date;

/**
 * SaldosImpagados entity. @author MyEclipse Persistence Tools
 */

public class SqlDatosOperacionSaldosImpagados implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	// Fields
	private Long idOper;
	private BigDecimal saldosImpagados;
	private BigDecimal recibosImpagados;
	private Long numReciboRia;
	private Date fechaImpagado;
	// Constructors

	/** default constructor */
	public SqlDatosOperacionSaldosImpagados() {
	}

	/** minimal constructor */
	public SqlDatosOperacionSaldosImpagados(Long idOper) {
		this.idOper = idOper;
	}

	/** full constructor */

	
	public Long getIdOper() {
		return this.idOper;
	}

	public SqlDatosOperacionSaldosImpagados(Long idOper,
			BigDecimal saldosImpagados, BigDecimal recibosImpagados,
			Long numReciboRia, Date fechaImpagado) {
		super();
		this.idOper = idOper;
		this.saldosImpagados = saldosImpagados;
		this.recibosImpagados = recibosImpagados;
		this.numReciboRia = numReciboRia;
		this.fechaImpagado = fechaImpagado;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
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

	public Date getFechaImpagado() {
		return fechaImpagado;
	}

	public void setFechaImpagado(Date fechaImpagado) {
		this.fechaImpagado = fechaImpagado;
	}
	
	

}