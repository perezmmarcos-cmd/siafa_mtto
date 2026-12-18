package finanmadrid.forms.procesos.contables;

import java.util.List;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;

//@SuppressWarnings("unchecked")
public class ProcesosContablesForm extends BaseForm
{
	private static final long serialVersionUID = 1L;
	
	private String txtPeriodoContable;
	private String cboTipoArchivo;
	private String cboTipoProceso;
	private String cboBanco;
	private String cboCartera;
	private String cboTipoCobro;
	private String cboTransaccion;
	private String txtContrato;
	private String txtFechaInicio;
	private String txtFechaFin;
	private Long id = 0L;
	private Long idPeriodo;
	private String msg1="";
	private String msg2="";
	private String muestraTipo="N";
	private String ejecutaArchivos;
	private String ejecutaTXT;
	private String ejecutaXML;
	private List<NombreValor> lstProcesos;
	private List<NombreValor> lstTransaccion;
	private List<NombreValor> lstBancos;
	private List<NombreValor> lstTiposCobro;
	private List<NombreValor> lstTipoArchivo;
	private List<NombreValor> lstCartera;
	
	public String getCboTipoCobro() {
		return cboTipoCobro;
	}
	public void setCboTipoCobro(String cboTipoCobro) {
		this.cboTipoCobro = cboTipoCobro;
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
	
	public String getTxtPeriodoContable() {
		return txtPeriodoContable;
	}
	public void setTxtPeriodoContable(String periodoContable) {
		this.txtPeriodoContable = periodoContable;
	}
	public String getCboTipoArchivo() {
		return cboTipoArchivo;
	}
	public void setCboTipoArchivo(String cboTipoArchivo) {
		this.cboTipoArchivo = cboTipoArchivo;
	}
	public Long getIdPeriodo() {
		return idPeriodo;
	}
	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getMsg2() {
		return msg2;
	}
	public void setMsg2(String msg2) {
		this.msg2 = msg2;
	}
	public String getCboTipoProceso() {
		return cboTipoProceso;
	}
	public void setCboTipoProceso(String cboTipoProceso) {
		this.cboTipoProceso = cboTipoProceso;
	}
	public String getCboBanco() {
		return cboBanco;
	}
	public void setCboBanco(String cboBanco) {
		this.cboBanco = cboBanco;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public String getMsg1() {
		return msg1;
	}
	public void setMsg1(String msg1) {
		this.msg1 = msg1;
	}
	public String getMuestraTipo() {
		return muestraTipo;
	}
	public void setMuestraTipo(String muestraTipo) {
		this.muestraTipo = muestraTipo;
	}
	public String getEjecutaArchivos() {
		return ejecutaArchivos;
	}
	public void setEjecutaArchivos(String ejecutaArchivos) {
		this.ejecutaArchivos = ejecutaArchivos;
	}
	public String getEjecutaTXT() {
		return ejecutaTXT;
	}
	public void setEjecutaTXT(String ejecutaTXT) {
		this.ejecutaTXT = ejecutaTXT;
	}
	public String getEjecutaXML() {
		return ejecutaXML;
	}
	public void setEjecutaXML(String ejecutaXML) {
		this.ejecutaXML = ejecutaXML;
	}
	public String getCboTransaccion() {
		return cboTransaccion;
	}
	public void setCboTransaccion(String cboTransaccion) {
		this.cboTransaccion = cboTransaccion;
	}
	public List<NombreValor> getLstProcesos() {
		return lstProcesos;
	}
	public void setLstProcesos(List<NombreValor> lstProcesos) {
		this.lstProcesos = lstProcesos;
	}
	public List<NombreValor> getLstTransaccion() {
		return lstTransaccion;
	}
	public void setLstTransaccion(List<NombreValor> lstTransaccion) {
		this.lstTransaccion = lstTransaccion;
	}
	public List<NombreValor> getLstBancos() {
		return lstBancos;
	}
	public void setLstBancos(List<NombreValor> lstBancos) {
		this.lstBancos = lstBancos;
	}
	public List<NombreValor> getLstTiposCobro() {
		return lstTiposCobro;
	}
	public void setLstTiposCobro(List<NombreValor> lstTiposCobro) {
		this.lstTiposCobro = lstTiposCobro;
	}
	public List<NombreValor> getLstTipoArchivo() {
		return lstTipoArchivo;
	}
	public void setLstTipoArchivo(List<NombreValor> lstTipoArchivo) {
		this.lstTipoArchivo = lstTipoArchivo;
	}
	
	public String getCboCartera() {
		return cboCartera;
	}
	public void setCboCartera(String cboCartera) {
		this.cboCartera = cboCartera;
	}
	public List<NombreValor> getLstCartera() {
		return lstCartera;
	}
	public void setLstCartera(List<NombreValor> lstCartera) {
		this.lstCartera = lstCartera;
	}
}
