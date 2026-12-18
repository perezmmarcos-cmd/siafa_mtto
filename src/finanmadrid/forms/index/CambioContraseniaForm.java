package finanmadrid.forms.index;

import finanmadrid.forms.BaseForm;

public class CambioContraseniaForm extends BaseForm{	
	private static final long serialVersionUID = 1L;
	private String txtUsuario = null;
	private String txtPassword = null;
	private String txtPasswordNew = null;
	private String txtPasswordNewConf = null;
	private String msj = null;
	private boolean cambioContraseniaUltimaVezCambio = false;
	private boolean validaPopup = false;
	
	public boolean isValidaPopup() {
		return validaPopup;
	}

	public void setValidaPopup(boolean validaPopup) {
		this.validaPopup = validaPopup;
	}

	public boolean isCambioContraseniaUltimaVezCambio() {
		return cambioContraseniaUltimaVezCambio;
	}

	public void setCambioContraseniaUltimaVezCambio(
			boolean cambioContraseniaUltimaVezCambio) {
		this.cambioContraseniaUltimaVezCambio = cambioContraseniaUltimaVezCambio;
	}

	public String getTxtUsuario() {
		return txtUsuario;
	}

	public void setTxtUsuario(String txtUsuario) {
		this.txtUsuario = txtUsuario;
	}

	public String getTxtPassword() {
		return txtPassword;
	}

	public void setTxtPassword(String txtPassword) {
		this.txtPassword = txtPassword;
	}
	public String getMsj() {
		return msj;
	}

	public void setMsj(String msj) {
		this.msj = msj;
	}

	public String getTxtPasswordNew() {
		return txtPasswordNew;
	}

	public void setTxtPasswordNew(String txtPasswordNew) {
		this.txtPasswordNew = txtPasswordNew;
	}

	public String getTxtPasswordNewConf() {
		return txtPasswordNewConf;
	}

	public void setTxtPasswordNewConf(String txtPasswordNewConf) {
		this.txtPasswordNewConf = txtPasswordNewConf;
	}
	

}
