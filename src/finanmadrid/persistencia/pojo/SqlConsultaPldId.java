package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlConsultaPldId  implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idProsOper;
	private Long idRol;
	private Long idPersonal;
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getIdRol() {
		return idRol;
	}
	public void setIdRol(Long idRol) {
		this.idRol = idRol;
	}
	public Long getIdPersonal() {
		return idPersonal;
	}
	public void setIdPersonal(Long idPersonal) {
		this.idPersonal = idPersonal;
	}
	
	
	
	
}
