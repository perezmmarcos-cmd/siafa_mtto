package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class RefPersonalesId implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private Long idPersona;
	
	
	public RefPersonalesId(){
		
	}
	
	public RefPersonalesId(Long idProsOper){
		this.idProsOper = idProsOper;
	}
	
	public RefPersonalesId(Long idProsOper, Long idPersona){
		this.idProsOper = idProsOper;
		this.idPersona = idPersona;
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
