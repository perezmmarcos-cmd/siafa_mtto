package finanmadrid.beans.apertura.documentos;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.ClaveDescripcion;
@SuppressWarnings("unchecked")
public class FisicaDocBean extends ValidatorForm implements ValueObject{
	private static final long serialVersionUID = 1L;
	private String comNom = "";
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
	
	private List  listaDocId = null;
	private List  listaDocDom = null;
	private List  listaDocIng = null;
	
	private String numeroIdentificacionF;	
	private String numeroIdentificacionFaval;
	
	private String fechaIdentificacionExpiraF; 
	private String fechaIdentificacionExpiraFaval;
	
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
	public String getNumeroIdentificacionFaval() {
		return numeroIdentificacionFaval;
	}
	public void setNumeroIdentificacionFaval(String numeroIdentificacionFaval) {
		this.numeroIdentificacionFaval = numeroIdentificacionFaval;
	}

	public String getFechaIdentificacionExpiraFaval() {
		return fechaIdentificacionExpiraFaval;
	}
	public void setFechaIdentificacionExpiraFaval(
			String fechaIdentificacionExpiraFaval) {
		this.fechaIdentificacionExpiraFaval = fechaIdentificacionExpiraFaval;
	}

	public String getFechaIdentificacionExpiraF() {
		return fechaIdentificacionExpiraF;
	}
	public void setFechaIdentificacionExpiraF(String fechaIdentificacionExpiraF) {
		this.fechaIdentificacionExpiraF = fechaIdentificacionExpiraF;
	}
	public String getNumeroIdentificacionF() {
		return numeroIdentificacionF;
	}
	public void setNumeroIdentificacionF(String numeroIdentificacionF) {
		this.numeroIdentificacionF = numeroIdentificacionF;
	}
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
	public String getComNom() {
		return comNom;
	}
	public void setComNom(String comNom) {
		this.comNom = comNom;
	}
}