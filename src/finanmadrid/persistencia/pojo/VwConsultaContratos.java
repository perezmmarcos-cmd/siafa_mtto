package finanmadrid.persistencia.pojo;

public class VwConsultaContratos implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1225790427248428105L;

	private Long 	idPersona;
	private Long 	idOper;
	private String 	numeroContrato;
	private Long 	idEstatus;
	private String 	estatus;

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
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Long getIdEstatus() {
		return idEstatus;
	}
	public void setIdEstatus(Long idEstatus) {
		this.idEstatus = idEstatus;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	
}
