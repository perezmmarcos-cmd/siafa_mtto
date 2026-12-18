package finanmadrid.forms.cobranza;



import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.FmatfTHistoricoCartera;

public class CobranzaReporteForm extends BaseForm{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private boolean  	tipoReporte;
	private boolean  	infoReporte;
	private Short 		tipoCartera;
	private String 		idEmpresa;
	private String 		idCobrador;
	private String 		contrato;
	private String 		idsCarteras;
	private  String     fechaInicio;
	private String      fechaFin;
	private boolean     administrador;
	private String      txtFechaReporte1;
	private List<FmatfTHistoricoCartera> listaHistorico;
	private String periodo;
//	private String subOp;
	
	
//	public String getSubOp() {
//		return subOp;
//	}
//	public void setSubOp(String subOp) {
//		this.subOp = subOp;
//	}
	public String getPeriodo() {
		return periodo;
	}
	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	public List<FmatfTHistoricoCartera> getListaHistorico() {
		return listaHistorico;
	}
	public void setListaHistorico(List<FmatfTHistoricoCartera> listaHistorico) {
		this.listaHistorico = listaHistorico;
	}
	public String getTxtFechaReporte1() {
		return txtFechaReporte1;
	}
	public void setTxtFechaReporte1(String txtFechaReporte1) {
		this.txtFechaReporte1 = txtFechaReporte1;
	}
	public boolean isAdministrador() {
		return administrador;
	}
	public void setAdministrador(boolean administrador) {
		this.administrador = administrador;
	}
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
	
	public String getIdsCarteras() {
		return idsCarteras;
	}
	public void setIdsCarteras(String idsCarteras) {
		this.idsCarteras = idsCarteras;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public boolean isInfoReporte() {
		return infoReporte;
	}
	public void setInfoReporte(boolean infoReporte) {
		this.infoReporte = infoReporte;
	}
	
	public String getIdEmpresa() {
		return idEmpresa;
	}
	public void setIdEmpresa(String idEmpresa) {
		this.idEmpresa = idEmpresa;
	}
	public String getIdCobrador() {
		return idCobrador;
	}
	public void setIdCobrador(String idCobrador) {
		this.idCobrador = idCobrador;
	}
		
	public boolean getTipoReporte() {
		return tipoReporte;
	}
	public void setTipoReporte(boolean  tipoReporte) {
		this.tipoReporte = tipoReporte;
	}
	public Short getTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(Short tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
}
