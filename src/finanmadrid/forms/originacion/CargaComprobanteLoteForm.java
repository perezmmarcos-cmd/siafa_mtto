package finanmadrid.forms.originacion;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SqlCargaArchivos;


@SuppressWarnings("serial")
public class CargaComprobanteLoteForm extends BaseForm {
	
	
	private String directorio;
	
	private List<SqlCargaArchivos> cargaArchivosList = new ArrayList<SqlCargaArchivos>();	
	
	private boolean guardarExito;


	public String getDirectorio() {
		return directorio;
	}

	public void setDirectorio(String directorio) {
		this.directorio = directorio;
	}

	public boolean isGuardarExito() {
		return guardarExito;
	}

	public void setGuardarExito(boolean guardarExito) {
		this.guardarExito = guardarExito;
	}

	public List<SqlCargaArchivos> getCargaArchivosList() {
		return cargaArchivosList;
	}

	public void setCargaArchivosList(List<SqlCargaArchivos> cargaArchivosList) {
		this.cargaArchivosList = cargaArchivosList;
	}

	
}
