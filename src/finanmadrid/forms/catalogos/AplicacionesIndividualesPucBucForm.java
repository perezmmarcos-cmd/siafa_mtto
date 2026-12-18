package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.persistencia.pojo.Fisicas;


public class AplicacionesIndividualesPucBucForm extends CatalogosSiafaForm {

	private static final long serialVersionUID = 779256576779520252L;
	private static final String PAGE_PARAMETER = "d-3708444-p";

	private String mensajeExitoProceso;
	private String operacion;
	private String txtSolicitud;
	private String txtRespuesta;
	private List<Fisicas> listaPersona;
	private Integer idActividad;
	private Integer idPucBuc;
	
	
	
	public Integer getIdActividad() {
		return idActividad;
	}
	public void setIdActividad(Integer idActividad) {
		this.idActividad = idActividad;
	}
	public Integer getIdPucBuc() {
		return idPucBuc;
	}
	public void setIdPucBuc(Integer idPucBuc) {
		this.idPucBuc = idPucBuc;
	}
	public List<Fisicas> getListaPersona() {
		if(listaPersona == null){
			listaPersona = new ArrayList<Fisicas>();
		}
		return listaPersona;
	}
	public void setListaPersona(List<Fisicas> listaPersona) {
		this.listaPersona = listaPersona;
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
