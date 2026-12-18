package finanmadrid.forms.apertura.documentos;

import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class FisicaDoc extends ValidatorForm implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private String idPersona = null; // Fisica
	private String idProsOper = null;
	private String rol = null;
	private String chkAutBuro = "";
	private String chkIdeOficial = "";
	private String cboIdOficial = "";
	private String chkComDomicilio = "";
	private String cboDomicilio = "";
	private String chkComIngresos = "";
	private String cboIngreso = "";
	private String chkOtro = "";
	private String txtConceptoOtro = "";

	public String getCboDomicilio() {
		return cboDomicilio;
	}
	public void setCboDomicilio(String cboDomicilio) {
		this.cboDomicilio = cboDomicilio;
	}
	public String getCboIdOficial() {
		return cboIdOficial;
	}
	public void setCboIdOficial(String cboIdOficial) {
		this.cboIdOficial = cboIdOficial;
	}
	public String getCboIngreso() {
		return cboIngreso;
	}
	public void setCboIngreso(String cboIngreso) {
		this.cboIngreso = cboIngreso;
	}
	public String getChkAutBuro() {
		return chkAutBuro;
	}
	public void setChkAutBuro(String chkAutBuro) {
		this.chkAutBuro = chkAutBuro;
	}
	public String getChkComDomicilio() {
		return chkComDomicilio;
	}
	public void setChkComDomicilio(String chkComDomicilio) {
		this.chkComDomicilio = chkComDomicilio;
	}
	public String getChkComIngresos() {
		return chkComIngresos;
	}
	public void setChkComIngresos(String chkComIngresos) {
		this.chkComIngresos = chkComIngresos;
	}
	public String getChkIdeOficial() {
		return chkIdeOficial;
	}
	public void setChkIdeOficial(String chkIdeOficial) {
		this.chkIdeOficial = chkIdeOficial;
	}
	public String getChkOtro() {
		return chkOtro;
	}
	public void setChkOtro(String chkOtro) {
		this.chkOtro = chkOtro;
	}
	public String getTxtConceptoOtro() {
		return txtConceptoOtro;
	}
	public void setTxtConceptoOtro(String txtConceptoOtro) {
		this.txtConceptoOtro = txtConceptoOtro;
	}
	public String getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(String idPersona) {
		this.idPersona = idPersona;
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
	public String getRol() {
		return rol;
	}
	public void setRol(String rol) {
		this.rol = rol;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
}
