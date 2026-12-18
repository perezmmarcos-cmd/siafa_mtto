package finanmadrid.forms.reportes.contabilidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class ReporteCifrasContaForm extends ReportesSiafaForm {
	
	private String periodo;
	private List<ClaveDescripcion> cmbPeriodo = new ArrayList<ClaveDescripcion>();
	
	private String propietario;
	private List<ClaveDescripcion> cmbPropietario = new ArrayList<ClaveDescripcion>();	
	
	{
		setNombreSubPantalla("Cifras Contabilidad");
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}

	public List<ClaveDescripcion> getCmbPropietario() {
		return cmbPropietario;
	}

	public void setCmbPropietario(List<ClaveDescripcion> cmbPropietario) {
		this.cmbPropietario = cmbPropietario;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public List<ClaveDescripcion> getCmbPeriodo() {
		return cmbPeriodo;
	}

	public void setCmbPeriodo(List<ClaveDescripcion> list) {
		this.cmbPeriodo = list;
	}

}
