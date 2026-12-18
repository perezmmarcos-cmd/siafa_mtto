package finanmadrid.forms.reportes.credito;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class RptNuevosSeminuevosForm extends ReportesSiafaForm {
	
	private Long propietario;
	private List<ClaveDescripcion> lstPropietarios = new ArrayList<ClaveDescripcion>();
	
	private Long cboPeriodo;
	private List<ClaveDescripcion> lstPeriodos = new ArrayList<ClaveDescripcion>();
	
	private Long cboUniverso;
	private List<ClaveDescripcion> universoList = new ArrayList<ClaveDescripcion>();
	
	public Long getPropietario() {
		return propietario;
	}
	
	public void setPropietario(Long propietario) {
		this.propietario = propietario;
	}
	
	public Long getCboPeriodo() {
		return cboPeriodo;
	}
	
	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
	}
	
	public List<ClaveDescripcion> getLstPeriodos() {
		return lstPeriodos;
	}
	
	public void setLstPeriodos(List<ClaveDescripcion> lstPeriodos) {
		this.lstPeriodos = lstPeriodos;
	}
	
	public List<ClaveDescripcion> getLstPropietarios() {
		return lstPropietarios;
	}

	public void setLstPropietarios(List<ClaveDescripcion> lstPropietarios) {
		this.lstPropietarios = lstPropietarios;
	}

	public Long getCboUniverso() {
		return cboUniverso;
	}

	public void setCboUniverso(Long cboUniverso) {
		this.cboUniverso = cboUniverso;
	}

	public List<ClaveDescripcion> getUniversoList() {
		return universoList;
	}

	public void setUniversoList(List<ClaveDescripcion> universoList) {
		this.universoList = universoList;
	} 

}
