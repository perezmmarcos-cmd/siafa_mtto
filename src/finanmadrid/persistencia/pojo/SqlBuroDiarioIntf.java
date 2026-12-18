package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SqlBuroDiarioIntf implements Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6244588765233092316L;	

	private Long idOper;
	private Long idPeriodo;	
	private String linea;	

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public String getLinea() {
		return this.linea;
	}
	
	public void setLinea(String linea) {
		this.linea = linea;
	}
	

}
