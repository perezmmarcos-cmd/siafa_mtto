package finanmadrid.forms.reportes.contabilidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class ReporteCobranzaForm extends ReportesSiafaForm {
	
	private String periodo;
	private List<ClaveDescripcion> cmbPeriodo = new ArrayList<ClaveDescripcion>();
	
	private Long[] cboPropietario;
	private List<ClaveDescripcion> propietariosList  = new ArrayList<ClaveDescripcion>();
	
	private Long[] cboCartera;
	private List<ClaveDescripcion> lstCartera = new ArrayList<ClaveDescripcion>();
	
	private String tipoCartera;
	private List<ClaveDescripcion> cmbTipoCartera = new ArrayList<ClaveDescripcion>();
	
	
	{
		setNombreSubPantalla("Cobranza");
	}
	
	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public List<ClaveDescripcion> getCmbTipoCartera() {
		return cmbTipoCartera;
	}

	public void setCmbTipoCartera(List<ClaveDescripcion> cmbTipoCartera) {
		this.cmbTipoCartera = cmbTipoCartera;
	}

	public Long[] getCboPropietario() {
		return cboPropietario;
	}

	public void setCboPropietario(Long[] cboPropietario) {
		this.cboPropietario = cboPropietario;
	}

	
	public List<ClaveDescripcion> getPropietariosList() {
		return propietariosList;
	}

	public void setPropietariosList(List<ClaveDescripcion> propietariosList) {
		this.propietariosList = propietariosList;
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

	public Long[] getCboCartera() {
		return cboCartera;
	}

	public void setCboCartera(Long[] cboCartera) {
		this.cboCartera = cboCartera;
	}

	public List<ClaveDescripcion> getLstCartera() {
		return lstCartera;
	}

	public void setLstCartera(List<ClaveDescripcion> lstCartera) {
		this.lstCartera = lstCartera;
	}

}
