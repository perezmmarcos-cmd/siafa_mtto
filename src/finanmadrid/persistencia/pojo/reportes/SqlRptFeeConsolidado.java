package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

/**
 * @author 
 * 
 */
@SuppressWarnings("serial")
public class SqlRptFeeConsolidado implements Serializable {

	private Integer periodo;
	private String propietario;

	private Double exigible;
	private Double cobranza;
	
	public SqlRptFeeConsolidado() {
		super();
	}


	public SqlRptFeeConsolidado(Integer periodo, String propietario,
			Double exigible, Double cobranza) {
		super();
		this.periodo = periodo;
		this.propietario = propietario;
		this.exigible = exigible;
		this.cobranza = cobranza;
	}


	public Integer getPeriodo() {
		return periodo;
	}


	public void setPeriodo(Integer periodo) {
		this.periodo = periodo;
	}


	public String getPropietario() {
		return propietario;
	}


	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}


	public Double getExigible() {
		return exigible;
	}


	public void setExigible(Double exigible) {
		this.exigible = exigible;
	}


	public Double getCobranza() {
		return cobranza;
	}


	public void setCobranza(Double cobranza) {
		this.cobranza = cobranza;
	}	
}
