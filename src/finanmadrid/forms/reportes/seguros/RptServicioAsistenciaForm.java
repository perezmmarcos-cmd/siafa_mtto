package finanmadrid.forms.reportes.seguros;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class RptServicioAsistenciaForm extends ReportesSiafaForm {
	
	private String msj = "";
	private String periodo;
	private String propietario;
	private String fechaInicio;
	private String fechaFin;
	private String fechaTemp;

	private List<ClaveDescripcion> cmbPeriodo;
	private List<ClaveDescripcion> cmbPropietario;
	
	{
		setNombreSubPantalla("Servicio Asistencia");
	}
	
	public String getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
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

	public String getFechaTemp() {
		return fechaTemp;
	}

	public void setFechaTemp(String fechaTemp) {
		this.fechaTemp = fechaTemp;
	}
	
}

