package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SqlBuroDiarioMoralesSumatoriaIntf implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1155443283241872137L;
	
	private Long countIdOper;
	private Double sumCantidad;	
	
	public Long getCountIdOper() {
		return countIdOper;
	}
	
	public void setCountIdOper(Long countIdOper) {
		this.countIdOper = countIdOper;
	}

	public Double getSumCantidad() {
		return sumCantidad;
	}

	public void setSumCantidad(Double sumCantidad) {
		this.sumCantidad = sumCantidad;
	}
	
}
