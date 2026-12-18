package finanmadrid.forms.procesos.reportes;

import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlRptJato;

@SuppressWarnings("serial")
public class ReportesJatoForm extends BaseForm{
	private String txtFechaReporte1;
	private String txtFechaReporte2;
	
	private List<SqlRptJato> listaMarca;
	private List<SqlRptJato> listaPlazo;
	private List<SqlRptJato> listaEstado;
	private List<SqlRptJato> listaUso;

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
	public String getTxtFechaReporte1() {
		return txtFechaReporte1;
	}
	public void setTxtFechaReporte1(String txtFechaReporte1) {
		this.txtFechaReporte1 = txtFechaReporte1;
	}
	public String getTxtFechaReporte2() {
		return txtFechaReporte2;
	}
	public void setTxtFechaReporte2(String txtFechaReporte2) {
		this.txtFechaReporte2 = txtFechaReporte2;
	}
	

}
