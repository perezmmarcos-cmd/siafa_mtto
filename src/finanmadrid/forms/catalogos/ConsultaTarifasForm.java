package finanmadrid.forms.catalogos;


import org.apache.struts.validator.ValidatorForm;

import finanmadrid.bo.VO.ValueObject;

public class ConsultaTarifasForm extends ValidatorForm implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private String op;

	public String getOp() {
		return op;
	}
	public void setOp(String txtNombreUsuario) {
		this.op = txtNombreUsuario;
	}
}