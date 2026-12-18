package finanmadrid.beans.documentos;

import finanmadrid.bo.VO.ValueObject;

public class ContratoBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private String contrato = "";

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
}
