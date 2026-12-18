package finanmadrid.forms.consulta;

import finanmadrid.forms.BaseForm;


public class ComprobantesDomicilioForm extends BaseForm {

	private String mensajeExitoProceso;
	private String operacion;
	private String idProsOper;
	private String txtRespuesta;
	private Long comboComprobanteTitular;
	private Long comboComprobanteAval1;
	private Long comboComprobanteAval2;
	
	private String nombreTitular;
	private String nombreAval1;
	private String nombreAval2;
	
	public String getNombreTitular() {
		return nombreTitular;
	}
	public void setNombreTitular(String nombreTitular) {
		this.nombreTitular = nombreTitular;
	}
	public String getNombreAval1() {
		return nombreAval1;
	}
	public void setNombreAval1(String nombreAval1) {
		this.nombreAval1 = nombreAval1;
	}
	public String getNombreAval2() {
		return nombreAval2;
	}
	public void setNombreAval2(String nombreAval2) {
		this.nombreAval2 = nombreAval2;
	}
	public Long getComboComprobanteTitular() {
		return comboComprobanteTitular;
	}
	public void setComboComprobanteTitular(Long comboComprobanteTitular) {
		this.comboComprobanteTitular = comboComprobanteTitular;
	}
	public Long getComboComprobanteAval1() {
		return comboComprobanteAval1;
	}
	public void setComboComprobanteAval1(Long comboComprobanteAval1) {
		this.comboComprobanteAval1 = comboComprobanteAval1;
	}
	public Long getComboComprobanteAval2() {
		return comboComprobanteAval2;
	}
	public void setComboComprobanteAval2(Long comboComprobanteAval2) {
		this.comboComprobanteAval2 = comboComprobanteAval2;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getMensajeExitoProceso() {
		return mensajeExitoProceso;
	}
	public void setMensajeExitoProceso(String mensajeExitoProceso) {
		this.mensajeExitoProceso = mensajeExitoProceso;
	}
	public String getOperacion() {
		return operacion;
	}
	public void setOperacion(String operacion) {
		this.operacion = operacion;
	}
	public String getTxtRespuesta() {
		return txtRespuesta;
	}
	public void setTxtRespuesta(String txtRespuesta) {
		this.txtRespuesta = txtRespuesta;
	}
	
	

}
