package finanmadrid.forms.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.procesos.cobros.CobrosBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;

public class ConsultaCobrosForm extends BaseForm implements ValueObject {	
	private static final long serialVersionUID = 1L;
	
	private String txtFechaPago;
	private String txtFechaPagoFinal;
	private String txtReferencia;
	private String txtArchivo;
	private Long cboBancos;
	private Long cboTipoArchivo;
	private Long cboTipoAplicacion;
	private String cboAplicar;
	private String msg;
	private String checkbox;	
	private String numReg;
	
	private List<ClaveDescripcion> lstBancos = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoArchivo = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoAplicacion = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> lstTipoAplicacionF = new ArrayList<ClaveDescripcion>();
	private List<NombreValor> lstAplicar = new ArrayList<NombreValor>();
	private List<CobrosBean> orderList = new ArrayList<CobrosBean>();	
	private String idDetCobro;
	
	private String muestraTipo;
	private String muestraGuardar;
	private String mensajeProcesoTerminado;
	private String mensajeTerminoAplicacionDelDia;
	private String leyendaCandado;
	private String leyendaCierreActivoParaRenovaciones;
	private String mensajesProcesosCobros;
	
	public String getMensajeTerminoAplicacionDelDia() {
		return mensajeTerminoAplicacionDelDia;
	}

	public void setMensajeTerminoAplicacionDelDia(
			String mensajeTerminoAplicacionDelDia) {
		this.mensajeTerminoAplicacionDelDia = mensajeTerminoAplicacionDelDia;
	}

	public String getMensajeProcesoTerminado() {
		return mensajeProcesoTerminado;
	}

	public void setMensajeProcesoTerminado(String mensajeProcesoTerminado) {
		this.mensajeProcesoTerminado = mensajeProcesoTerminado;
	}

	public Long getCboBancos() {
		return cboBancos;
	}

	public void setCboBancos(Long cboBancos) {
		this.cboBancos = cboBancos;
	}

	public Long getCboTipoArchivo() {
		return cboTipoArchivo;
	}

	public void setCboTipoArchivo(Long cboTipoArchivo) {
		this.cboTipoArchivo = cboTipoArchivo;
	}

	public Long getCboTipoAplicacion() {
		return cboTipoAplicacion;
	}

	public void setCboTipoAplicacion(Long cboTipoAplicacion) {
		this.cboTipoAplicacion = cboTipoAplicacion;
	}

	public String getTxtFechaPago() {
		return txtFechaPago;
	}

	public void setTxtFechaPago(String txtFechaPago) {
		this.txtFechaPago = txtFechaPago;
	}

	public String getTxtFechaPagoFinal() {
		return txtFechaPagoFinal;
	}

	public void setTxtFechaPagoFinal(String txtFechaPagoFinal) {
		this.txtFechaPagoFinal = txtFechaPagoFinal;
	}

	public String getTxtReferencia() {
		return txtReferencia;
	}

	public void setTxtReferencia(String txtReferencia) {
		this.txtReferencia = txtReferencia;
	}

	public String getTxtArchivo() {
		return txtArchivo;
	}

	public void setTxtArchivo(String txtArchivo) {
		this.txtArchivo = txtArchivo;
	}


	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public List<ClaveDescripcion> getLstBancos() {
		return lstBancos;
	}

	public void setLstBancos(List<ClaveDescripcion> lstBancos) {
		this.lstBancos = lstBancos;
	}

	public List<ClaveDescripcion> getLstTipoArchivo() {
		return lstTipoArchivo;
	}

	public void setLstTipoArchivo(List<ClaveDescripcion> lstTipoArchivo) {
		this.lstTipoArchivo = lstTipoArchivo;
	}

	public List<ClaveDescripcion> getLstTipoAplicacion() {
		return lstTipoAplicacion;
	}

	public void setLstTipoAplicacion(List<ClaveDescripcion> lstTipoAplicacion) {
		this.lstTipoAplicacion = lstTipoAplicacion;
	}

	public String getMuestraTipo() {
		return muestraTipo;
	}

	public void setMuestraTipo(String muestraTipo) {
		this.muestraTipo = muestraTipo;
	}

	public String getMuestraGuardar() {
		return muestraGuardar;
	}

	public void setMuestraGuardar(String muestraGuardar) {
		this.muestraGuardar = muestraGuardar;
	}
	
	public void setOrderList(List<CobrosBean> orderList)
    {
        this.orderList = orderList;
    }
 
    public List<CobrosBean> getOrderList()
    {
        return this.orderList;
    }
    
    public CobrosBean getCobrosBean(int index) {
		if(this.orderList == null)
			this.orderList = new ArrayList<CobrosBean>();
		if(this.orderList.size() <= index)
		{	
			for(int i = this.orderList.size(); i <= index; i++)
				this.orderList.add(i, new CobrosBean());	
		}			
		return (CobrosBean) this.orderList.get(index);
	}

	public String getCboAplicar() {
		return cboAplicar;
	}

	public void setCboAplicar(String cboAplicar) {
		this.cboAplicar = cboAplicar;
	}

	public List<NombreValor> getLstAplicar() {
		return lstAplicar;
	}

	public void setLstAplicar(List<NombreValor> lstAplicar) {
		this.lstAplicar = lstAplicar;
	}

	public List<ClaveDescripcion> getLstTipoAplicacionF() {
		return lstTipoAplicacionF;
	}

	public void setLstTipoAplicacionF(List<ClaveDescripcion> lstTipoAplicacionF) {
		this.lstTipoAplicacionF = lstTipoAplicacionF;
	}

	public String getCheckbox() {
		return checkbox;
	}

	public void setCheckbox(String checkbox) {
		this.checkbox = checkbox;
	}

	public String getNumReg() {
		return numReg;
	}

	public void setNumReg(String numReg) {
		this.numReg = numReg;
	}

	public String getIdDetCobro() {
		return idDetCobro;
	}

	public void setIdDetCobro(String idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public String getLeyendaCandado() {
		return leyendaCandado;
	}

	public void setLeyendaCandado(String leyendaCandado) {
		this.leyendaCandado = leyendaCandado;
	}

	public String getLeyendaCierreActivoParaRenovaciones() {
		return leyendaCierreActivoParaRenovaciones;
	}

	public void setLeyendaCierreActivoParaRenovaciones(String leyendaCierreActivoParaRenovaciones) {
		this.leyendaCierreActivoParaRenovaciones = leyendaCierreActivoParaRenovaciones;
	}

	public String getMensajesProcesosCobros() {
		return mensajesProcesosCobros;
	}

	public void setMensajesProcesosCobros(String mensajesProcesosCobros) {
		this.mensajesProcesosCobros = mensajesProcesosCobros;
	}
	
}
