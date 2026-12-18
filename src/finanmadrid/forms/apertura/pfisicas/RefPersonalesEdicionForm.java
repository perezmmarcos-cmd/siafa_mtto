package finanmadrid.forms.apertura.pfisicas;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.comun.dominio.Mensajes;
import finanmadrid.comun.dominio.Str;
import finanmadrid.forms.BaseForm;


@SuppressWarnings("unchecked")
public class RefPersonalesEdicionForm extends BaseForm 
{
	private static final long serialVersionUID = 1L;

private Long idUsr;

public Long getIdUsr() {
	return idUsr;
}
public void setIdUsr(Long idUsr) {
	this.idUsr = idUsr;
}
	private String txtNombre = null;
	private String txtPaterno = null;
	private String txtMaterno = null;
	private String cboCalle = null;
	private String txtCalle = null;
	private String txtNoExt = null;
	private String txtNoInt = null;
	private String txtColonia = null;
	private String txtCP = null;
	private String cboEstado = null;
	private String cboCiudad = null;
	private String cboRelacion = null;
	private String txtAniosConocerlo = null;
	private String cboTipoTel = null;
	private String txtLada = null;
	private String txtTelefono = null;
	private String txtExtension = null;
	private String cboColonia = null;
	private String idRefPersonales = null;
	
	private List listaTelefonos = null;
	private List listaParentescos = null;
	private List listEdo = null;
	private List listCd = null;
	private List listCol = null;
	
	private String op = null;
	
	private String opCP = null;
	
	private List listaCalles = null;

	private String   idProsOper;
	private String 	 mensajeValidador;
	private String 	 visualizarBotones;
	
	public String getVisualizarBotones() {
		return visualizarBotones;
	}
	public void setVisualizarBotones(String visualizarBotones) {
		this.visualizarBotones = visualizarBotones;
	}
	public String getMensajeValidador() {
		return mensajeValidador;
	}
	public void setMensajeValidador(String mensajeValidador) {
		this.mensajeValidador = mensajeValidador;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public List getListaCalles() {
		return listaCalles;
	}

	public void setListaCalles(List listaCalles) {
		this.listaCalles = listaCalles;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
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

	public String getCboEstado() {
		return cboEstado;
	}

	public void setCboEstado(String cboEstado) {
		this.cboEstado = cboEstado;
	}

	public String getCboRelacion() {
		return cboRelacion;
	}

	public void setCboRelacion(String cboRelacion) {
		this.cboRelacion = cboRelacion;
	}

	public String getCboTipoTel() {
		return cboTipoTel;
	}

	public void setCboTipoTel(String cboTipoTel) {
		this.cboTipoTel = cboTipoTel;
	}

	public String getTxtAniosConocerlo() {
		return txtAniosConocerlo;
	}

	public void setTxtAniosConocerlo(String txtAniosConocerlo) {
		this.txtAniosConocerlo = txtAniosConocerlo;
	}

	public String getTxtCalle() {
		return txtCalle;
	}

	public void setTxtCalle(String txtCalle) {
		this.txtCalle = txtCalle;
	}

	public String getTxtColonia() {
		return txtColonia;
	}

	public void setTxtColonia(String txtColonia) {
		this.txtColonia = txtColonia;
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

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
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

	public String getTxtTelefono() {
		return txtTelefono;
	}

	public void setTxtTelefono(String txtTelefono) {
		this.txtTelefono = txtTelefono;
	}
	
	public ActionErrors validate(ActionMapping mapping,HttpServletRequest request) 
	{
		ActionErrors errores = super.validate(mapping, request);
		
		if(Str.tieneValor(op) && op.equals(Mensajes.messages.getMessage("Accion.Alta"))){
			if (!Str.tieneValor(txtCP)){
				txtCP = " ";
			}
			if (!Str.tieneValor(cboCiudad)){
				cboCiudad = " ";
			}
			if (!Str.tieneValor(cboColonia)){
				cboColonia = " ";
			}
		}
		
		return errores;
		
		
		
	}

	public String getCboColonia() {
		return cboColonia;
	}

	public void setCboColonia(String cboColonia) {
		this.cboColonia = cboColonia;
	}

	public String getIdRefPersonales() {
		return idRefPersonales;
	}

	public void setIdRefPersonales(String idRefPersona) {
		this.idRefPersonales = idRefPersona;
	}

	public List getListaTelefonos() {
		return listaTelefonos;
	}

	public void setListaTelefonos(List listaTelefonos) {
		this.listaTelefonos = listaTelefonos;
	}

	public List getListaParentescos() {
		return listaParentescos;
	}

	public void setListaParentescos(List listaParentescos) {
		this.listaParentescos = listaParentescos;
	}

	public List getListCd() {
		if (listCd == null)
			listCd = new ArrayList();
		return listCd;
	}

	public void setListCd(List listCd) {
		this.listCd = listCd;
	}
	

	public List getListCol() {
		if (listCol == null)
			listCol = new ArrayList();
		return listCol;
	}

	public void setListCol(List listCol) {
		this.listCol = listCol;
	}
	

	public List getListEdo() {
		if (listEdo == null)
			listEdo = new ArrayList();
		return listEdo;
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
	
}
