package finanmadrid.forms.apertura.solicitud;

import finanmadrid.forms.BaseForm;

public class RestructurarImpresoForm extends BaseForm {	
	private static final long serialVersionUID = 1L;
	
	private Long   idProsOper;
	private Long   idOper;
	private String numeroContrato;
	private String estatusSolicitud;
	private String mensajeExito;
	
	public String getMensajeExito() {
		return mensajeExito;
	}
	public void setMensajeExito(String mensajeExito) {
		this.mensajeExito = mensajeExito;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getEstatusSolicitud() {
		return estatusSolicitud;
	}
	public void setEstatusSolicitud(String estatusSolicitud) {
		this.estatusSolicitud = estatusSolicitud;
	}
	
}
