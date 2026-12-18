package finanmadrid.forms.seguros;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.SQLConsultaRenovaSeguimiento;

public class ConsultaCampaniasSegurosForm extends BaseForm 
{
	private static final long serialVersionUID = 1L;
	
	private String contrato;
	private String rfc;
	private String nombre;
	private String paterno;
	private String materno;
	
	private String detPolizaNueva;
	
	private List <SQLConsultaRenovaSeguimiento> lstRenovaciones;
	private List <ClaveDescripcion> lstContactado;
	private List <ClaveDescripcion> lstTipoContacto;
	private String cboContactado;
	private String cboTipoContacto;
	
	private List <ClaveDescripcion> lstEstatusSeguimiento;
	private String cboEstatusSeguimiento;
	private List <ClaveDescripcion> lstMotivoRechazo;
	private String cboMotivoRechazo;
	
	private String msg;
	
	private String  detNombre;
	private String  detContrato;
	private String  detTipoPoliza;
	private String  detPolizaActual;
	private String  detPolizaAnterior;
	private String  detInicioVig;
	private String  detFinVig;
	private String  detMensualidadAnt;
	private String  detMensualidadNueva;
	
	private String idContactado;
	private String idTipoContacto;
	private String idEstatusSeguimiento;
	private String idMotivoRechazo;
	private String detObservaciones;
	private String detEmailOriginal;
	private String detEmailSeguimiento;
	private String idPoliza;
	
	private String rbTipoCorreo;
	private String urlPoliza;
	private String idOper;
	private String enviado;
	private String razonSocial;
	
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getPaterno() {
		return paterno;
	}
	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}
	public String getMaterno() {
		return materno;
	}
	public void setMaterno(String materno) {
		this.materno = materno;
	}
	public List<SQLConsultaRenovaSeguimiento> getLstRenovaciones() {
		return lstRenovaciones;
	}
	public void setLstRenovaciones(
			List<SQLConsultaRenovaSeguimiento> lstRenovaciones) {
		this.lstRenovaciones = lstRenovaciones;
	}
	public String getDetPolizaNueva() {
		return detPolizaNueva;
	}
	public void setDetPolizaNueva(String detPolizaNueva) {
		this.detPolizaNueva = detPolizaNueva;
	}
	public List<ClaveDescripcion> getLstContactado() {
		return lstContactado;
	}
	public void setLstContactado(List<ClaveDescripcion> lstContactado) {
		this.lstContactado = lstContactado;
	}
	public String getCboContactado() {
		return cboContactado;
	}
	public void setCboContactado(String cboContactado) {
		this.cboContactado = cboContactado;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getDetNombre() {
		return detNombre;
	}
	public void setDetNombre(String detNombre) {
		this.detNombre = detNombre;
	}
	public String getDetContrato() {
		return detContrato;
	}
	public void setDetContrato(String detContrato) {
		this.detContrato = detContrato;
	}
	public String getDetTipoPoliza() {
		return detTipoPoliza;
	}
	public void setDetTipoPoliza(String detTipoPoliza) {
		this.detTipoPoliza = detTipoPoliza;
	}
	public String getDetPolizaActual() {
		return detPolizaActual;
	}
	public void setDetPolizaActual(String detPolizaActual) {
		this.detPolizaActual = detPolizaActual;
	}
	public String getDetPolizaAnterior() {
		return detPolizaAnterior;
	}
	public void setDetPolizaAnterior(String detPolizaAnterior) {
		this.detPolizaAnterior = detPolizaAnterior;
	}
	public String getDetInicioVig() {
		return detInicioVig;
	}
	public void setDetInicioVig(String detInicioVig) {
		this.detInicioVig = detInicioVig;
	}
	public String getDetFinVig() {
		return detFinVig;
	}
	public void setDetFinVig(String detFinVig) {
		this.detFinVig = detFinVig;
	}
	public String getDetMensualidadAnt() {
		return detMensualidadAnt;
	}
	public void setDetMensualidadAnt(String detMensualidadAnt) {
		this.detMensualidadAnt = detMensualidadAnt;
	}
	public String getDetMensualidadNueva() {
		return detMensualidadNueva;
	}
	public void setDetMensualidadNueva(String detMensualidadNueva) {
		this.detMensualidadNueva = detMensualidadNueva;
	}
	public String getIdContactado() {
		return idContactado;
	}
	public void setIdContactado(String idContactado) {
		this.idContactado = idContactado;
	}
	public String getIdTipoContacto() {
		return idTipoContacto;
	}
	public void setIdTipoContacto(String idTipoContacto) {
		this.idTipoContacto = idTipoContacto;
	}
	public String getIdEstatusSeguimiento() {
		return idEstatusSeguimiento;
	}
	public void setIdEstatusSeguimiento(String idEstatusSeguimiento) {
		this.idEstatusSeguimiento = idEstatusSeguimiento;
	}
	public String getIdMotivoRechazo() {
		return idMotivoRechazo;
	}
	public void setIdMotivoRechazo(String idMotivoRechazo) {
		this.idMotivoRechazo = idMotivoRechazo;
	}
	public List<ClaveDescripcion> getLstTipoContacto() {
		return lstTipoContacto;
	}
	public void setLstTipoContacto(List<ClaveDescripcion> lstTipoContacto) {
		this.lstTipoContacto = lstTipoContacto;
	}
	public String getCboTipoContacto() {
		return cboTipoContacto;
	}
	public void setCboTipoContacto(String cboTipoContacto) {
		this.cboTipoContacto = cboTipoContacto;
	}
	public List<ClaveDescripcion> getLstEstatusSeguimiento() {
		return lstEstatusSeguimiento;
	}
	public void setLstEstatusSeguimiento(
			List<ClaveDescripcion> lstEstatusSeguimiento) {
		this.lstEstatusSeguimiento = lstEstatusSeguimiento;
	}
	public String getCboEstatusSeguimiento() {
		return cboEstatusSeguimiento;
	}
	public void setCboEstatusSeguimiento(String cboEstatusSeguimiento) {
		this.cboEstatusSeguimiento = cboEstatusSeguimiento;
	}
	public List<ClaveDescripcion> getLstMotivoRechazo() {
		return lstMotivoRechazo;
	}
	public void setLstMotivoRechazo(List<ClaveDescripcion> lstMotivoRechazo) {
		this.lstMotivoRechazo = lstMotivoRechazo;
	}
	public String getCboMotivoRechazo() {
		return cboMotivoRechazo;
	}
	public void setCboMotivoRechazo(String cboMotivoRechazo) {
		this.cboMotivoRechazo = cboMotivoRechazo;
	}
	public String getDetObservaciones() {
		return detObservaciones;
	}
	public void setDetObservaciones(String detObservaciones) {
		this.detObservaciones = detObservaciones;
	}
	public String getDetEmailOriginal() {
		return detEmailOriginal;
	}
	public void setDetEmailOriginal(String detEmailOriginal) {
		this.detEmailOriginal = detEmailOriginal;
	}
	public String getDetEmailSeguimiento() {
		return detEmailSeguimiento;
	}
	public void setDetEmailSeguimiento(String detEmailSeguimiento) {
		this.detEmailSeguimiento = detEmailSeguimiento;
	}
	public String getIdPoliza() {
		return idPoliza;
	}
	public void setIdPoliza(String idPoliza) {
		this.idPoliza = idPoliza;
	}
	public String getRbTipoCorreo() {
		return rbTipoCorreo;
	}
	public void setRbTipoCorreo(String rbTipoCorreo) {
		this.rbTipoCorreo = rbTipoCorreo;
	}
	public String getUrlPoliza() {
		return urlPoliza;
	}
	public void setUrlPoliza(String urlPoliza) {
		this.urlPoliza = urlPoliza;
	}
	public String getIdOper() {
		return idOper;
	}
	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}
	public String getEnviado() {
		return enviado;
	}
	public void setEnviado(String enviado) {
		this.enviado = enviado;
	}
	public String getRazonSocial() {
		return razonSocial;
	}
	public void setRazonSocial(String razonSocial) {
		this.razonSocial = razonSocial;
	}
	
	
}
