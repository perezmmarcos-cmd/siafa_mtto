package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class VwSolicitanteSimpleId implements Serializable {
	
	private static final long serialVersionUID = 1L;

	private Long  idPersona;
	private Long idProsOper;
	
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
}
