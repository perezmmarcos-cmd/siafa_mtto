package finanmadrid.forms.procesos.reportes;

import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.reportes.ReportesSiafaForm;

public class ReporteCreditosNRForm extends ReportesSiafaForm {
	private static final long serialVersionUID = 1L;
	
	private String cboBimestre;
	private List<NombreValor> bimestre;
	private String msj = "";
	private String cboPropietario;
	private List<ClaveDescripcion> propietario;
	private List<NombreValor> anio;
	private String cboAnio;
	private String cboTipoRep;
	private List<NombreValor> tipoReporte;
	private FormFile theFileErp;
	private String ext;
	private List<Object> cmbPeriodoCont;
	private String periodoCont;
	
	private List<ClaveDescripcion> cboTiposCartera;
	private String tipoCartera;
	private String periodo;
	private List<ClaveDescripcion> cmbPeriodo;
	private List<ClaveDescripcion> cboPropietarioCarga;
	private String propietarioCarga;
	

	public List<ClaveDescripcion> getCboPropietarioCarga() {
		return cboPropietarioCarga;
	}

	public void setCboPropietarioCarga(List<ClaveDescripcion> cboPropietarioCarga) {
		this.cboPropietarioCarga = cboPropietarioCarga;
	}

	public String getPropietarioCarga() {
		return propietarioCarga;
	}

	public void setPropietarioCarga(String propietarioCarga) {
		this.propietarioCarga = propietarioCarga;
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

	public List<ClaveDescripcion> getCboTiposCartera() {
		return cboTiposCartera;
	}

	public void setCboTiposCartera(List<ClaveDescripcion> list) {
		this.cboTiposCartera = list;
	}

	public String getTipoCartera() {
		return tipoCartera;
	}

	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}

	public List<Object> getCmbPeriodoCont() {
		return cmbPeriodoCont;
	}

	public void setCmbPeriodoCont(List<Object> cmbPeriodoCont) {
		this.cmbPeriodoCont = cmbPeriodoCont;
	}

	public String getPeriodoCont() {
		return periodoCont;
	}

	public void setPeriodoCont(String periodoCont) {
		this.periodoCont = periodoCont;
	}

	public String getExt() {
		return ext;
	}

	public void setExt(String ext) {
		this.ext = ext;
	}
	public FormFile getTheFileErp() {
		return theFileErp;
	}

	public void setTheFileErp(FormFile theFileErp) {
		this.theFileErp = theFileErp;
	}

	public String getCboTipoRep() {
		return cboTipoRep;
	}

	public void setCboTipoRep(String cboTipoRep) {
		this.cboTipoRep = cboTipoRep;
	}

	public List<NombreValor> getTipoReporte() {
		return tipoReporte;
	}

	public void setTipoReporte(List<NombreValor> tipoReporte) {
		this.tipoReporte = tipoReporte;
	}

	public List<NombreValor> getBimestre() {
		return bimestre;
	}
	
	public void setBimestre(List<NombreValor> bimestre) {
		this.bimestre = bimestre;
	}

	public String getCboBimestre() {
		return cboBimestre;
	}

	public void setCboBimestre(String cboBimestre) {
		this.cboBimestre = cboBimestre;
	}

	public String getCboPropietario() {
		return cboPropietario;
	}

	public void setCboPropietario(String cboPropietario) {
		this.cboPropietario = cboPropietario;
	}

	public List<ClaveDescripcion> getPropietario() {
		return propietario;
	}

	public void setPropietario(List<ClaveDescripcion> list) {
		this.propietario = list;
	}

	public String getMsj() {
		return msj;
	}

	public void setMsj(String msj) {
		this.msj = msj;
	}

	public List<NombreValor> getAnio() {
		return anio;
	}

	public void setAnio(List<NombreValor> anio) {
		this.anio = anio;
	}

	public  String getCboAnio() {
		return cboAnio;
	}

	public void setCboAnio(String cboAnio) {
		this.cboAnio = cboAnio;
	}
	
}
