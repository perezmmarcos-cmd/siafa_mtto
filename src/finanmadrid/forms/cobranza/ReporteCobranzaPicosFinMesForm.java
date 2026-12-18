package finanmadrid.forms.cobranza;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;


@SuppressWarnings("serial")
public class ReporteCobranzaPicosFinMesForm extends BaseForm {

	private String mensajeExitoProceso;
	private String operacion;
	private String txtSolicitud;
	private String txtRespuesta;
	
	private Long comboPicos;
	private Double importeEntrada;
	private List<ClaveDescripcion> listaCarterasPicos;
	
	public List<ClaveDescripcion> getListaCarterasPicos() {
		return listaCarterasPicos;
	}
	public void setListaCarterasPicos(List<ClaveDescripcion> listaCarterasPicos) {
		this.listaCarterasPicos = listaCarterasPicos;
	}
	public Double getImporteEntrada() {
		return importeEntrada;
	}
	public void setImporteEntrada(Double importeEntrada) {
		this.importeEntrada = importeEntrada;
	}
	public Long getComboPicos() {
		return comboPicos;
	}
	public void setComboPicos(Long comboPicos) {
		this.comboPicos = comboPicos;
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
	public String getTxtSolicitud() {
		return txtSolicitud;
	}
	public void setTxtSolicitud(String txtSolicitud) {
		this.txtSolicitud = txtSolicitud;
	}
	public String getTxtRespuesta() {
		return txtRespuesta;
	}
	public void setTxtRespuesta(String txtRespuesta) {
		this.txtRespuesta = txtRespuesta;
	}
	
	

}
