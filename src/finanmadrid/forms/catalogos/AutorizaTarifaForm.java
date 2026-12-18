package finanmadrid.forms.catalogos;

import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;

public class AutorizaTarifaForm extends ValidatorForm implements ValueObject
{	
	private static final long serialVersionUID = 1L;
	private String txtUsuario = null;
	private String txtPassword = null;
	private String txtPasswordNew = null;
	private String txtPasswordNewConf = null;
	private String op = null;
	private String msj = null;
	private String txtAutorizando = null;
	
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

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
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

	public String getTxtAutorizando() {
		return txtAutorizando;
	}

	public void setTxtAutorizando(String txtAutorizando) {
		this.txtAutorizando = txtAutorizando;
	}
	

}
