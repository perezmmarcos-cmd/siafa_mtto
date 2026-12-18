package finanmadrid.forms.reportes.credito;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class BajawareForm extends ReportesSiafaForm {
	
	private Long periodo;
	private Long periodo2;
	private List<ClaveDescripcion> cmbPeriodo = new ArrayList<ClaveDescripcion>();

	private Long propietario;
	private Long propietario2;
	private List<ClaveDescripcion> cmbPropietario = new ArrayList<ClaveDescripcion>();	

	private String[] cboReporte;
	private List<NombreValor> reportesList = new ArrayList<NombreValor>();	
	
	private Long cboUniverso;
	private List<ClaveDescripcion> universoList = new ArrayList<ClaveDescripcion>();	
	
	{
		setNombreSubPantalla("Bajaware");
	}
	
	public Long getPropietario() {
		return propietario;
	}

	public void setPropietario(Long propietario) {
		this.propietario = propietario;
	}

	public List<ClaveDescripcion> getCmbPropietario() {
		return cmbPropietario;
	}

	public void setCmbPropietario(List<ClaveDescripcion> cmbPropietario) {
		this.cmbPropietario = cmbPropietario;
	}

	public Long getPeriodo() {
		return periodo;
	}

	public void setPeriodo(Long periodo) {
		this.periodo = periodo;
	}

	public List<ClaveDescripcion> getCmbPeriodo() {
		return cmbPeriodo;
	}

	public void setCmbPeriodo(List<ClaveDescripcion> list) {
		this.cmbPeriodo = list;
	}

	public String[] getCboReporte() {
		return cboReporte;
	}

	public void setCboReporte(String[] cboReporte) {
		this.cboReporte = cboReporte;
	}

	public List<NombreValor> getReportesList() {
		return reportesList;
	}

	public void setReportesList(List<NombreValor> reportesList) {
		this.reportesList = reportesList;
	}

	public Long getCboUniverso() {
		return cboUniverso;
	}

	public void setCboUniverso(Long cboUniverso) {
		this.cboUniverso = cboUniverso;
	}

	public List<ClaveDescripcion> getUniversoList() {
		return universoList;
	}

	public void setUniversoList(List<ClaveDescripcion> universoList) {
		this.universoList = universoList;
	}

	public Long getPeriodo2() {
		return periodo2;
	}

	public void setPeriodo2(Long periodo2) {
		this.periodo2 = periodo2;
	}

	public Long getPropietario2() {
		return propietario2;
	}

	public void setPropietario2(Long propietario2) {
		this.propietario2 = propietario2;
	}

}
