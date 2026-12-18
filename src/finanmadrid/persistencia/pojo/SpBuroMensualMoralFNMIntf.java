package finanmadrid.persistencia.pojo;

import java.io.Serializable;


public class SpBuroMensualMoralFNMIntf implements Serializable {
	
	
	private static final long serialVersionUID = 1L;
	
	
	private Long id_oper;
	//private Long id_periodo;	
	private String campo;	

	
	
	public Long getId_oper() {
		return this.id_oper;
	}
	
	public void setId_oper(Long id_oper) {
		this.id_oper = id_oper;
	}

	/*
	 * public Long getId_periodo() { return this.id_periodo; }
	 * 
	 * public void setId_periodo(Long id_periodo) { this.id_periodo =
	 * id_periodo; }
	 */

	public String getCampo() {
		return this.campo;
	}
	
	public void setCampo(String campo) {
		this.campo = campo;
	}
	

}
