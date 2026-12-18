package finanmadrid.forms.procesos.pagos;

import java.util.Date;
import java.util.List;

import finanmadrid.forms.BaseForm;

@SuppressWarnings("unchecked")
public class PagoProveedoresForm extends BaseForm  
{	
	private static final long serialVersionUID = 1L;
	private String txtContrato;
	private String txtNombre;
	private String txtPaterno;
    private String txtMaterno;
    private String op;
    private String contrato;
    private String muestraPagos;
    private String usr;
    private Long idUsr;
    private String msg;
    private String ejecutaArchivos;
    private String txtFechaInicio;
    private String txtFechaFin;
    private String cboHoraIni;
    private String cboHoraFin;
    private String cboMinIni;
    private String cboMinFin;
    private List lstMinIni;
    private List lstMinFin;
    private List lstHoraIni;
    private List lstHoraFin;
    private Date fechaIni;
    private Date fechaFin;
    private String cboTipoReporte;
    private String cboPeriodos;
    private String muestraProv;
    
	private List lstPagos;
	private List lstTipoReporte;
	private List lstPeriodos;
	
	private Boolean funcionalidadLocalizadorIndiv;
	
	private String radBanco;
	
	public Boolean getFuncionalidadLocalizadorIndiv() {
		return funcionalidadLocalizadorIndiv;
	}

	public void setFuncionalidadLocalizadorIndiv(Boolean funcionalidadLocalizadorIndiv) {
		this.funcionalidadLocalizadorIndiv = funcionalidadLocalizadorIndiv;
	}

	public String getUsr() {
		return usr;
	}

	public void setUsr(String usr) {
		this.usr = usr;
	}

	public Long getIdUsr() {
		return idUsr;
	}

	public void setIdUsr(Long idUsr) {
		this.idUsr = idUsr;
	}

	public String getTxtContrato() {
		return txtContrato;
	}

	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}

	public String getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}

	public String getTxtPaterno() {
		return txtPaterno;
	}

	public void setTxtPaterno(String txtPaterno) {
		this.txtPaterno = txtPaterno;
	}

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}

	public List getLstPagos() {
		return lstPagos;
	}

	public void setLstPagos(List lstPagos) {
		this.lstPagos = lstPagos;
	}

	public String getMuestraPagos() {
		return muestraPagos;
	}

	public void setMuestraPagos(String muestraPagos) {
		this.muestraPagos = muestraPagos;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getEjecutaArchivos() {
		return ejecutaArchivos;
	}

	public void setEjecutaArchivos(String ejecutaArchivos) {
		this.ejecutaArchivos = ejecutaArchivos;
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

	public List getLstMinIni() {
		return lstMinIni;
	}

	public void setLstMinIni(List lstMinIni) {
		this.lstMinIni = lstMinIni;
	}

	public List getLstMinFin() {
		return lstMinFin;
	}

	public void setLstMinFin(List lstMinFin) {
		this.lstMinFin = lstMinFin;
	}

	public List getLstHoraIni() {
		return lstHoraIni;
	}

	public void setLstHoraIni(List lstHoraIni) {
		this.lstHoraIni = lstHoraIni;
	}

	public List getLstHoraFin() {
		return lstHoraFin;
	}

	public void setLstHoraFin(List lstHoraFin) {
		this.lstHoraFin = lstHoraFin;
	}

	public String getCboHoraIni() {
		return cboHoraIni;
	}

	public void setCboHoraIni(String cboHoraIni) {
		this.cboHoraIni = cboHoraIni;
	}

	public String getCboHoraFin() {
		return cboHoraFin;
	}

	public void setCboHoraFin(String cboHoraFin) {
		this.cboHoraFin = cboHoraFin;
	}

	public String getCboMinIni() {
		return cboMinIni;
	}

	public void setCboMinIni(String cboMinIni) {
		this.cboMinIni = cboMinIni;
	}

	public String getCboMinFin() {
		return cboMinFin;
	}

	public void setCboMinFin(String cboMinFin) {
		this.cboMinFin = cboMinFin;
	}

	public Date getFechaIni() {
		return fechaIni;
	}

	public void setFechaIni(Date fechaIni) {
		this.fechaIni = fechaIni;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public String getCboTipoReporte() {
		return cboTipoReporte;
	}

	public void setCboTipoReporte(String cboTipoReporte) {
		this.cboTipoReporte = cboTipoReporte;
	}

	public List getLstTipoReporte() {
		return lstTipoReporte;
	}

	public void setLstTipoReporte(List lstTipoReporte) {
		this.lstTipoReporte = lstTipoReporte;
	}

	public String getMuestraProv() {
		return muestraProv;
	}

	public void setMuestraProv(String muestraProv) {
		this.muestraProv = muestraProv;
	}

	public String getCboPeriodos() {
		return cboPeriodos;
	}

	public void setCboPeriodos(String cboPeriodos) {
		this.cboPeriodos = cboPeriodos;
	}

	public List getLstPeriodos() {
		return lstPeriodos;
	}

	public void setLstPeriodos(List lstPeriodos) {
		this.lstPeriodos = lstPeriodos;
	}

	public String getRadBanco() {
		return radBanco;
	}

	public void setRadBanco(String radBanco) {
		this.radBanco = radBanco;
	}
  

}
