package finanmadrid.beans.apertura.documentos;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;

@SuppressWarnings("unchecked")
public class MoralDocBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private String razon = "";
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
	private List  listaDocId = null;
	private List  listaDocDom = null;
	private List  listaDocIng = null;
	
	private String numeroIdentificacionM;	
	private String numeroIdentificacionMaval;
	
	private String fechaIdentificacionExpiraM; 
	private String fechaIdentificacionExpiraMaval;
	
	private List<ClaveDescripcion> identificacionList;
	private List<ClaveDescripcion> comprobanteList;
	private List<ClaveDescripcion> ingresosList;

	private List<ClaveDescripcion> identificacionListFormateada;
	private List<ClaveDescripcion> comprobanteListFormateada;
	private List<ClaveDescripcion> ingresosListFormateada;
	
	
	public List<ClaveDescripcion> getIdentificacionListFormateada() {
		if(identificacionListFormateada == null){
			identificacionListFormateada = new ArrayList<ClaveDescripcion>();
		}
		return identificacionListFormateada;
	}
	public void setIdentificacionListFormateada(
			List<ClaveDescripcion> identificacionListFormateada) {
		this.identificacionListFormateada = identificacionListFormateada;
	}
	public List<ClaveDescripcion> getComprobanteListFormateada() {
		if(comprobanteListFormateada == null){
			comprobanteListFormateada = new ArrayList<ClaveDescripcion>();
		}
		return comprobanteListFormateada;
	}
	public void setComprobanteListFormateada(
			List<ClaveDescripcion> comprobanteListFormateada) {
		this.comprobanteListFormateada = comprobanteListFormateada;
	}
	public List<ClaveDescripcion> getIngresosListFormateada() {
		if(ingresosListFormateada == null){
			ingresosListFormateada = new ArrayList<ClaveDescripcion>();
		}
		return ingresosListFormateada;
	}
	public void setIngresosListFormateada(
			List<ClaveDescripcion> ingresosListFormateada) {
		this.ingresosListFormateada = ingresosListFormateada;
	}
	
	
	
	public List<ClaveDescripcion> getIdentificacionList() {
		if(identificacionList == null){
			identificacionList = new ArrayList<ClaveDescripcion>();
		}
		return identificacionList;
	}
	public void setIdentificacionList(List<ClaveDescripcion> identificacionList) {
		this.identificacionList = identificacionList;
	}
	public List<ClaveDescripcion> getComprobanteList() {
		if(comprobanteList == null){
			comprobanteList = new ArrayList<ClaveDescripcion>();
		}
		return comprobanteList;
	}
	public void setComprobanteList(List<ClaveDescripcion> comprobanteList) {
		this.comprobanteList = comprobanteList;
	}
	public List<ClaveDescripcion> getIngresosList() {
		if(ingresosList == null){
			ingresosList = new ArrayList<ClaveDescripcion>();
		}
		return ingresosList;
	}
	public void setIngresosList(List<ClaveDescripcion> ingresosList) {
		this.ingresosList = ingresosList;
	}
	
	
	public String getNumeroIdentificacionMaval() {
		return numeroIdentificacionMaval;
	}
	public void setNumeroIdentificacionMaval(String numeroIdentificacionMaval) {
		this.numeroIdentificacionMaval = numeroIdentificacionMaval;
	}
	public String getFechaIdentificacionExpiraMaval() {
		return fechaIdentificacionExpiraMaval;
	}
	public void setFechaIdentificacionExpiraMaval(
			String fechaIdentificacionExpiraMaval) {
		this.fechaIdentificacionExpiraMaval = fechaIdentificacionExpiraMaval;
	}
	public String getFechaIdentificacionExpiraM() {
		return fechaIdentificacionExpiraM;
	}
	public void setFechaIdentificacionExpiraM(String fechaIdentificacionExpiraM) {
		this.fechaIdentificacionExpiraM = fechaIdentificacionExpiraM;
	}
	public String getNumeroIdentificacionM() {
		return numeroIdentificacionM;
	}
	public void setNumeroIdentificacionM(String numeroIdentificacionM) {
		this.numeroIdentificacionM = numeroIdentificacionM;
	}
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
	public String getRazon() {
		return razon;
	}
	public void setRazon(String razon) {
		this.razon = razon;
	}

}