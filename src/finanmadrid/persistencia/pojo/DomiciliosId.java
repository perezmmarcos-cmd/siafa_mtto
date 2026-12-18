package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class DomiciliosId implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private Long idDomicilio;
	
	
	public DomiciliosId(){
		
	}
	
	public DomiciliosId(Long idProsOper){
		this.idProsOper = idProsOper;
	}
	
	public DomiciliosId(Long idProsOper, Long idDomicilio){
		this.idProsOper = idProsOper;
		this.idDomicilio = idDomicilio;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getIdDomicilio() {
		return idDomicilio;
	}
	public void setIdDomicilio(Long idDomicilio) {
		this.idDomicilio = idDomicilio;
	}

}
