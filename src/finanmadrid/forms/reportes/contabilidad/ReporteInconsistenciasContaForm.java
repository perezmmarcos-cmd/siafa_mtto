package finanmadrid.forms.reportes.contabilidad;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class ReporteInconsistenciasContaForm extends ReportesSiafaForm {
	
	private String msj = "";
	private String periodo;
	private List<ClaveDescripcion> cmbPeriodo;
	private Long[] propietario;
	private List<ClaveDescripcion> cmbPropietario;	
	

	public Long[] getPropietario() {
		return propietario;
	}

	public void setPropietario(Long[] propietario) {
		this.propietario = propietario;
	}

	public List<ClaveDescripcion> getCmbPropietario() {
		return cmbPropietario;
	}

	public void setCmbPropietario(List<ClaveDescripcion> cmbPropietario) {
		this.cmbPropietario = cmbPropietario;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public List<ClaveDescripcion> getCmbPeriodo() {
		return cmbPeriodo;
	}

	public void setCmbPeriodo(List<ClaveDescripcion> list) {
		this.cmbPeriodo = list;
	}

	public String getMsj() {
		return msj;
	}

	public void setMsj(String msj) {
		this.msj = msj;
	}
}
