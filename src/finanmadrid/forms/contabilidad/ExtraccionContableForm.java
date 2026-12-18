package finanmadrid.forms.contabilidad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;

/**
 * 
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class ExtraccionContableForm extends BaseForm {

	private Long cboTipoProceso;
	private Long cboBanco;
	private Long[] cboCartera;
	private Long cboTipoCobro;
	private Long cboTransaccion;
	private Long cboPeriodo;
	private Long cboTipoArchivo;
	private Long cveTipoPersnoa;
	private Long consumoComercialCombo;
	
	private String txtContrato;
	private String txtFechaInicio;
	private String txtFechaFin;
	
	private List<ClaveDescripcion> lstProcesos;
	private List<ClaveDescripcion> lstTransaccion;
	private List<ClaveDescripcion> lstTiposCobro;
	private List<ClaveDescripcion> lstBancos;
	private List<ClaveDescripcion> lstCartera;
	private List<ClaveDescripcion> lstPeriodos;
	private List<NombreValor> lstTipoArchivo;
	private List<ClaveDescripcion> tipoPersonaList;
	private List<ClaveDescripcion> consmoComercialList;
	private String mensaje = "";
	
	public String getMensaje() {
		return mensaje;
	}

	public void setMensaje(String mensaje) {
		this.mensaje = mensaje;
	}

	public Long[] getCboCartera() {
		return cboCartera;
	}

	public void setCboCartera(Long[] cboCartera) {
		this.cboCartera = cboCartera;
	}

	public Long getCboTipoCobro() {
		return cboTipoCobro;
	}

	public void setCboTipoCobro(Long cboTipoCobro) {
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

	public Long getCboTipoArchivo() {
		return cboTipoArchivo;
	}

	public void setCboTipoArchivo(Long cboTipoArchivo) {
		this.cboTipoArchivo = cboTipoArchivo;
	}

	public Long getCboTipoProceso() {
		return cboTipoProceso;
	}

	public void setCboTipoProceso(Long cboTipoProceso) {
		this.cboTipoProceso = cboTipoProceso;
	}

	public Long getCboBanco() {
		return cboBanco;
	}

	public void setCboBanco(Long cboBanco) {
		this.cboBanco = cboBanco;
	}

	public String getTxtContrato() {
		return txtContrato;
	}

	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}

	public Long getCboTransaccion() {
		return cboTransaccion;
	}

	public void setCboTransaccion(Long cboTransaccion) {
		this.cboTransaccion = cboTransaccion;
	}

	public List<ClaveDescripcion> getLstProcesos() {
		return lstProcesos;
	}

	public void setLstProcesos(List<ClaveDescripcion> lstProcesos) {
		this.lstProcesos = lstProcesos;
	}

	public List<ClaveDescripcion> getLstTransaccion() {
		if (lstTransaccion == null){
			lstTransaccion = new ArrayList<ClaveDescripcion>();
		}
		return lstTransaccion;
	}

	public void setLstTransaccion(List<ClaveDescripcion> lstTransaccion) {
		this.lstTransaccion = lstTransaccion;
	}

	public List<ClaveDescripcion> getLstBancos() {
		return lstBancos;
	}

	public void setLstBancos(List<ClaveDescripcion> lstBancos) {
		this.lstBancos = lstBancos;
	}

	public List<ClaveDescripcion> getLstTiposCobro() {
		return lstTiposCobro;
	}

	public void setLstTiposCobro(List<ClaveDescripcion> lstTiposCobro) {
		this.lstTiposCobro = lstTiposCobro;
	}

	public List<NombreValor> getLstTipoArchivo() {
		return lstTipoArchivo;
	}

	public void setLstTipoArchivo(List<NombreValor> lstTipoArchivo) {
		this.lstTipoArchivo = lstTipoArchivo;
	}

	public List<ClaveDescripcion> getLstCartera() {
		return lstCartera;
	}

	public void setLstCartera(List<ClaveDescripcion> lstCartera) {
		this.lstCartera = lstCartera;
	}

	public List<ClaveDescripcion> getLstPeriodos() {
		return lstPeriodos;
	}

	public void setLstPeriodos(List<ClaveDescripcion> lstPeriodos) {
		this.lstPeriodos = lstPeriodos;
	}

	public Long getCboPeriodo() {
		return cboPeriodo;
	}

	public void setCboPeriodo(Long cboPeriodo) {
		this.cboPeriodo = cboPeriodo;
	}

	public Long getCveTipoPersnoa() {
		return cveTipoPersnoa;
	}

	public void setCveTipoPersnoa(Long cveTipoPersnoa) {
		this.cveTipoPersnoa = cveTipoPersnoa;
	}

	public List<ClaveDescripcion> getTipoPersonaList() {
		return tipoPersonaList;
	}

	public void setTipoPersonaList(List<ClaveDescripcion> tipoPersonaList) {
		this.tipoPersonaList = tipoPersonaList;
	}

	public Long getConsumoComercialCombo() {
		return consumoComercialCombo;
	}

	public void setConsumoComercialCombo(Long consumoComercialCombo) {
		this.consumoComercialCombo = consumoComercialCombo;
	}

	public List<ClaveDescripcion> getConsmoComercialList() {
		return consmoComercialList;
	}

	public void setConsmoComercialList(List<ClaveDescripcion> consmoComercialList) {
		this.consmoComercialList = consmoComercialList;
	}
	
	
}
