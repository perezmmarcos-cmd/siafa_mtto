package finanmadrid.forms.reportes.multiva;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class RptMultivaVencidosForm extends ReportesSiafaForm {

	private String msj = "";
	private String fechaInicio;
	private String fechaFin;
	private Long periodo;
	private List<ClaveDescripcion> cmbPeriodo;
	
	public String getMsj() {
		return msj;
	}
	public void setMsj(String msj) {
		this.msj = msj;
	}
	public String getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	public Long getPeriodo() {
		return periodo;
	}
	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}
	public List<ClaveDescripcion> getCmbPeriodo() {
		return cmbPeriodo;
	}
	public void setCmbPeriodo(List<ClaveDescripcion> cmbPeriodo) {
		this.cmbPeriodo = cmbPeriodo;
	}
	
}
