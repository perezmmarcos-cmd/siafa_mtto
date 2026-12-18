package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SqlBuroDiarioAccIntf implements Serializable {
	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6244588765233092316L;	

	private Long consecutivo;
	private Long idOper;
	private String accionistas;	

	
	public Long getConsecutivo() {
		return consecutivo;
	}

	public void setConsecutivo(Long consecutivo) {
		this.consecutivo = consecutivo;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getAccionistas() {
		return accionistas;
	}

	public void setAccionistas(String accionistas) {
		this.accionistas = accionistas;
	}


}
