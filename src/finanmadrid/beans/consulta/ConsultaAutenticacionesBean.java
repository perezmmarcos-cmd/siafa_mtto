package finanmadrid.beans.consulta;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class ConsultaAutenticacionesBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private String txtNombreC = null;
	private String txtPaternoC = null;
	private String txtMaternoC = null;
	private String txtNombreP = null;
	private String txtPaternoP = null;
	private String txtMaternoP = null;
	private String txtFecIni = null;
	private String txtFecFin = null;
	private String op = null;
	
	private List listAutentica = null;

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getTxtFecFin() {
		return txtFecFin;
	}

	public void setTxtFecFin(String txtFecFin) {
		this.txtFecFin = txtFecFin;
	}

	public String getTxtFecIni() {
		return txtFecIni;
	}

	public void setTxtFecIni(String txtFecIni) {
		this.txtFecIni = txtFecIni;
	}

	public String getTxtMaternoC() {
		return txtMaternoC;
	}

	public void setTxtMaternoC(String txtMaternoC) {
		this.txtMaternoC = txtMaternoC;
	}

	public String getTxtMaternoP() {
		return txtMaternoP;
	}

	public void setTxtMaternoP(String txtMaternoP) {
		this.txtMaternoP = txtMaternoP;
	}

	public String getTxtNombreC() {
		return txtNombreC;
	}

	public void setTxtNombreC(String txtNombreC) {
		this.txtNombreC = txtNombreC;
	}

	public String getTxtNombreP() {
		return txtNombreP;
	}

	public void setTxtNombreP(String txtNombreP) {
		this.txtNombreP = txtNombreP;
	}

	public String getTxtPaternoC() {
		return txtPaternoC;
	}

	public void setTxtPaternoC(String txtPaternoC) {
		this.txtPaternoC = txtPaternoC;
	}

	public String getTxtPaternoP() {
		return txtPaternoP;
	}

	public void setTxtPaternoP(String txtPaternoP) {
		this.txtPaternoP = txtPaternoP;
	}

	public List getListAutentica() {
		return listAutentica;
	}

	public void setListAutentica(List listAutentica) {
		this.listAutentica = listAutentica;
	}

}
