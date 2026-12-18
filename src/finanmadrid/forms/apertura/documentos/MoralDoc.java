package finanmadrid.forms.apertura.documentos;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class MoralDoc implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private String idPersona = null; // Moral
	private String idProsOper = null;
	private String rol = null; //1 titular 2 aval
	private String chkMBuro = "";
	private String chkMDomicilio = "";
	private String cboMDomicilio = "";
	private String chkMIngreso = "";
	private String cboMIngreso = "";
	private String chkMIdentifica = "";
	private String cboMIdOficial = "";
	private String chkMOtro = "";
	private String txtMConceptoOtro = "";
	public String getCboMDomicilio() {
		return cboMDomicilio;
	}
	public void setCboMDomicilio(String cboMDomicilio) {
		this.cboMDomicilio = cboMDomicilio;
	}
	public String getCboMIdOficial() {
		return cboMIdOficial;
	}
	public void setCboMIdOficial(String cboMIdOficial) {
		this.cboMIdOficial = cboMIdOficial;
	}
	public String getCboMIngreso() {
		return cboMIngreso;
	}
	public void setCboMIngreso(String cboMIngreso) {
		this.cboMIngreso = cboMIngreso;
	}
	public String getChkMBuro() {
		return chkMBuro;
	}
	public void setChkMBuro(String chkMBuro) {
		this.chkMBuro = chkMBuro;
	}
	public String getChkMDomicilio() {
		return chkMDomicilio;
	}
	public void setChkMDomicilio(String chkMDomicilio) {
		this.chkMDomicilio = chkMDomicilio;
	}
	public String getChkMIdentifica() {
		return chkMIdentifica;
	}
	public void setChkMIdentifica(String chkMIdentifica) {
		this.chkMIdentifica = chkMIdentifica;
	}
	public String getChkMIngreso() {
		return chkMIngreso;
	}
	public void setChkMIngreso(String chkMIngreso) {
		this.chkMIngreso = chkMIngreso;
	}
	public String getChkMOtro() {
		return chkMOtro;
	}
	public void setChkMOtro(String chkMOtro) {
		this.chkMOtro = chkMOtro;
	}
	public String getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(String idPersona) {
		this.idPersona = idPersona;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getRol() {
		return rol;
	}
	public void setRol(String rol) {
		this.rol = rol;
	}
	public String getTxtMConceptoOtro() {
		return txtMConceptoOtro;
	}
	public void setTxtMConceptoOtro(String txtMConceptoOtro) {
		this.txtMConceptoOtro = txtMConceptoOtro;
	}
	
	private List  listaDocId = null;
	private List  listaDocDom = null;
	private List  listaDocIng = null;

	public List getListaDocDom() {
		return listaDocDom;
	}
	public void setListaDocDom(List listaDocDom) {
		this.listaDocDom = listaDocDom;
	}
	public List getListaDocId() {
		return listaDocId;
	}
	public void setListaDocId(List listaDocId) {
		this.listaDocId = listaDocId;
	}
	public List getListaDocIng() {
		return listaDocIng;
	}
	public void setListaDocIng(List listaDocIng) {
		this.listaDocIng = listaDocIng;
	}

}
