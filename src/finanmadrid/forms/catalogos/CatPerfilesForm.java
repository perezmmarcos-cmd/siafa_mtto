package finanmadrid.forms.catalogos;

import java.util.ArrayList;
import java.util.List;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class CatPerfilesForm extends ValidatorForm implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private String cvePerfil;
	private String cveObjeto;
	private String op;
	private String msg;
	private String usr;
	private String txtNombre;
	private String txtDescripcion;
	private String txtCvePerfil;
	private String txtRestricciones;
	private String cboSistema;
	private String cboModulo;
	private String cboPantalla;
	private String cboObjeto;
	private String mostrarObjetos = "N";
	private String mostrarBtnRestric = "N";
	private String mostrarGuardaPerfil = "S";
	private String mostrarEliminarObj = "N";
	private List lstSistema = new ArrayList();
	private List lstModulo = new ArrayList();
	private List lstPantalla = new ArrayList();
	private List lstObjeto = new ArrayList();
	private List lstPerfiles = new ArrayList();

	/**
	 * (P.1) Listas para construir el àrbol de derechos
	 */
	private List lstCompletaObjetos = new ArrayList();
	private List lstCompletaModulo= new ArrayList();
	private List lstCompletaPantalla= new ArrayList();
	private List lstCompletaObjeto= new ArrayList();
	private List lstCompletaModuloNum= new ArrayList();
	private List lstCompletaPantallaNum= new ArrayList();
	private List lstCompletaObjetoNum= new ArrayList();
	private List lstUsrRights = new ArrayList();
	private List lstPerfilObjetos = new ArrayList();
	private List lstPerfilModulo= new ArrayList();
	private List lstPerfilPantalla= new ArrayList();
	private List lstPerfilObjeto= new ArrayList();
	private String checkSeleconado;
	private String checkDeSeleccionado;
	
	
	
	
	
	public List getLstUsrRights() {
		return lstUsrRights;
	}

	public void setLstUsrRights(List lstUsrRights) {
		this.lstUsrRights = lstUsrRights;
	}

	public List getLstCompletaModuloNum() {
		return lstCompletaModuloNum;
	}

	public void setLstCompletaModuloNum(List lstCompletaModuloNum) {
		this.lstCompletaModuloNum = lstCompletaModuloNum;
	}

	public List getLstCompletaPantallaNum() {
		return lstCompletaPantallaNum;
	}

	public void setLstCompletaPantallaNum(List lstCompletaPantallaNum) {
		this.lstCompletaPantallaNum = lstCompletaPantallaNum;
	}

	public List getLstCompletaObjetoNum() {
		return lstCompletaObjetoNum;
	}

	public void setLstCompletaObjetoNum(List lstCompletaObjetoNum) {
		this.lstCompletaObjetoNum = lstCompletaObjetoNum;
	}

	public List getLstCompletaModulo() {
		return lstCompletaModulo;
	}

	public void setLstCompletaModulo(List lstCompletaModulo) {
		this.lstCompletaModulo = lstCompletaModulo;
	}

	public List getLstCompletaPantalla() {
		return lstCompletaPantalla;
	}

	public void setLstCompletaPantalla(List lstCompletaPantalla) {
		this.lstCompletaPantalla = lstCompletaPantalla;
	}

	public List getLstCompletaObjeto() {
		return lstCompletaObjeto;
	}

	public void setLstCompletaObjeto(List lstCompletaObjeto) {
		this.lstCompletaObjeto = lstCompletaObjeto;
	}

	public List getLstCompletaObjetos() {
		return lstCompletaObjetos;
	}

	public void setLstCompletaObjetos(List lstCompletaObjetos) {
		this.lstCompletaObjetos = lstCompletaObjetos;
	}

	public List getLstPerfilModulo() {
		return lstPerfilModulo;
	}

	public void setLstPerfilModulo(List lstPerfilModulo) {
		this.lstPerfilModulo = lstPerfilModulo;
	}

	public List getLstPerfilPantalla() {
		return lstPerfilPantalla;
	}

	public void setLstPerfilPantalla(List lstPerfilPantalla) {
		this.lstPerfilPantalla = lstPerfilPantalla;
	}

	public List getLstPerfilObjeto() {
		return lstPerfilObjeto;
	}

	public void setLstPerfilObjeto(List lstPerfilObjeto) {
		this.lstPerfilObjeto = lstPerfilObjeto;
	}

	public String getCvePerfil() {
		return cvePerfil;
	}

	public void setCvePerfil(String cvePerfil) {
		this.cvePerfil = cvePerfil;
	}

	public String getCveObjeto() {
		return cveObjeto;
	}

	public void setCveObjeto(String cveObjeto) {
		this.cveObjeto = cveObjeto;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public String getUsr() {
		return usr;
	}

	public void setUsr(String usr) {
		this.usr = usr;
	}

	public String getCboPantalla() {
		return cboPantalla;
	}

	public void setCboPantalla(String cboPantalla) {
		this.cboPantalla = cboPantalla;
	}

	public String getCboObjeto() {
		return cboObjeto;
	}

	public void setCboObjeto(String cboObjeto) {
		this.cboObjeto = cboObjeto;
	}

	public List getLstModulo() {
		return lstModulo;
	}

	public void setLstModulo(List lstModulo) {
		this.lstModulo = lstModulo;
	}

	public List getLstPantalla() {
		return lstPantalla;
	}

	public void setLstPantalla(List lstPantalla) {
		this.lstPantalla = lstPantalla;
	}

	public List getLstObjeto() {
		return lstObjeto;
	}

	public void setLstObjeto(List lstObjeto) {
		this.lstObjeto = lstObjeto;
	}

	public List getLstPerfiles() {
		return lstPerfiles;
	}

	public void setLstPerfiles(List lstPerfiles) {
		this.lstPerfiles = lstPerfiles;
	}

	public List getLstPerfilObjetos() {
		return lstPerfilObjetos;
	}

	public void setLstPerfilObjetos(List lstPerfilObjetos) {
		this.lstPerfilObjetos = lstPerfilObjetos;
	}

	public String getCboModulo() {
		return cboModulo;
	}
	
	public void setCboModulo(String cboModulo) {
		this.cboModulo = cboModulo;
	}

	public String getMostrarObjetos() {
		return mostrarObjetos;
	}

	public void setMostrarObjetos(String mostrarObjetos) {
		this.mostrarObjetos = mostrarObjetos;
	}

	public String getMostrarBtnRestric() {
		return mostrarBtnRestric;
	}

	public void setMostrarBtnRestric(String mostrarBtnRestric) {
		this.mostrarBtnRestric = mostrarBtnRestric;
	}

	public String getMostrarGuardaPerfil() {
		return mostrarGuardaPerfil;
	}

	public void setMostrarGuardaPerfil(String mostrarGuardaPerfil) {
		this.mostrarGuardaPerfil = mostrarGuardaPerfil;
	}

	public String getTxtNombre() {
		return txtNombre;
	}

	public void setTxtNombre(String txtNombre) {
		this.txtNombre = txtNombre;
	}

	public String getTxtDescripcion() {
		return txtDescripcion;
	}

	public void setTxtDescripcion(String txtDescripcion) {
		this.txtDescripcion = txtDescripcion;
	}

	public String getTxtCvePerfil() {
		return txtCvePerfil;
	}

	public void setTxtCvePerfil(String txtCvePerfil) {
		this.txtCvePerfil = txtCvePerfil;
	}

	public String getCboSistema() {
		return cboSistema;
	}

	public void setCboSistema(String cboSistema) {
		this.cboSistema = cboSistema;
	}

	public List getLstSistema() {
		return lstSistema;
	}

	public void setLstSistema(List lstSistema) {
		this.lstSistema = lstSistema;
	}

	public String getMostrarEliminarObj() {
		return mostrarEliminarObj;
	}

	public void setMostrarEliminarObj(String mostrarEliminarObj) {
		this.mostrarEliminarObj = mostrarEliminarObj;
	}

	public String getTxtRestricciones() {
		return txtRestricciones;
	}

	public void setTxtRestricciones(String txtRestricciones) {
		this.txtRestricciones = txtRestricciones;
	}
	
	
	public String getCheckSeleconado() {
		return checkSeleconado;
	}

	public void setCheckSeleconado(String checkSeleconado) {
		this.checkSeleconado = checkSeleconado;
	}

	public String getCheckDeSeleccionado() {
		return checkDeSeleccionado;
	}

	public void setCheckDeSeleccionado(String checkDeSeleccionado) {
		this.checkDeSeleccionado = checkDeSeleccionado;
	}
}