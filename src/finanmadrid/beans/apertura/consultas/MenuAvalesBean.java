package finanmadrid.beans.apertura.consultas;

import finanmadrid.bo.VO.ValueObject;

public class MenuAvalesBean implements ValueObject 
{	
	private static final long serialVersionUID = 1L;
	private String txtIdProsOper = null;
	private String txtIdPersona = null;
    private String txtNombre = null;
	private String txtPaterno = null;
	private String txtMaterno = null;
	private String txtRFC = null;
	private String cboTipoPersona = null;
    private String op = null;
	private String idPersonaAval = null;
//	private String tipo = null;
	private String activo = null;
	private String strMsg = "";

	public String getStrMsg() {
		return strMsg;
	}

	public void setStrMsg(String strMsg) {
		this.strMsg = strMsg;
	}

	public String getActivo() {
		return activo;
	}

	public void setActivo(String activo) {
		this.activo = activo;
	}

	public String getCboTipoPersona() {
		return cboTipoPersona;
	}

	public void setCboTipoPersona(String cboTipoPersona) {
		this.cboTipoPersona = cboTipoPersona;
	}

	public String getIdPersonaAval() {
		return idPersonaAval;
	}

	public void setIdPersonaAval(String idPersonaAval) {
		this.idPersonaAval = idPersonaAval;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getTxtMaterno() {
		return txtMaterno;
	}

	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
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

	public String getTxtRFC() {
		return txtRFC;
	}

	public void setTxtRFC(String txtRFC) {
		this.txtRFC = txtRFC;
	}

	public String getTxtIdPersona() {
		return txtIdPersona;
	}

	public void setTxtIdPersona(String txtIdPersona) {
		this.txtIdPersona = txtIdPersona;
	}

	public String getTxtIdProsOper() {
		return txtIdProsOper;
	}

	public void setTxtIdProsOper(String txtIdProsOper) {
		this.txtIdProsOper = txtIdProsOper;
	}

}
