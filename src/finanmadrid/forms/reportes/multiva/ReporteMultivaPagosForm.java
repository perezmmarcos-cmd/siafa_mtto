package finanmadrid.forms.reportes.multiva;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.reportes.ReportesSiafaForm;

@SuppressWarnings("serial")
public class ReporteMultivaPagosForm extends ReportesSiafaForm {

	private String fechaInicio;
	private String fechaFin;
	private Long periodo;
	private List<ClaveDescripcion> cmbPeriodo = new ArrayList<ClaveDescripcion>();
	private Long cboFormato;
	private List<ClaveDescripcion> formatoList = new ArrayList<ClaveDescripcion>();
	private String cboTipoReporte;
	private List<NombreValor> tipoRerpoteList = new ArrayList<NombreValor>();

	public String getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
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
	public void setCmbPeriodo(List<ClaveDescripcion> cmbPeriodo) {
		this.cmbPeriodo = cmbPeriodo;
	}
	public String getCboTipoReporte() {
		return cboTipoReporte;
	}
	public void setCboTipoReporte(String cboTipoReporte) {
		this.cboTipoReporte = cboTipoReporte;
	}
	public List<NombreValor> getTipoRerpoteList() {
		return tipoRerpoteList;
	}
	public void setTipoRerpoteList(List<NombreValor> tipoRerpoteList) {
		this.tipoRerpoteList = tipoRerpoteList;
	}
	public Long getCboFormato() {
		return cboFormato;
	}
	public void setCboFormato(Long cboFormato) {
		this.cboFormato = cboFormato;
	}
	public List<ClaveDescripcion> getFormatoList() {
		return formatoList;
	}
	public void setFormatoList(List<ClaveDescripcion> formatoList) {
		this.formatoList = formatoList;
	}
	
}
