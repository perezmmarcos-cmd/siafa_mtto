package finanmadrid.forms.procesos.cobros;

import java.util.List;

import org.apache.struts.upload.FormFile;

import finanmadrid.beans.procesos.cobros.CobrosBean;
import finanmadrid.beans.procesos.cobros.PagoManualBean;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;

//@SuppressWarnings("unchecked")
public class PagosManualesForm extends BaseForm
{
	private static final long serialVersionUID = 1L;
	private PagoManualBean bean;
	private String cboBancos;
	private String txtFechaPago;
	private String txtImporte;
	private String txtContrato;
	private String cboAbono;	
	private String msg;
	
	private String hdmodif;
	private List<NombreValor> lstBancos;
	private List<NombreValor> lstAbonos;
	//private List registros;
	private List<CobrosBean> orderList;
	
	private FormFile archivoCobros;
	private Long comboTipoPago;
	private List<ClaveDescripcion> listaTipoPago;
	
	public Long getComboTipoPago() {
		return comboTipoPago;
	}
	public void setComboTipoPago(Long comboTipoPago) {
		this.comboTipoPago = comboTipoPago;
	}
	public List<ClaveDescripcion> getListaTipoPago() {
		return listaTipoPago;
	}
	public void setListaTipoPago(List<ClaveDescripcion> listaTipoPago) {
		this.listaTipoPago = listaTipoPago;
	}
	public FormFile getArchivoCobros() {
		return archivoCobros;
	}
	public void setArchivoCobros(FormFile archivoCobros) {
		this.archivoCobros = archivoCobros;
	}
	public List<CobrosBean> getOrderList() {
		return orderList;
	}
	public void setOrderList(List<CobrosBean> orderList) {
		this.orderList = orderList;
	}/*
	public List getRegistros() {
		return registros;
	}
	public void setRegistros(List registros) {
		this.registros = registros;
	}*/
	public String getCboBancos() {
		return cboBancos;
	}
	public void setCboBancos(String cboBancos) {
		this.cboBancos = cboBancos;
	}
	public String getTxtFechaPago() {
		return txtFechaPago;
	}
	public void setTxtFechaPago(String txtFechaPago) {
		this.txtFechaPago = txtFechaPago;
	}
	public String getTxtImporte() {
		return txtImporte;
	}
	public void setTxtImporte(String txtImporte) {
		this.txtImporte = txtImporte;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public String getCboAbono() {
		return cboAbono;
	}
	public void setCboAbono(String cboAbono) {
		this.cboAbono = cboAbono;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public List<NombreValor> getLstBancos() {
		return lstBancos;
	}
	public void setLstBancos(List<NombreValor> lstBancos) {
		this.lstBancos = lstBancos;
	}
	public List<NombreValor> getLstAbonos() {
		return lstAbonos;
	}
	public void setLstAbonos(List<NombreValor> lstAbonos) {
		this.lstAbonos = lstAbonos;
	}
	public String getHdmodif() {
		return hdmodif;
	}
	public void setHdmodif(String hdmodif) {
		this.hdmodif = hdmodif;
	}
	public PagoManualBean getBean() {
		return bean;
	}
	public void setBean(PagoManualBean bean) {
		this.bean = bean;
	}

}
