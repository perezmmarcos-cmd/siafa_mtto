package finanmadrid.forms.reportes.contabilidad;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class ReporteDetalleContaForm extends ReportesSiafaForm {
	
	private String msj = "";
	private String periodo;
	private List<ClaveDescripcion> cmbPeriodo;
	private String idOperaciones;
	
	public String getIdOperaciones() {
		return idOperaciones;
	}

	public void setIdOperaciones(String idOperaciones) {
		this.idOperaciones = idOperaciones;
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
