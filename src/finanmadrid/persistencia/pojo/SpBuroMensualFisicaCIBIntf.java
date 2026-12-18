package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SpBuroMensualFisicaCIBIntf implements Serializable{
	
private static final long serialVersionUID = 1L;
	
	
	private Long id_oper;
	private Long id_periodo;	
	private String linea;
	private Long id_persona;
	
	public Long getId_oper() {
		return this.id_oper;
	}
	
	public void setId_oper(Long id_oper) {
		this.id_oper = id_oper;
	}

	public Long getId_periodo() {
		return this.id_periodo;
	}
	
	public void setId_periodo(Long id_periodo) {
		this.id_periodo = id_periodo;
	}

	public String getLinea() {
		return this.linea;
	}
	
	public void setLinea(String linea) {
		this.linea = linea;
	}
	
	public Long getId_persona() {
		return this.id_persona;
	}

	public void setId_persona(Long idPersona) {
		this.id_persona = idPersona;
	}

}
