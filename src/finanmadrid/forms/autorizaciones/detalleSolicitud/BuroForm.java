package finanmadrid.forms.autorizaciones.detalleSolicitud;

public class BuroForm extends ScoringForm {
	private static final long serialVersionUID = 1L;
	
	private Long   idProsOper;
	private Long   titularOaval;
	private Long   isFisico;
	private Long 	idPersona;
	private Long 	idAutenticacion;
	
	public Long getIsFisico() {
		return isFisico;
	}
	public void setIsFisico(Long isFisico) {
		this.isFisico = isFisico;
	}
	public Long getTitularOaval() {
		return titularOaval;
	}
	public void setTitularOaval(Long titularOaval) {
		this.titularOaval = titularOaval;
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
	public Long getIdAutenticacion() {
		return idAutenticacion;
	}
	public void setIdAutenticacion(Long idAutenticacion) {
		this.idAutenticacion = idAutenticacion;
	}
	
}
