
package finanmadrid.forms.reportes.credito;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.SqlRptAnalisisCartera;

@SuppressWarnings("serial")
public class RptAnalisisCarteraForm extends ReportesSiafaForm {

	private String fechaInicio;
	private String fechaFin;
	private List<SqlRptAnalisisCartera> listaAnalisis;
	
	public List<SqlRptAnalisisCartera> getListaAnalisis() {
		if(listaAnalisis==null){
			listaAnalisis = new ArrayList<SqlRptAnalisisCartera>();
		}
		return listaAnalisis;
	}
	public void setListaAnalisis(List<SqlRptAnalisisCartera> listaAnalisis) {
		this.listaAnalisis = listaAnalisis;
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

	
	
	
}
