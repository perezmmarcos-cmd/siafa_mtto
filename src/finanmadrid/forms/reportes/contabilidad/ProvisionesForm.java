package finanmadrid.forms.reportes.contabilidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;

@SuppressWarnings("serial")
public class ProvisionesForm extends ReportesSiafaForm {

	private Long tipoReporte;
	private List<CatPeriodosContables> periodosContables;
	
	private long periodoSelected;
	
	private Long[] cboCartera;
	private List<ClaveDescripcion> lstCartera = new ArrayList<ClaveDescripcion>();

	private Long[] cboPropietario;
	private List<ClaveDescripcion> propietariosList  = new ArrayList<ClaveDescripcion>();

	{
		setNombreSubPantalla("Provisiones");
	}
	
	public Long getTipoReporte() {
		return tipoReporte;
	}

	public void setTipoReporte(Long tipoReporte) {
		this.tipoReporte = tipoReporte;
	}

	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}

	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
	}

	public long getPeriodoSelected() {
		return periodoSelected;
	}

	public void setPeriodoSelected(long periodoSelected) {
		this.periodoSelected = periodoSelected;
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
	
}
