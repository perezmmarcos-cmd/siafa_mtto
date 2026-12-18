package finanmadrid.forms.reportes.regulatorios;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.CatPeriodosContables;


@SuppressWarnings("serial")
public class ReporteBaseEPRCForm extends ReportesSiafaForm {

	private Long cboPeriodo;
	private Long cboPeriodo2;
	private List<CatPeriodosContables> periodosContables  = new ArrayList<CatPeriodosContables>();
	
	private Long cboPropietario;
	private List<ClaveDescripcion> propietariosList  = new ArrayList<ClaveDescripcion>();

	private Long cboTipoCartera;
	private List<ClaveDescripcion> tipoPersonaList  = new ArrayList<ClaveDescripcion>();
	
	private String tipoCartera;
	private String propietario;
	
	private Long cboEstatusGrupo;
	private List<ClaveDescripcion> estatusGruposList = new ArrayList<ClaveDescripcion>();
	
	{
		setNombreSubPantalla("Base EPRC");
	}
	
	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public String getPropietario() {
		return propietario;
	}

	public void setPropietario(String propietario) {
		this.propietario = propietario;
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

	public List<ClaveDescripcion> getPropietariosList() {
		return propietariosList;
	}

	public void setPropietariosList(List<ClaveDescripcion> propietariosList) {
		this.propietariosList = propietariosList;
	}

	public List<ClaveDescripcion> getTipoPersonaList() {
		return tipoPersonaList;
	}

	public void setTipoPersonaList(List<ClaveDescripcion> tipoPersonaList) {
		this.tipoPersonaList = tipoPersonaList;
	}

	public Long getCboPeriodo2() {
		return cboPeriodo2;
	}

	public void setCboPeriodo2(Long cboPeriodo2) {
		this.cboPeriodo2 = cboPeriodo2;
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

	public Long getCboPropietario() {
		return cboPropietario;
	}

	public void setCboPropietario(Long cboPropietario) {
		this.cboPropietario = cboPropietario;
	}

	public Long getCboTipoCartera() {
		return cboTipoCartera;
	}

	public void setCboTipoCartera(Long cboTipoCartera) {
		this.cboTipoCartera = cboTipoCartera;
	}

}
