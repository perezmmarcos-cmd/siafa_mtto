package finanmadrid.forms.reportes.riesgos
;

import finanmadrid.forms.reportes.ReportesSiafaForm;

public class ReporteListasNegrasForm extends ReportesSiafaForm {
	
	private String fechaInicio;
	private String fechaFinal;
	
	public ReporteListasNegrasForm(String fechaInicio, String fechaFinal) {
		super();
		this.fechaInicio = fechaInicio;
		this.fechaFinal = fechaFinal;
	}

	public ReporteListasNegrasForm() {
		super();
	}

	public String getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	

}
