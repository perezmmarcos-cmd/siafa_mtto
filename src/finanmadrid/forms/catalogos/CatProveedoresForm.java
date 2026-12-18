package finanmadrid.forms.catalogos;

import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.BaseForm;

public class CatProveedoresForm extends BaseForm{
	private static final long serialVersionUID = 1L;
	private Long idProveedorTxt;
	private String contactoTxt;
	private String nombreTxt;
	private String rfcTxt;
	private String numCuentaTxt;
	private String cboCalle;
	private String cboBancos;
	private String txtCuenta1;
	private String txtCuenta2;
	private String txtCuenta3;
	private String txtCuenta4;
	private String txtCuenta5;
	private String txtCuenta6;
	private String txtCuenta7;
	private String txtCuenta8;
	private String txtCuenta9;
	private String txtCuenta10;
	private String txtCuenta11;
	private String txtCuenta12;
	private String txtCuenta13;
	private String txtCuenta14;
	private String txtCuenta15;
	private String txtCuenta16;
	private String txtCuenta17;
	private String txtCuenta18;
	private String txtNoExt;
	private String txtNoInt;
	private String txtCp;
	private String cboEstado;
	private String cboCiudad;
	private String cboColonia;
	private String txtCorreo;
	private String cboAccesorios;
	private String cboTipoTel1;
	private String txtLada1;
	private String txtTel1;
	private String txtTelExt;
	private String txtCalle;;
	private List<ClaveDescripcion> lstBancos;
	private List<ClaveDescripcion> lstCalle;
	private List<ClaveDescripcion> lstEstado;
	private List<ClaveDescripcion> lstCiudad;
	private List<ClaveDescripcion> lstColonia;
	private List<ClaveDescripcion> lstTipoTel1;
	private List<ClaveDescripcion> lstTipoProd;
	private String hdmodif;
	private String msg;
	private String selected;
	
	private String  comboEstatus;
	private String  txtActivo;
	private boolean mostrarSoloConsulta;
	private String  txtCuenta;
	private String  mensajePreventivo;
	
	public String getSelected() {
		return selected;
	}
	public void setSelected(String selected) {
		this.selected = selected;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getHdmodif() {
		return hdmodif;
	}
	public void setHdmodif(String hdmodif) {
		this.hdmodif = hdmodif;
	}
	public String getTxtCalle() {
		return txtCalle;
	}
	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
	}
	public String getCboCalle() {
		return cboCalle;
	}
	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
	}
	public String getCboBancos() {
		return cboBancos;
	}
	public void setCboBancos(String cboBancos) {
		this.cboBancos = cboBancos;
	}
	public String getTxtCuenta1() {
		return txtCuenta1;
	}
	public void setTxtCuenta1(String txtCuenta1) {
		this.txtCuenta1 = txtCuenta1;
	}
	public String getTxtCuenta2() {
		return txtCuenta2;
	}
	public void setTxtCuenta2(String txtCuenta2) {
		this.txtCuenta2 = txtCuenta2;
	}
	public String getTxtCuenta3() {
		return txtCuenta3;
	}
	public void setTxtCuenta3(String txtCuenta3) {
		this.txtCuenta3 = txtCuenta3;
	}
	public String getTxtCuenta4() {
		return txtCuenta4;
	}
	public void setTxtCuenta4(String txtCuenta4) {
		this.txtCuenta4 = txtCuenta4;
	}
	public String getTxtCuenta5() {
		return txtCuenta5;
	}
	public void setTxtCuenta5(String txtCuenta5) {
		this.txtCuenta5 = txtCuenta5;
	}
	public String getTxtCuenta6() {
		return txtCuenta6;
	}
	public void setTxtCuenta6(String txtCuenta6) {
		this.txtCuenta6 = txtCuenta6;
	}
	public String getTxtCuenta7() {
		return txtCuenta7;
	}
	public void setTxtCuenta7(String txtCuenta7) {
		this.txtCuenta7 = txtCuenta7;
	}
	public String getTxtCuenta8() {
		return txtCuenta8;
	}
	public void setTxtCuenta8(String txtCuenta8) {
		this.txtCuenta8 = txtCuenta8;
	}
	public String getTxtCuenta9() {
		return txtCuenta9;
	}
	public void setTxtCuenta9(String txtCuenta9) {
		this.txtCuenta9 = txtCuenta9;
	}
	public String getTxtCuenta10() {
		return txtCuenta10;
	}
	public void setTxtCuenta10(String txtCuenta10) {
		this.txtCuenta10 = txtCuenta10;
	}
	public String getTxtCuenta11() {
		return txtCuenta11;
	}
	public void setTxtCuenta11(String txtCuenta11) {
		this.txtCuenta11 = txtCuenta11;
	}
	public String getTxtCuenta12() {
		return txtCuenta12;
	}
	public void setTxtCuenta12(String txtCuenta12) {
		this.txtCuenta12 = txtCuenta12;
	}
	public String getTxtCuenta13() {
		return txtCuenta13;
	}
	public void setTxtCuenta13(String txtCuenta13) {
		this.txtCuenta13 = txtCuenta13;
	}
	public String getTxtCuenta14() {
		return txtCuenta14;
	}
	public void setTxtCuenta14(String txtCuenta14) {
		this.txtCuenta14 = txtCuenta14;
	}
	public String getTxtCuenta15() {
		return txtCuenta15;
	}
	public void setTxtCuenta15(String txtCuenta15) {
		this.txtCuenta15 = txtCuenta15;
	}
	public String getTxtCuenta16() {
		return txtCuenta16;
	}
	public void setTxtCuenta16(String txtCuenta16) {
		this.txtCuenta16 = txtCuenta16;
	}
	public String getTxtCuenta17() {
		return txtCuenta17;
	}
	public void setTxtCuenta17(String txtCuenta17) {
		this.txtCuenta17 = txtCuenta17;
	}
	public String getTxtCuenta18() {
		return txtCuenta18;
	}
	public void setTxtCuenta18(String txtCuenta18) {
		this.txtCuenta18 = txtCuenta18;
	}
	public String getTxtNoExt() {
		return txtNoExt;
	}
	public void setTxtNoExt(String txtNoExt) {
		this.txtNoExt = txtNoExt;
	}
	public String getTxtNoInt() {
		return txtNoInt;
	}
	public void setTxtNoInt(String txtNoInt) {
		this.txtNoInt = txtNoInt;
	}
	public String getTxtCp() {
		return txtCp;
	}
	public void setTxtCp(String txtCp) {
		this.txtCp = txtCp;
	}
	public String getCboEstado() {
		return cboEstado;
	}
	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
	}
	public String getCboCiudad() {
		return cboCiudad;
	}
	public void setCboCiudad(String cboCiudad) {
		this.cboCiudad = cboCiudad;
	}
	public String getCboColonia() {
		return cboColonia;
	}
	public void setCboColonia(String cboColonia) {
		this.cboColonia = cboColonia;
	}
	public String getTxtCorreo() {
		return txtCorreo;
	}
	public void setTxtCorreo(String txtCorreo) {
		this.txtCorreo = txtCorreo;
	}
	public String getCboAccesorios() {
		return cboAccesorios;
	}
	public void setCboAccesorios(String cboAccesorios) {
		this.cboAccesorios = cboAccesorios;
	}
	public String getCboTipoTel1() {
		return cboTipoTel1;
	}
	public void setCboTipoTel1(String cboTipoTel1) {
		this.cboTipoTel1 = cboTipoTel1;
	}
	public String getTxtLada1() {
		return txtLada1;
	}
	public void setTxtLada1(String txtLada1) {
		this.txtLada1 = txtLada1;
	}
	public String getTxtTel1() {
		return txtTel1;
	}
	public void setTxtTel1(String txtTel1) {
		this.txtTel1 = txtTel1;
	}
	public String getTxtTelExt() {
		return txtTelExt;
	}
	public void setTxtTelExt(String txtTelExt) {
		this.txtTelExt = txtTelExt;
	}
	public Long getIdProveedorTxt() {
		return idProveedorTxt;
	}
	public void setIdProveedorTxt(Long idProveedorTxt) {
		this.idProveedorTxt = idProveedorTxt;
	}
	public String getContactoTxt() {
		return contactoTxt;
	}
	public void setContactoTxt(String contactoTxt) {
		this.contactoTxt = contactoTxt;
	}
	public String getNombreTxt() {
		return nombreTxt;
	}
	public void setNombreTxt(String nombreTxt) {
		this.nombreTxt = nombreTxt;
	}
	public String getRfcTxt() {
		return rfcTxt;
	}
	public void setRfcTxt(String rfcTxt) {
		this.rfcTxt = rfcTxt;
	}
	public String getNumCuentaTxt() {
		return numCuentaTxt;
	}
	public void setNumCuentaTxt(String numCuentaTxt) {
		this.numCuentaTxt = numCuentaTxt;
	}
	public List<ClaveDescripcion> getLstBancos() {
		return lstBancos;
	}
	public void setLstBancos(List<ClaveDescripcion> lstBancos) {
		this.lstBancos = lstBancos;
	}
	public List<ClaveDescripcion> getLstCalle() {
		return lstCalle;
	}
	public void setLstCalle(List<ClaveDescripcion> lstCalle) {
		this.lstCalle = lstCalle;
	}
	public List<ClaveDescripcion> getLstEstado() {
		return lstEstado;
	}
	public void setLstEstado(List<ClaveDescripcion> lstEstado) {
		this.lstEstado = lstEstado;
	}
	public List<ClaveDescripcion> getLstCiudad() {
		return lstCiudad;
	}
	public void setLstCiudad(List<ClaveDescripcion> lstCiudad) {
		this.lstCiudad = lstCiudad;
	}
	public List<ClaveDescripcion> getLstColonia() {
		return lstColonia;
	}
	public void setLstColonia(List<ClaveDescripcion> lstColonia) {
		this.lstColonia = lstColonia;
	}
	public List<ClaveDescripcion> getLstTipoTel1() {
		return lstTipoTel1;
	}
	public void setLstTipoTel1(List<ClaveDescripcion> lstTipoTel1) {
		this.lstTipoTel1 = lstTipoTel1;
	}
	public List<ClaveDescripcion> getLstTipoProd() {
		return lstTipoProd;
	}
	public void setLstTipoProd(List<ClaveDescripcion> lstTipoProd) {
		this.lstTipoProd = lstTipoProd;
	}
	public String getComboEstatus() {
		return comboEstatus;
	}
	public void setComboEstatus(String comboEstatus) {
		this.comboEstatus = comboEstatus;
	}
	public String getTxtActivo() {
		return txtActivo;
	}
	public void setTxtActivo(String txtActivo) {
		this.txtActivo = txtActivo;
	}
	public boolean isMostrarSoloConsulta() {
		return mostrarSoloConsulta;
	}
	public void setMostrarSoloConsulta(boolean mostrarSoloConsulta) {
		this.mostrarSoloConsulta = mostrarSoloConsulta;
	}
	public String getTxtCuenta() {
		return txtCuenta;
	}
	public void setTxtCuenta(String txtCuenta) {
		this.txtCuenta = txtCuenta;
	}
	public String getMensajePreventivo() {
		return mensajePreventivo;
	}
	public void setMensajePreventivo(String mensajePreventivo) {
		this.mensajePreventivo = mensajePreventivo;
	}
	
}
