package finanmadrid.forms.comision;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.comision.ComisionBean;
import finanmadrid.beans.comision.PagoComisionBean;
import finanmadrid.beans.procesos.conta.PagoContableBean;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatComisionistas;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.PagoComisiones;
import finanmadrid.persistencia.pojo.ResidenciaMovtosCotizacion;

/**
 * 
 * @author jbalderas
 *
 */
public class ComisionForm extends BaseForm {
	private static final long serialVersionUID = 1L;
	private PagoComisionBean pago;
	private PagoContableBean contable;

	private String txtContrato;
	private String txtNombre;
	private String txtComisionIni;
	private String txtComisionAct;
	private String txtComisionPagada;
	private String txtRfcCmta;
	private String txtNombreCmta;
	private String txtPaternoCmta;
	private String txtMaternoCmta;
//	private String impAsignable;

	private String idOper;
	private String idComisionista;
	private String idLst;
	private String idPagoCom;
	private String muestraCmta = "N";
	private String muestraPagos = "N";
	private String msgPagos;
	private String msgCmta;
	private String msg;
	private String comable;
	private Double totalFinanciado;
	private String txtTarifa;
	private Double tasa;
	private Double totalComision;
	private Double finalComision;
	private Double pagadaComision;
	private Double valorTarifa;

	private List<ComisionBean> orderList;
	private List<NombreValor> lstFormaPago;
	private List<CatPerfiles> perfiles;
	private List<CatComisionistas> lsComisionistas = new ArrayList<CatComisionistas>();
	private List<PagoComisiones> lstConsultaPago = new ArrayList<PagoComisiones>();
	private List<ResidenciaMovtosCotizacion> financiamientos = new ArrayList<ResidenciaMovtosCotizacion>();
	
	private String fechaInicio;
	private String fechaFin;
	private String cboHoraIni;
	private String cboMinIni;
	private String cboHoraFin;
	private String cboMinFin;
	private List<?> lstHoraIni;
	private List<?> lstMinIni;
	private List<?> lstHoraFin;
	private List<?> lstMinFin;
	
	
	public List<?> getLstHoraIni() {
		return lstHoraIni;
	}

	public void setLstHoraIni(List<?> lstHoraIni) {
		this.lstHoraIni = lstHoraIni;
	}

	public List<?> getLstMinIni() {
		return lstMinIni;
	}

	public void setLstMinIni(List<?> lstMinIni) {
		this.lstMinIni = lstMinIni;
	}

	public List<?> getLstHoraFin() {
		return lstHoraFin;
	}

	public void setLstHoraFin(List<?> lstHoraFin) {
		this.lstHoraFin = lstHoraFin;
	}

	public List<?> getLstMinFin() {
		return lstMinFin;
	}

	public void setLstMinFin(List<?> lstMinFin) {
		this.lstMinFin = lstMinFin;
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

	public String getCboHoraIni() {
		return cboHoraIni;
	}

	public void setCboHoraIni(String cboHoraIni) {
		this.cboHoraIni = cboHoraIni;
	}

	public String getCboMinIni() {
		return cboMinIni;
	}

	public void setCboMinIni(String cboMinIni) {
		this.cboMinIni = cboMinIni;
	}

	public String getCboHoraFin() {
		return cboHoraFin;
	}

	public void setCboHoraFin(String cboHoraFin) {
		this.cboHoraFin = cboHoraFin;
	}

	public String getCboMinFin() {
		return cboMinFin;
	}

	public void setCboMinFin(String cboMinFin) {
		this.cboMinFin = cboMinFin;
	}

	public String getTxtContrato() {
		return txtContrato;
	}

	public PagoContableBean getContable() {
		return contable;
	}

	public void setContable(PagoContableBean contable) {
		this.contable = contable;
	}

	public PagoComisionBean getPago() {
		return pago;
	}

	public void setPago(PagoComisionBean pago) {
		this.pago = pago;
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

	public String getTxtComisionIni() {
		return txtComisionIni;
	}

	public void setTxtComisionIni(String txtComisionIni) {
		this.txtComisionIni = txtComisionIni;
	}

	public String getTxtComisionAct() {
		return txtComisionAct;
	}

	public void setTxtComisionAct(String txtComisionAct) {
		this.txtComisionAct = txtComisionAct;
	}

	public String getIdOper() {
		return idOper;
	}

	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}

	public String getTxtRfcCmta() {
		return txtRfcCmta;
	}

	public void setTxtRfcCmta(String txtRfcCmta) {
		this.txtRfcCmta = txtRfcCmta;
	}

	public String getTxtNombreCmta() {
		return txtNombreCmta;
	}

	public void setTxtNombreCmta(String txtNombreCmta) {
		this.txtNombreCmta = txtNombreCmta;
	}

	public String getTxtPaternoCmta() {
		return txtPaternoCmta;
	}

	public void setTxtPaternoCmta(String txtPaternoCmta) {
		this.txtPaternoCmta = txtPaternoCmta;
	}

	public String getTxtMaternoCmta() {
		return txtMaternoCmta;
	}

	public void setTxtMaternoCmta(String txtMaternoCmta) {
		this.txtMaternoCmta = txtMaternoCmta;
	}

	public List<CatComisionistas> getLsComisionistas() {
		return lsComisionistas;
	}

	public void setLsComisionistas(List<CatComisionistas> lsComisionistas) {
		this.lsComisionistas = lsComisionistas;
	}

	public String getIdComisionista() {
		return idComisionista;
	}

	public void setIdComisionista(String idComisionista) {
		this.idComisionista = idComisionista;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public void setOrderList(List<ComisionBean> orderList) {
		this.orderList = orderList;
	}

	public List<ComisionBean> getOrderList() {
		return this.orderList;
	}

	public ComisionBean getComisionBean(int index) {
		if (this.orderList == null)
			this.orderList = new ArrayList<ComisionBean>();
		if (this.orderList.size() <= index) {
			for (int i = this.orderList.size(); i <= index; i++)
				this.orderList.add(i, new ComisionBean());
		}
		return (ComisionBean) this.orderList.get(index);
	}

	public String getIdLst() {
		return idLst;
	}

	public void setIdLst(String idLst) {
		this.idLst = idLst;
	}

	public String getMuestraCmta() {
		return muestraCmta;
	}

	public void setMuestraCmta(String muestraCmta) {
		this.muestraCmta = muestraCmta;
	}

	public String getMsgCmta() {
		return msgCmta;
	}

	public void setMsgCmta(String msgCmta) {
		this.msgCmta = msgCmta;
	}

	public String getIdPagoCom() {
		return idPagoCom;
	}

	public void setIdPagoCom(String idPagoCom) {
		this.idPagoCom = idPagoCom;
	}

	public String getMuestraPagos() {
		return muestraPagos;
	}

	public void setMuestraPagos(String muestraPagos) {
		this.muestraPagos = muestraPagos;
	}

	public String getMsgPagos() {
		return msgPagos;
	}

	public void setMsgPagos(String msgPagos) {
		this.msgPagos = msgPagos;
	}

	public List<PagoComisiones> getLstConsultaPago() {
		return lstConsultaPago;
	}

	public void setLstConsultaPago(List<PagoComisiones> lstConsultaPago) {
		this.lstConsultaPago = lstConsultaPago;
	}

	public String getTxtComisionPagada() {
		return txtComisionPagada;
	}

	public void setTxtComisionPagada(String txtComisionPagada) {
		this.txtComisionPagada = txtComisionPagada;
	}

	public List<CatPerfiles> getPerfiles() {
		if (perfiles == null)
			perfiles = new ArrayList<CatPerfiles>();
		return perfiles;
	}

	public void setPerfiles(List<CatPerfiles> perfiles) {
		this.perfiles = perfiles;
	}

//	public String getImpAsignable() {
//		return impAsignable;
//	}
//
//	public void setImpAsignable(String impAsignable) {
//		this.impAsignable = impAsignable;
//	}


	public String getComable() {
		return comable;
	}

	public void setComable(String comable) {
		this.comable = comable;
	}

	public List<NombreValor> getLstFormaPago() {
		return lstFormaPago;
	}

	public void setLstFormaPago(List<NombreValor> lstFormaPago) {
		this.lstFormaPago = lstFormaPago;
	}

	public List<ResidenciaMovtosCotizacion> getFinanciamientos() {
		return financiamientos;
	}

	public void setFinanciamientos(List<ResidenciaMovtosCotizacion> financiamientos) {
		this.financiamientos = financiamientos;
	}

	public Double getTotalFinanciado() {
		return totalFinanciado;
	}

	public void setTotalFinanciado(Double totalFinanciado) {
		this.totalFinanciado = totalFinanciado;
	}

	public String getTxtTarifa() {
		return txtTarifa;
	}

	public void setTxtTarifa(String txtTarifa) {
		this.txtTarifa = txtTarifa;
	}

	public Double getTasa() {
		if (tasa == null){
			tasa = 0.0;
		}
		return tasa;
	}

	public void setTasa(Double tasa) {
		this.tasa = tasa;
	}

	public Double getTotalComision() {
		return totalComision;
	}

	public void setTotalComision(Double totalComision) {
		this.totalComision = totalComision;
	}

	public Double getValorTarifa() {
		return valorTarifa;
	}

	public void setValorTarifa(Double valorTarifa) {
		this.valorTarifa = valorTarifa;
	}

	public Double getFinalComision() {
		return finalComision;
	}

	public void setFinalComision(Double finalComision) {
		this.finalComision = finalComision;
	}

	public Double getPagadaComision() {
		return pagadaComision;
	}

	public void setPagadaComision(Double pagadaComision) {
		this.pagadaComision = pagadaComision;
	}

}
