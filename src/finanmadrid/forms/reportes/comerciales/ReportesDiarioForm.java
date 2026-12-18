package finanmadrid.forms.reportes.comerciales;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.SqlReporteSeguros;

@SuppressWarnings("serial")
public class ReportesDiarioForm extends ReportesSiafaForm{
	private String fechaInicial;
	
	private List<SqlReporteSeguros> listaSeguros;

	{
		setNombreSubPantalla("Seguimiento Comercial Diario");
	}
	
	
	public String getFechaInicial() {
		return fechaInicial;
	}

	public void setFechaInicial(String fechaInicial) {
		this.fechaInicial = fechaInicial;
	}

	public List<SqlReporteSeguros> getListaSeguros() {
		if(listaSeguros == null){
			listaSeguros= new ArrayList<SqlReporteSeguros>();
		}
		return listaSeguros;
	}

	public void setListaSeguros(List<SqlReporteSeguros> listaSeguros) {
		this.listaSeguros = listaSeguros;
	}

}
