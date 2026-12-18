package finanmadrid.forms.index;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.CatUsuarios;

@SuppressWarnings("unchecked")
public class IndexForm extends BaseForm {
	
	private static final long serialVersionUID = 1L;
	
	private String txtuid = null;
	private String txtpwd = null;
	private String txtUserName = "";
	private String txtTipoPres = "";
	private String txtPerfil = "";
	private String txtRfcPres = "";
	private String txtFiltro = "";
	private String msg = "";
	private String op = null;
	private List catPerfil = null;
	private CatUsuarios usr = null;
	private boolean limpiaSesiones = false;
	private boolean validaPopup = false;
	private String origenDePantalla;
	
	public String getOrigenDePantalla() {
		return origenDePantalla;
	}
	public void setOrigenDePantalla(String origenDePantalla) {
		this.origenDePantalla = origenDePantalla;
	}

	
	public boolean isValidaPopup() {
		return validaPopup;
	}

	public void setValidaPopup(boolean validaPopup) {
		this.validaPopup = validaPopup;
	}

	public boolean isLimpiaSesiones() {
		return limpiaSesiones;
	}

	public void setLimpiaSesiones(boolean limpiaSesiones) {
		this.limpiaSesiones = limpiaSesiones;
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

	public String getTxtpwd() {
		return txtpwd;
	}

	public void setTxtpwd(String txtpwd) {
		this.txtpwd = txtpwd;
	}

	public String getTxtuid() {
		return txtuid;
	}

	public void setTxtuid(String txtuid) {
		this.txtuid = txtuid;
	}

	public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) {
		ActionErrors errores = super.validate(mapping, request);
		return errores;
	}

	public String getTxtUserName() {
		return txtUserName;
	}

	public void setTxtUserName(String txtUserName) {
		this.txtUserName = txtUserName;
	}

	public String getTxtTipoPres() {
		return txtTipoPres;
	}

	public void setTxtTipoPres(String txtTipoPres) {
		this.txtTipoPres = txtTipoPres;
	}

	public String getTxtPerfil() {
		return txtPerfil;
	}

	public void setTxtPerfil(String txtPerfil) {
		this.txtPerfil = txtPerfil;
	}

	public String getTxtRfcPres() {
		return txtRfcPres;
	}

	public void setTxtRfcPres(String txtRfcPres) {
		this.txtRfcPres = txtRfcPres;
	}

	public String getTxtFiltro() {
		return txtFiltro;
	}

	public void setTxtFiltro(String txtFiltro) {
		this.txtFiltro = txtFiltro;
	}

	public List getCatPerfil() {
		return catPerfil;
	}

	public void setCatPerfil(List catPerfil) {
		this.catPerfil = catPerfil;
	}

}
