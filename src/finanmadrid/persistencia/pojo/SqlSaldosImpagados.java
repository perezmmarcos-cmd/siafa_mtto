package finanmadrid.persistencia.pojo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;


/**
 * 
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlSaldosImpagados implements java.io.Serializable {
	
	private Long idOper;
	private Double saldosImpagados;
	private Long recibosImpagados;
	private Long numReciboRia;

	public SqlSaldosImpagados() {
		super();
	}

	public SqlSaldosImpagados(Long idOper) {
		super();
		this.idOper = idOper;
	}

	public SqlSaldosImpagados(Long idOper, Double saldosImpagados, Long recibosImpagados, Long numReciboRia) {
		super();
		this.idOper = idOper;
		this.saldosImpagados = saldosImpagados;
		this.recibosImpagados = recibosImpagados;
		this.numReciboRia = numReciboRia;
	}

	@Id
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="saldos_impagados")
	public Double getSaldosImpagados() {
		return saldosImpagados;
	}

	public void setSaldosImpagados(Double saldosImpagados) {
		this.saldosImpagados = saldosImpagados;
	}

	@Column(name="recibos_impagados")
	public Long getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Long recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

	@Column(name="num_recibo_ria")
	public Long getNumReciboRia() {
		return numReciboRia;
	}

	public void setNumReciboRia(Long numReciboRia) {
		this.numReciboRia = numReciboRia;
	}

}