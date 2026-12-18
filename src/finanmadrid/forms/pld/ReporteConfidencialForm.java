package finanmadrid.forms.pld;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

public class ReporteConfidencialForm extends BaseForm{
	private static final long serialVersionUID = 1L;
	
	private Long   tipoReporte;
	private String inusualPreocupante;
	private String numeroContrato;
	private Long   idProsOper;
	private String nombreTitular;
	private Long   inusualidadPrincipal;
	private String descripcion;
	private String mensajeReporte;
	private Long   comboInusualidadPrincipal;
	private Long   comboReporteConfidencial;
	private List<ClaveDescripcion> 	inusualidadPrincipalList;
	private List<ClaveDescripcion> 	reporteConfidencialList;
	
	private Long   idBitacoraConf;
	private String pantallaAdministrador;
	
	public Long getIdBitacoraConf() {
		return idBitacoraConf;
	}
	public void setIdBitacoraConf(Long idBitacoraConf) {
		this.idBitacoraConf = idBitacoraConf;
	}
	public String getPantallaAdministrador() {
		return pantallaAdministrador;
	}
	public void setPantallaAdministrador(String pantallaAdministrador) {
		this.pantallaAdministrador = pantallaAdministrador;
	}
	public String getMensajeReporte() {
		return mensajeReporte;
	}
	public void setMensajeReporte(String mensajeReporte) {
		this.mensajeReporte = mensajeReporte;
	}
	public Long getComboInusualidadPrincipal() {
		return comboInusualidadPrincipal;
	}
	public void setComboInusualidadPrincipal(Long comboInusualidadPrincipal) {
		this.comboInusualidadPrincipal = comboInusualidadPrincipal;
	}
	public Long getComboReporteConfidencial() {
		return comboReporteConfidencial;
	}
	public void setComboReporteConfidencial(Long comboReporteConfidencial) {
		this.comboReporteConfidencial = comboReporteConfidencial;
	}
	public List<ClaveDescripcion> getInusualidadPrincipalList() {
		if(inusualidadPrincipalList ==null){
			inusualidadPrincipalList = new ArrayList<ClaveDescripcion>();
		}
		return inusualidadPrincipalList;
	}
	public void setInusualidadPrincipalList(
			List<ClaveDescripcion> inusualidadPrincipalList) {
		this.inusualidadPrincipalList = inusualidadPrincipalList;
	}
	public List<ClaveDescripcion> getReporteConfidencialList() {
		if(reporteConfidencialList ==null){
			reporteConfidencialList = new ArrayList<ClaveDescripcion>();
		}
		return reporteConfidencialList;
	}
	public void setReporteConfidencialList(
			List<ClaveDescripcion> reporteConfidencialList) {
		this.reporteConfidencialList = reporteConfidencialList;
	}
	public Long getTipoReporte() {
		return tipoReporte;
	}
	public void setTipoReporte(Long tipoReporte) {
		this.tipoReporte = tipoReporte;
	}
	public String getInusualPreocupante() {
		return inusualPreocupante;
	}
	public void setInusualPreocupante(String inusualPreocupante) {
		this.inusualPreocupante = inusualPreocupante;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getNombreTitular() {
		return nombreTitular;
	}
	public void setNombreTitular(String nombreTitular) {
		this.nombreTitular = nombreTitular;
	}
	public Long getInusualidadPrincipal() {
		return inusualidadPrincipal;
	}
	public void setInusualidadPrincipal(Long inusualidadPrincipal) {
		this.inusualidadPrincipal = inusualidadPrincipal;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}
