package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlDatosPucBucId implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	 private Long idProsOper;
	 private Long idPersona;
	
	
	public SqlDatosPucBucId(){
		
	}


	public Long getIdProsOper() {
		return idProsOper;
	}


	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}


	public Long getIdPersona() {
		return idPersona;
	}


	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	

}
