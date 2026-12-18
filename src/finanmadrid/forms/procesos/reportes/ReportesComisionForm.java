package finanmadrid.forms.procesos.reportes;

import java.util.Date;
import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class ReportesComisionForm extends ValidatorForm implements ValueObject
{
	private static final long serialVersionUID = 1L;

    private String op;
    private Integer tpersona;
    private String contrato;
    private String muestraPagos;
    private String usr;
    private String idUsr;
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
    private String cboTipoPersona;
    private String muestraComision;
    private String muestraProv;
    
	private List lstPagos;
	private List lstTipoPersona;

	public String getUsr() {
		return usr;
	}

	public void setUsr(String usr) {
		this.usr = usr;
	}

	public String getIdUsr() {
		return idUsr;
	}

	public void setIdUsr(String idUsr) {
		this.idUsr = idUsr;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}
//eran
	public Integer getTpersona() {
		return tpersona;
	}

	public void setTpersona(Integer tpersona) {
		this.tpersona = tpersona;
	}
//eran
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
//eran
	public String getCboTipoPersona() {
		return cboTipoPersona;
	}

	public void setCboTipoPersona(String cboTipoPersona) {
		this.cboTipoPersona = cboTipoPersona;
	}

	public List getLstTipoPersona() {
		return lstTipoPersona;
	}

	public void setLstTipoPersona(List lstTipoPersona) {
		this.lstTipoPersona = lstTipoPersona;
	}
//eran
	public String getMuestraComision() {
		return muestraComision;
	}

	public void setMuestraComision(String muestraComision) {
		this.muestraComision = muestraComision;
	}

	public String getMuestraProv() {
		return muestraProv;
	}

	public void setMuestraProv(String muestraProv) {
		this.muestraProv = muestraProv;
	}
  

}
