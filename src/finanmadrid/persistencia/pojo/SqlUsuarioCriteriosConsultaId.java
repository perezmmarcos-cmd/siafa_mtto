package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlUsuarioCriteriosConsultaId  implements Serializable{
	
	public SqlUsuarioCriteriosConsultaId() {
	}
	private Long   idOper;
	private Long   idPersona;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}


	
	
}
