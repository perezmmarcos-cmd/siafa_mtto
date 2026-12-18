package finanmadrid.forms.reportes.credito;

import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class ReporteEstudioSocioeconomicoForm extends ReportesSiafaForm {

	private String fechaInicio;
	private String fechaFin;
	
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

	
	
	
}
