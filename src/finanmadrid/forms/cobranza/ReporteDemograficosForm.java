package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;

public class ReporteDemograficosForm extends CobranzaSiafaForm {
	private static final long serialVersionUID = 1L;

	private String msj;
	private Long comboEstatus;
	private List<ClaveDescripcion> listaEstatus;  
	private String fechaInicioAct;
	private String fechaFinActivacion;	
	private String fecha_generacion;
	
	private Long[] cboCartera;
	private List<ClaveDescripcion> lstCartera = new ArrayList<ClaveDescripcion>();

	private Long[] cboPropietario;
	private List<ClaveDescripcion> propietariosList  = new ArrayList<ClaveDescripcion>();

	private Long cboEstatusGrupo;
	private List<ClaveDescripcion> estatusGruposList = new ArrayList<ClaveDescripcion>();

	
	{
		setNombreSubPantalla("Demograficos");
	}
	
	public ReporteDemograficosForm() {
		super();
		this.msj = "";
		this.comboEstatus = 0L;
		this.fecha_generacion = "";
		this.fechaFinActivacion = "";
		this.fechaInicioAct = "";
		this.listaEstatus =  new ArrayList<ClaveDescripcion>();
	}

	public String getMsj() {
		return msj;
	}

	public void setMsj(String msj) {
		this.msj = msj;
	}

	public Long getComboEstatus() {
		return comboEstatus;
	}

	public void setComboEstatus(Long comboEstatus) {
		this.comboEstatus = comboEstatus;
	}

	public List<ClaveDescripcion> getListaEstatus() {
		return listaEstatus;
	}

	public void setListaEstatus(List<ClaveDescripcion> listaEstatus) {
		this.listaEstatus = listaEstatus;
	}

	public String getFechaInicioAct() {
		return fechaInicioAct;
	}

	public void setFechaInicioAct(String fechaInicioAct) {
		this.fechaInicioAct = fechaInicioAct;
	}

	public String getFechaFinActivacion() {
		return fechaFinActivacion;
	}

	public void setFechaFinActivacion(String fechaFinActivacion) {
		this.fechaFinActivacion = fechaFinActivacion;
	}

	public String getFecha_generacion() {
		return fecha_generacion;
	}

	public void setFecha_generacion(String fechaGeneracion) {
		fecha_generacion = fechaGeneracion;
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
