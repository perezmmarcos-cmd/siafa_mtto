package finanmadrid.forms.pld;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.pld.ReporteConfidencialBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;


public class RptAdminConfidForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	
	private Long   idBitacoraConf;
	private String fechaRecepcionInicial;
	private String fechaRecepcionFinal;
	private Long   idProsOper;
	private Long   comboTipoReporte;
	private Long   comboEstatus;
	private List<ClaveDescripcion> 	tipoReporteList;
	private List<ClaveDescripcion> 	estatusList;
	private List<ReporteConfidencialBean> reporteConfidencialList;
	private String mensajeReporte;
	
	public List<ReporteConfidencialBean> getRepoConfiList() {
		if(reporteConfidencialList==null){
			reporteConfidencialList=new ArrayList<ReporteConfidencialBean>();
		}
		return reporteConfidencialList;
	}
	public void setReporteConfidencialList(
			List<ReporteConfidencialBean> reporteConfidencialList) {
		this.reporteConfidencialList = reporteConfidencialList;
	}
	public Long getComboTipoReporte() {
		return comboTipoReporte;
	}
	public void setComboTipoReporte(Long comboTipoReporte) {
		this.comboTipoReporte = comboTipoReporte;
	}
	public Long getComboEstatus() {
		return comboEstatus;
	}
	public void setComboEstatus(Long comboEstatus) {
		this.comboEstatus = comboEstatus;
	}
	public List<ClaveDescripcion> getTipoReporteList() {
		if(tipoReporteList==null){
			tipoReporteList = new ArrayList<ClaveDescripcion>();
		}
		return tipoReporteList;
	}
	public void setTipoReporteList(List<ClaveDescripcion> tipoReporteList) {
		this.tipoReporteList = tipoReporteList;
	}
	public List<ClaveDescripcion> getEstatusList() {
		if(estatusList==null){
			estatusList = new ArrayList<ClaveDescripcion>();
		}
		return estatusList;
	}
	public void setEstatusList(List<ClaveDescripcion> estatusList) {
		this.estatusList = estatusList;
	}
	
	public String getFechaRecepcionInicial() {
		return fechaRecepcionInicial;
	}
	public void setFechaRecepcionInicial(String fechaRecepcionInicial) {
		this.fechaRecepcionInicial = fechaRecepcionInicial;
	}
	public String getFechaRecepcionFinal() {
		return fechaRecepcionFinal;
	}
	public void setFechaRecepcionFinal(String fechaRecepcionFinal) {
		this.fechaRecepcionFinal = fechaRecepcionFinal;
	}
	public Long getIdBitacoraConf() {
		return idBitacoraConf;
	}
	public void setIdBitacoraConf(Long idBitacoraConf) {
		this.idBitacoraConf = idBitacoraConf;
	}
	public String getMensajeReporte() {
		return mensajeReporte;
	}
	public void setMensajeReporte(String mensajeReporte) {
		this.mensajeReporte = mensajeReporte;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	
	
}
