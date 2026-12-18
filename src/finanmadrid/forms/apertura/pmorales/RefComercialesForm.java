package finanmadrid.forms.apertura.pmorales;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.validator.ValidatorForm;

import finanmadrid.forms.BaseForm;
import finanmadrid.forms.SiafaBaseForm;

public class RefComercialesForm extends BaseForm{
	private static final long serialVersionUID = 1L;
private Long idUsr;

public Long getIdUsr() {
	return idUsr;
}
public void setIdUsr(Long idUsr) {
	this.idUsr = idUsr;
}

	private String idProsOper = null;
	
	private String txtRazonSocial = null;
	private String cboCalle = null;
	private String txtCalle = null;
	private String txtNoExt = null;
	private String txtNoInt = null;
	private String txtCP = null;
	private String cboEstado = null;
	private String cboCiudad = null;
	private String cboColonia = null;
	private String cboTipoTel = null;
	private String cboRelacion = null;	
	private String txtLada = null;
	private String txtTelefono = null;
	private String txtExtension = null;
	private String idRefComercial = null;
	private String op = null;
	private String opCP = null;
	
	private List listaCalles = null;
	private List listaTelefonos = null;
	private List listaRelaciones= null;
	private List listEdo = null;
	private List listCd = null;
	private List listCol = null;

	public List getListaCalles() {
		return listaCalles;
	}

	public void setListaCalles(List listaCalles) {
		this.listaCalles = listaCalles;
	}

	public List getListaTelefonos() {
		return listaTelefonos;
	}

	public void setListaTelefonos(List listaTelefonos) {
		this.listaTelefonos = listaTelefonos;
	}

	public String getCboCalle() {
		return cboCalle;
	}

	public void setCboCalle(String cboCalle) {
		this.cboCalle = cboCalle;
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

	public String getCboEstado() {
		return cboEstado;
	}

	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
	}

	public String getCboTipoTel() {
		return cboTipoTel;
	}

	public void setCboTipoTel(String cboTipoTel) {
		this.cboTipoTel = cboTipoTel;
	}

	public String getIdRefComercial() {
		return idRefComercial;
	}

	public void setIdRefComercial(String idRefComercial) {
		this.idRefComercial = idRefComercial;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getTxtCalle() {
		return txtCalle;
	}

	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
	}

	public String getTxtCP() {
		return txtCP;
	}

	public void setTxtCP(String txtCP) {
		this.txtCP = txtCP;
	}

	public String getTxtExtension() {
		return txtExtension;
	}

	public void setTxtExtension(String txtExtension) {
		this.txtExtension = txtExtension;
	}

	public String getTxtLada() {
		return txtLada;
	}

	public void setTxtLada(String txtLada) {
		this.txtLada = txtLada;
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

	public String getTxtRazonSocial() {
		return txtRazonSocial;
	}

	public void setTxtRazonSocial(String txtRazonSocial) {
		this.txtRazonSocial = txtRazonSocial;
	}

	public String getTxtTelefono() {
		return txtTelefono;
	}

	public void setTxtTelefono(String txtTelefono) {
		this.txtTelefono = txtTelefono;
	}
	
	public ActionErrors validate(ActionMapping mapping,
			HttpServletRequest request) {
		ActionErrors errores = super.validate(mapping, request);
		return errores;
	}

	public void setListCd(List listCd) {
		this.listCd = listCd;
	}

	public void setListCol(List listCol) {
		this.listCol = listCol;
	}

	public void setListEdo(List listEdo) {
		this.listEdo = listEdo;
	}

	public String getOpCP() {
		return opCP;
	}

	public void setOpCP(String opCP) {
		this.opCP = opCP;
	}
	
	public List getListCd() {
		if (listCd == null)
			listCd = new ArrayList();
		return listCd;
	}
	
	public List getListCol() {
		if (listCol == null)
			listCol = new ArrayList();
		return listCol;
	}
	
	public List getListEdo() {
		if (listEdo == null)
			listEdo = new ArrayList();
		return listEdo;
	}

	public List getListaRelaciones() {
		return listaRelaciones;
	}

	public void setListaRelaciones(List listaRelaciones) {
		this.listaRelaciones = listaRelaciones;
	}

	public String getCboRelacion() {
		return cboRelacion;
	}

	public void setCboRelacion(String cboRelacion) {
		this.cboRelacion = cboRelacion;
	}

	public String getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	
}
