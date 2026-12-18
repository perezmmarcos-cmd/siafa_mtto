package finanmadrid.forms.reportes.comerciales;

import java.util.List;

import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.SqlRptJato;

@SuppressWarnings("serial")
public class ReportesJatoForm extends ReportesSiafaForm {

	private String fechaInicial;
	private String fechaFinal;

	private List<SqlRptJato> listaMarca;
	private List<SqlRptJato> listaPlazo;
	private List<SqlRptJato> listaEstado;
	private List<SqlRptJato> listaUso;

	{
		setNombreSubPantalla("Jato");

	}

	public List<SqlRptJato> getListaMarca() {
		return listaMarca;
	}

	public void setListaMarca(List<SqlRptJato> listaMarca) {
		this.listaMarca = listaMarca;
	}

	public List<SqlRptJato> getListaPlazo() {
		return listaPlazo;
	}

	public void setListaPlazo(List<SqlRptJato> listaPlazo) {
		this.listaPlazo = listaPlazo;
	}

	public List<SqlRptJato> getListaEstado() {
		return listaEstado;
	}

	public void setListaEstado(List<SqlRptJato> listaEstado) {
		this.listaEstado = listaEstado;
	}

	public List<SqlRptJato> getListaUso() {
		return listaUso;
	}

	public void setListaUso(List<SqlRptJato> listaUso) {
		this.listaUso = listaUso;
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
