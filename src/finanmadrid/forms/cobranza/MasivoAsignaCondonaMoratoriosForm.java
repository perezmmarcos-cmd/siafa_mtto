package finanmadrid.forms.cobranza;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;


@SuppressWarnings("serial")
public class MasivoAsignaCondonaMoratoriosForm extends BaseForm {

	private String mensajeExitoProceso;
	private String operacion;
	private String txtRespuesta;
	private String fechaEntrada;
	private Long comboCartera;
	private List<ClaveDescripcion> listaCarteras;
	private Long comboCondonado;
	private List<ClaveDescripcion> listaCarterasCondona;
	
	public String getFechaEntrada() {
		return fechaEntrada;
	}
	public void setFechaEntrada(String fechaEntrada) {
		this.fechaEntrada = fechaEntrada;
	}
	public List<ClaveDescripcion> getListaCarterasCondona() {
		return listaCarterasCondona;
	}
	public void setListaCarterasCondona(List<ClaveDescripcion> listaCarterasCondona) {
		this.listaCarterasCondona = listaCarterasCondona;
	}
	public Long getComboCondonado() {
		return comboCondonado;
	}
	public void setComboCondonado(Long comboCondonado) {
		this.comboCondonado = comboCondonado;
	}
	public Long getComboCartera() {
		return comboCartera;
	}
	public void setComboCartera(Long comboCartera) {
		this.comboCartera = comboCartera;
	}
	public List<ClaveDescripcion> getListaCarteras() {
		return listaCarteras;
	}
	public void setListaCarteras(List<ClaveDescripcion> listaCarteras) {
		this.listaCarteras = listaCarteras;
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
