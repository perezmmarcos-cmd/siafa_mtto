package finanmadrid.forms.calidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

public class CalidadEstatusForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private List<ClaveDescripcion> listaEstatusCalidad;
	private Long comboEstatusCalidad;
	private String mensajePuc;
	private String mensajeAprobacion;
	
	public String getMensajePuc() {
		return mensajePuc;
	}
	public void setMensajePuc(String mensajePuc) {
		this.mensajePuc = mensajePuc;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public List<ClaveDescripcion> getListaEstatusCalidad() {
		if(listaEstatusCalidad == null){
			listaEstatusCalidad = new ArrayList<ClaveDescripcion>();
		}
		return listaEstatusCalidad;
	}
	public void setListaEstatusCalidad(List<ClaveDescripcion> listaEstatusCalidad) {
		this.listaEstatusCalidad = listaEstatusCalidad;
	}
	public Long getComboEstatusCalidad() {
		return comboEstatusCalidad;
	}
	public void setComboEstatusCalidad(Long comboEstatusCalidad) {
		this.comboEstatusCalidad = comboEstatusCalidad;
	}
	public String getMensajeAprobacion() {
		return mensajeAprobacion;
	}
	public void setMensajeAprobacion(String mensajeAprobacion) {
		this.mensajeAprobacion = mensajeAprobacion;
	}
	
}