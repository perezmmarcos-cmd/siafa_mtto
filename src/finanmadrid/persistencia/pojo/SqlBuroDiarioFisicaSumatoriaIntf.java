package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SqlBuroDiarioFisicaSumatoriaIntf implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7682331178461474289L;
	
	private Long countIdOper;
	private Double sumSaldoPendiente;	
	private Double sumSaldoVencido;
	
	public Long getCountIdOper() {
		return countIdOper;
	}
	
	public void setCountIdOper(Long countIdOper) {
		this.countIdOper = countIdOper;
	}
	
	public Double getSumSaldoPendiente() {
		return sumSaldoPendiente;
	}
	
	public void setSumSaldoPendiente(Double sumSaldoPendiente) {
		this.sumSaldoPendiente = sumSaldoPendiente;
	}
	
	public Double getSumSaldoVencido() {
		return sumSaldoVencido;
	}

	public void setSumSaldoVencido(Double sumSaldoVencido) {
		this.sumSaldoVencido = sumSaldoVencido;
	}	

}
