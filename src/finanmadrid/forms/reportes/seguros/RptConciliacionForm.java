package finanmadrid.forms.reportes.seguros;

import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class RptConciliacionForm extends ReportesSiafaForm{
	private String fechaInicial;
	private String fechaFinal;
	{
		setNombreSubPantalla("Conciliación de Seguros");
		
	}
	
	public String getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public String getFechaFinal() {
		return fechaFinal;
	}

	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}

}
