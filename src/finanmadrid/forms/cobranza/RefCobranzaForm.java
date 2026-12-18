package finanmadrid.forms.cobranza;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.beans.cobranza.RefCobraOperBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;

public class RefCobranzaForm extends BaseForm implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private RefCobraOperBean wrap;
	private String op;
	private String idProsOper;
	private String idRefCobra;
	//private String msg;
	private String contrato;
	private String cliente;
	//data person
	private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	//data address
	private String txtCalle;
	private String txtNoExt;
	private String txtNoInt;
	private String txtCP;
	private String cboEstado;
	private String cboCiudad;
	//data phone
	private String cboTipoTel;
	private String txtLada;
	private String txtTelefono;
	private String txtExt;
	
	private List<NombreValor> lstTpTel;
	

	private List<NombreValor> listCalle;
	private List<NombreValor> listCol;
	private List<NombreValor> listTipo;
	private List<NombreValor> listEdo;
	private List<NombreValor> listCiu;

	private String txtDir_mod;
	private String txtExt_mod;
	private String txtInt_mod;
	private String txtCp_mod;
	private String cboColonia;
	private String cboEdo;
	private String cboCiu;
	private String cboCalle;
	
  	private String cboTipoTel1;
  	
  	private String estadoPuente;
  	private String ciudadPuente;
 	
	public String getEstadoPuente() {
		return estadoPuente;
	}
	public void setEstadoPuente(String estadoPuente) {
		this.estadoPuente = estadoPuente;
	}
	public String getCiudadPuente() {
		return ciudadPuente;
	}
	public void setCiudadPuente(String ciudadPuente) {
		this.ciudadPuente = ciudadPuente;
	}
	public String getCboTipoTel1() {
		return cboTipoTel1;
	}
	public void setCboTipoTel1(String cboTipoTel1) {
		this.cboTipoTel1 = cboTipoTel1;
	}
	
	public List<NombreValor> getListCalle() {
		if(listCalle== null)
			listCalle= new ArrayList<NombreValor>();
		return listCalle;
	}
	public void setListCalle(List<NombreValor> listCalle) {
		this.listCalle = listCalle;
	}
	public List<NombreValor> getListCol() {
		if(listCol== null)
			listCol= new ArrayList<NombreValor>();
		return listCol;
	}
	public void setListCol(List<NombreValor> listCol) {
		this.listCol = listCol;
	}
	public List<NombreValor> getListTipo() {
		if(listTipo== null)
			listTipo= new ArrayList<NombreValor>();
		return listTipo;
	}
	public void setListTipo(List<NombreValor> listTipo) {
		this.listTipo = listTipo;
	}
	public List<NombreValor> getListEdo() {
		if(listEdo== null)
			listEdo= new ArrayList<NombreValor>();
		return listEdo;
	}
	public void setListEdo(List<NombreValor> listEdo) {
		this.listEdo = listEdo;
	}
	public List<NombreValor> getListCiu() {
		if(listCiu== null)
			listCiu= new ArrayList<NombreValor>();
		return listCiu;
	}
	public void setListCiu(List<NombreValor> listCiu) {
		this.listCiu = listCiu;
	}
	public String getTxtDir_mod() {
		return txtDir_mod;
	}
	public void setTxtDir_mod(String txtDirMod) {
		txtDir_mod = txtDirMod;
	}
	public String getTxtExt_mod() {
		return txtExt_mod;
	}
	public void setTxtExt_mod(String txtExtMod) {
		txtExt_mod = txtExtMod;
	}
	public String getTxtInt_mod() {
		return txtInt_mod;
	}
	public void setTxtInt_mod(String txtIntMod) {
		txtInt_mod = txtIntMod;
	}
	public String getTxtCp_mod() {
		return txtCp_mod;
	}
	public void setTxtCp_mod(String txtCpMod) {
		txtCp_mod = txtCpMod;
	}
	public String getCboEdo() {
		return cboEdo;
	}
	public void setCboEdo(String cboEdo) {
		this.cboEdo = cboEdo;
	}
	public String getCboCiu() {
		return cboCiu;
	}
	public void setCboCiu(String cboCiu) {
		this.cboCiu = cboCiu;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	private Long id_accesorio;
	
	public Long getId_accesorio() {
		return id_accesorio;
	}
	public void setId_accesorio(Long idAccesorio) {
		id_accesorio = idAccesorio;
	}
	public String getOp() {
		return op;
	}
	public void setOp(String op) {
		this.op = op;
	}
	/*
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	*/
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
	public String getTxtNombre() {
		return txtNombre;
	}
	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}
	public String getCboCalle() {
		return cboCalle;
	}
	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
	}
	public String getTxtCalle() {
		return txtCalle;
	}
	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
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
	public String getTxtCP() {
		return txtCP;
	}
	public void setTxtCP(String txtCP) {
		this.txtCP = txtCP;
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

	public List<NombreValor> getLstTpTel() {
		return lstTpTel;
	}
	public void setLstTpTel(List<NombreValor> lstTpTel) {
		this.lstTpTel = lstTpTel;
	}
	public RefCobraOperBean getWrap() {
		return wrap;
	}
	public void setWrap(RefCobraOperBean wrap) {
		this.wrap = wrap;
	}
	public String getIdRefCobra() {
		return idRefCobra;
	}
	public void setIdRefCobra(String idRefCobra) {
		this.idRefCobra = idRefCobra;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getCboTipoTel() {
		return cboTipoTel;
	}
	public void setCboTipoTel(String cboTipoTel) {
		this.cboTipoTel = cboTipoTel;
	}
	public String getTxtLada() {
		return txtLada;
	}
	public void setTxtLada(String txtLada) {
		this.txtLada = txtLada;
	}
	public String getTxtTelefono() {
		return txtTelefono;
	}
	public void setTxtTelefono(String txtTelefono) {
		this.txtTelefono = txtTelefono;
	}
	public String getTxtExt() {
		return txtExt;
	}
	public void setTxtExt(String txtExt) {
		this.txtExt = txtExt;
	}
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getCliente() {
		return cliente;
	}
	public void setCliente(String cliente) {
		this.cliente = cliente;
	}
}
