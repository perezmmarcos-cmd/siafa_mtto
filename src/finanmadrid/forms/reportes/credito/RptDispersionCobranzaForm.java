package finanmadrid.forms.reportes.credito;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;
/**
 * 
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class RptDispersionCobranzaForm extends ReportesSiafaForm {

	
	
	private Long[] cboPropietario;
	private List<ClaveDescripcion> propietariosList  = new ArrayList<ClaveDescripcion>();
	
	private Long[] cboCartera;
	private List<ClaveDescripcion> lstCartera = new ArrayList<ClaveDescripcion>();

	private Long tipoCartera;
	private List<ClaveDescripcion> cmbTipoCartera = new ArrayList<ClaveDescripcion>();
	
	private Long cboEstatusGrupo;
	private List<ClaveDescripcion> estatusGruposList = new ArrayList<ClaveDescripcion>();

	private Long cboPeriodo;
	private List<CatPeriodosContables> periodosContables = new ArrayList<CatPeriodosContables>();
	
	private String txtFechaInicio;
	private String txtFechaFin;
	
	{
		setNombreSubPantalla("Dispersión Cobranza");
	}
	
	public Long getCboPeriodo() {
		return cboPeriodo;
	}
	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
	}
	public List<CatPeriodosContables> getPeriodosContables() {
		return periodosContables;
	}
	public void setPeriodosContables(List<CatPeriodosContables> periodosContables) {
		this.periodosContables = periodosContables;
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
	public String getTxtFechaInicio() {
		return txtFechaInicio;
	}
	public void setTxtFechaInicio(String txtFechaInicio) {
		this.txtFechaInicio = txtFechaInicio;
	}
	public String getTxtFechaFin() {
		return txtFechaFin;
	}
	public void setTxtFechaFin(String txtFechaFin) {
		this.txtFechaFin = txtFechaFin;
	}
	public Long getTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(Long tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	public List<ClaveDescripcion> getCmbTipoCartera() {
		return cmbTipoCartera;
	}
	public void setCmbTipoCartera(List<ClaveDescripcion> cmbTipoCartera) {
		this.cmbTipoCartera = cmbTipoCartera;
	}
	public Long getCboEstatusGrupo() {
		return cboEstatusGrupo;
	}
	public void setCboEstatusGrupo(Long cboEstatusGrupo) {
		this.cboEstatusGrupo = cboEstatusGrupo;
	}
	public List<ClaveDescripcion> getEstatusGruposList() {
		return estatusGruposList;
	}
	public void setEstatusGruposList(List<ClaveDescripcion> estatusGruposList) {
		this.estatusGruposList = estatusGruposList;
	}

}
