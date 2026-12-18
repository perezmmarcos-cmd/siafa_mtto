package finanmadrid.forms.procesos.cierre;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlAsientosTxt;
import finanmadrid.persistencia.pojo.SqlCargaContable;

public class AsientosContablesForm extends BaseForm {

	private static final long serialVersionUID = 1L;

	private List<FormFile> list = new ArrayList<FormFile>();
	private List<SqlAsientosTxt> listaCiere = new ArrayList<SqlAsientosTxt>();
	private List<SqlCargaContable> listCarga = new ArrayList<SqlCargaContable>();
	private String seleccionado;
	private Long periodo;
	

	public List<SqlAsientosTxt> getListaCiere() {
		return listaCiere;
	}

	public void setListaCiere(List<SqlAsientosTxt> listaCiere) {
		this.listaCiere = listaCiere;
	}

	public List<FormFile> getList() {
		return list;
	}

	public void setFormFile(int i, FormFile formFile) {
		list.add(formFile);
	}

	public String getSeleccionado() {
		return seleccionado;
	}

	public void setSeleccionado(String seleccionado) {
		this.seleccionado = seleccionado;
	}

	public List<SqlCargaContable> getListCarga() {
		return listCarga;
	}

	public void setListCarga(List<SqlCargaContable> listCarga) {
		this.listCarga = listCarga;
	}

	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

}
