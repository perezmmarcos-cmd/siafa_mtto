package finanmadrid.forms.reportes.mapfre;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;

public class ReporteLocalizadoresForm extends ReportesSiafaForm {
	private static final long serialVersionUID = -6399838702787468158L;
	
	private String msj = "";
	private String periodo;
	private List<ClaveDescripcion> cmbPeriodo;
	private String propietario;
	private List<ClaveDescripcion> cmbPropietario;
	private String fechaInicio;
	private String fechaFin;
	private String fechaTemp;
	private Boolean perfilesReporteLocalizadores;
	private String idOperaciones;
	
	public String getIdOperaciones() {
		return idOperaciones;
	}

	public void setIdOperaciones(String idOperaciones) {
		this.idOperaciones = idOperaciones;
	}

	public Boolean getPerfilesReporteLocalizadores() {
		return perfilesReporteLocalizadores;
	}

	public void setPerfilesReporteLocalizadores(Boolean perfilesReporteLocalizadores) {
		this.perfilesReporteLocalizadores = perfilesReporteLocalizadores;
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

