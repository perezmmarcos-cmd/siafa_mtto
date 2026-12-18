package finanmadrid.forms.reportes.comerciales;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.SqlReporteSeguros;

@SuppressWarnings("serial")
public class ReporteSegurosForm extends ReportesSiafaForm {

	private String fechaInicial;
	private String fechaFinal;

	private List<SqlReporteSeguros> listaSeguros = new ArrayList<SqlReporteSeguros>();

	{
		setNombreSubPantalla("Seguros");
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

	public List<SqlReporteSeguros> getListaSeguros() {
		return listaSeguros;
	}

	public void setListaSeguros(List<SqlReporteSeguros> listaSeguros) {
		this.listaSeguros = listaSeguros;
	}

}
