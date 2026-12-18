package finanmadrid.forms.regulatorios.repuve;

import finanmadrid.forms.reportes.ReportesSiafaForm;

public class RepuveForm extends ReportesSiafaForm {
	/**
	 * 
	 */
	private static final long serialVersionUID = -4994740748870691920L;
	private String msj = "";
	private String fechaInicio;
	private String fechaFin;
	private String fechaTemp;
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
	public String getFechaTemp() {
		return fechaTemp;
	}
	public void setFechaTemp(String fechaTemp) {
		this.fechaTemp = fechaTemp;
	}
	
	
}
