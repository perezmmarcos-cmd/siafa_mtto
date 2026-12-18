package finanmadrid.forms.procesos.cobros;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.util.LabelValueBean;

import finanmadrid.beans.procesos.cobros.DomiciliadoBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;

@SuppressWarnings("unchecked")
public class GeneraDomiciliadoForm extends BaseForm implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private String cboBancosDomicilia;
	private String cboBancosCliente;
	private String cboCartera;
	private String cboTipoCuenta;
	private String cboRIA;
	private String txtFechaExIni;
	private String txtFechaExFin;
	private String txtContrato;
	private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	private String archivo;
	private String consucutivo;
	private String path;
	
	private String msg;
	private String checkboxMod;
	private String checkboxExc;	
	private String numReg;
			
	private List<NombreValor> lstBancosDomicilia;	
	private List<NombreValor> lstCarteras;
	private List<NombreValor> lstRIA;
	private List<NombreValor> lstTipoCuenta;
	
	private List<DomiciliadoBean> orderList;	
	
	private String muestraGuardar;	
	private String muestraGenerar;
	 
	
	private List<LabelValueBean> selectedBanks;
	private List<LabelValueBean> allBanks;
	

	private String[] allBanksList = {};
	private String[] selectedBanksList = {};
	
	private String txtBuscaContrato;
	              
	private String datosSeleccionados;

	public String getCboTipoCuenta() {
		return cboTipoCuenta;
	}

	public void setCboTipoCuenta(String cboTipoCuenta) {
		this.cboTipoCuenta = cboTipoCuenta;
	}

	public List<NombreValor> getLstTipoCuenta() {
		return lstTipoCuenta;
	}

	public void setLstTipoCuenta(List<NombreValor> lstTipoCuenta) {
		this.lstTipoCuenta = lstTipoCuenta;
	}

	public String getMuestraGuardar() {
		return muestraGuardar;
	}

	public void setMuestraGuardar(String muestraGuardar) {
		this.muestraGuardar = muestraGuardar;
	}

	public String getCboBancosDomicilia() {
		return cboBancosDomicilia;
	}

	public void setCboBancosDomicilia(String cboBancosDomicilia) {
		this.cboBancosDomicilia = cboBancosDomicilia;
	}

	public String getCboBancosCliente() {
		return cboBancosCliente;
	}

	public void setCboBancosCliente(String cboBancosCliente) {
		this.cboBancosCliente = cboBancosCliente;
	}

	public String getTxtFechaExIni() {
		return txtFechaExIni;
	}

	public void setTxtFechaExIni(String txtFechaExIni) {
		this.txtFechaExIni = txtFechaExIni;
	}

	public String getTxtFechaExFin() {
		return txtFechaExFin;
	}

	public void setTxtFechaExFin(String txtFechaExFin) {
		this.txtFechaExFin = txtFechaExFin;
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

	public List getLstBancosDomicilia() {
		return lstBancosDomicilia;
	}

	public void setLstBancosDomicilia(List lstBancosDomicilia) {
		this.lstBancosDomicilia = lstBancosDomicilia;
	}
/*
	public List getLstBancosCliente() {
		return lstBancosCliente;
	}

	public void setLstBancosCliente(List lstBancosCliente) {
		this.lstBancosCliente = lstBancosCliente;
	}
*/
	public String getTxtContrato() {
		return txtContrato;
	}

	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getArchivo() {
		return archivo;
	}

	public void setArchivo(String archivo) {
		this.archivo = archivo;
	}
	
	public void setOrderList(List<DomiciliadoBean> orderList)
    {
        this.orderList = orderList;
    }
 
    public List<DomiciliadoBean> getOrderList()
    {
        return this.orderList;
    }
    
    public DomiciliadoBean getDomiciliadoBean(int index) {
		if(this.orderList == null)
			this.orderList = new ArrayList();
		if(this.orderList.size() <= index)
		{	
			for(int i = this.orderList.size(); i <= index; i++)
				this.orderList.add(i, new DomiciliadoBean());	
		}			
		return (DomiciliadoBean) this.orderList.get(index);
	}

	public String getConsucutivo() {
		return consucutivo;
	}

	public void setConsucutivo(String consucutivo) {
		this.consucutivo = consucutivo;
	}

	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}



	public String getCheckboxExc() {
		return checkboxExc;
	}

	public void setCheckboxExc(String checkboxExc) {
		this.checkboxExc = checkboxExc;
	}

	public String getCheckboxMod() {
		return checkboxMod;
	}

	public void setCheckboxMod(String checkboxMod) {
		this.checkboxMod = checkboxMod;
	}

	public String getNumReg() {
		return numReg;
	}

	public void setNumReg(String numReg) {
		this.numReg = numReg;
	}

	public String getCboRIA() {
		return cboRIA;
	}

	public void setCboRIA(String cboRIA) {
		this.cboRIA = cboRIA;
	}

	public List getLstRIA() {
		return lstRIA;
	}

	public void setLstRIA(List lstRIA) {
		this.lstRIA = lstRIA;
	}

	public String getCboCartera() {
		return cboCartera;
	}

	public void setCboCartera(String cboCartera) {
		this.cboCartera = cboCartera;
	}

	public List<NombreValor> getLstCarteras() {
		return lstCarteras;
	}
	public void setLstCarteras(List<NombreValor> lstCarteras) {
		this.lstCarteras = lstCarteras;
	}
	 
	public List  getSelectedBanks() {
		return selectedBanks;
	}

	public void setSelectedBanks(List selectedBanks) {
		this.selectedBanks = selectedBanks;
	}

	public List  getAllBanks() {
		return allBanks;
	}

	public void setAllBanks(List allBanks) {
		this.allBanks = allBanks;
	}

	public String[] getAllBanksList() {
		return allBanksList;
	}

	public void setAllBanksList(String[] allBanksList) {
		this.allBanksList = allBanksList;
	}

	public String[] getSelectedBanksList() {
		return selectedBanksList;
	}

	public void setSelectedBanksList(String[] selectedBanksList) {
		this.selectedBanksList = selectedBanksList;
	}

	public String getMuestraGenerar() {
		return muestraGenerar;
	}

	public void setMuestraGenerar(String muestraGenerar) {
		this.muestraGenerar = muestraGenerar;
	}

	public void setTxtBuscaContrato(String txtBuscaContrato) {
		this.txtBuscaContrato = txtBuscaContrato;
	}

	public String getTxtBuscaContrato() {
		return txtBuscaContrato;
	}

	public String getDatosSeleccionados() {
		return datosSeleccionados;
	}

	public void setDatosSeleccionados(String datosSeleccionados) {
		this.datosSeleccionados = datosSeleccionados;
	}

 
 

	 
	
	
	
}
