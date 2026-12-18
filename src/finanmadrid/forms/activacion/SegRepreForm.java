package finanmadrid.forms.activacion;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.forms.BaseForm;

public class SegRepreForm extends BaseForm implements ValueObject
{
	private static final long serialVersionUID = 1L;
	
	private String idProsOper;
	private String txtRepresen;
	private String txtRFC;
	private String idOper;
	
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getTxtRepresen() {
		return txtRepresen;
	}
	public void setTxtRepresen(String txtRepresen) {
		this.txtRepresen = txtRepresen;
	}
	public String getTxtRFC() {
		return txtRFC;
	}
	public void setTxtRFC(String txtRFC) {
		this.txtRFC = txtRFC;
	}
	public String getIdOper() {
		return idOper;
	}
	public void setIdOper(String idOper) {
		this.idOper = idOper;
	}
}
