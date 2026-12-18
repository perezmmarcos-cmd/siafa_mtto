package finanmadrid.forms.cobranza;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;


@SuppressWarnings("serial")
public class ReporteCondonacionMoratoriosForm extends BaseForm {

	private String mensajeExitoProceso;
	private String operacion;
	private String txtRespuesta;
	private String fechaEntrada;
	
	private Long comboCondonado;
	private List<ClaveDescripcion> listaCarterasCondona;
	
	public Long getComboCondonado() {
		return comboCondonado;
	}
	public void setComboCondonado(Long comboCondonado) {
		this.comboCondonado = comboCondonado;
	}
	public List<ClaveDescripcion> getListaCarterasCondona() {
		return listaCarterasCondona;
	}
	public void setListaCarterasCondona(List<ClaveDescripcion> listaCarterasCondona) {
		this.listaCarterasCondona = listaCarterasCondona;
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
	public String getFechaEntrada() {
		return fechaEntrada;
	}
	public void setFechaEntrada(String fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}
	

}
