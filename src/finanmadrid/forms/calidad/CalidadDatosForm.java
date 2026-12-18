package finanmadrid.forms.calidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

public class CalidadDatosForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private Long idProsOper;
	private List<ClaveDescripcion> listaEstatusCalidad;
	private Long comboEstatusCalidad;
	private Long comboOficina;
	private List<ClaveDescripcion> listaOficina;
	private String fechaCapturaInicio;
	private String fechaCapturaFinal;
	private List<ClaveDescripcion> calidadList;
	private String mostrarRepetitivos;
	
	public List<ClaveDescripcion> getCalidadList() {
		return calidadList;
	}
	public void setCalidadList(List<ClaveDescripcion> calidadList) {
		if(calidadList == null){
			calidadList = new ArrayList<ClaveDescripcion>();
		}
		this.calidadList = calidadList;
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
	public Long getComboOficina() {
		return comboOficina;
	}
	public void setComboOficina(Long comboOficina) {
		this.comboOficina = comboOficina;
	}
	public List<ClaveDescripcion> getListaOficina() {
		if(listaOficina == null){
			listaOficina = new ArrayList<ClaveDescripcion>();
		}
		return listaOficina;
	}
	public void setListaOficina(List<ClaveDescripcion> listaOficina) {
		this.listaOficina = listaOficina;
	}
	public String getFechaCapturaInicio() {
		return fechaCapturaInicio;
	}
	public void setFechaCapturaInicio(String fechaCapturaInicio) {
		this.fechaCapturaInicio = fechaCapturaInicio;
	}
	public String getFechaCapturaFinal() {
		return fechaCapturaFinal;
	}
	public void setFechaCapturaFinal(String fechaCapturaFinal) {
		this.fechaCapturaFinal = fechaCapturaFinal;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getMostrarRepetitivos() {
		return mostrarRepetitivos;
	}
	public void setMostrarRepetitivos(String mostrarRepetitivos) {
		this.mostrarRepetitivos = mostrarRepetitivos;
	}
	

}