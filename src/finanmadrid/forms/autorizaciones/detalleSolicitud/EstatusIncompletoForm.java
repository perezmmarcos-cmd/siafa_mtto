package finanmadrid.forms.autorizaciones.detalleSolicitud;

import finanmadrid.forms.BaseForm;


public class EstatusIncompletoForm extends BaseForm {
	private static final long serialVersionUID = -4855453020642645334L;
	
	private Long    idProsOper;
	private String  comentarios;
	private String  mensajeExito;
	private String  estatusIncompletoDescripcion;
	private Boolean visionAnalista;

	public EstatusIncompletoForm() {
		super();
	}
	
	public String getEstatusIncompletoDescripcion() {
		return estatusIncompletoDescripcion;
	}

	public void setEstatusIncompletoDescripcion(String estatusIncompletoDescripcion) {
		this.estatusIncompletoDescripcion = estatusIncompletoDescripcion;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getComentarios() {
		return comentarios;
	}

	public void setComentarios(String comentarios) {
		this.comentarios = comentarios;
	}

	public String getMensajeExito() {
		return mensajeExito;
	}

	public void setMensajeExito(String mensajeExito) {
		this.mensajeExito = mensajeExito;
	}

	public Boolean getVisionAnalista() {
		return visionAnalista;
	}

	public void setVisionAnalista(Boolean visionAnalista) {
		this.visionAnalista = visionAnalista;
	}
	
	
}
