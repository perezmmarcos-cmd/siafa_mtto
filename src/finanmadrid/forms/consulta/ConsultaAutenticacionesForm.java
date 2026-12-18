package finanmadrid.forms.consulta;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.persistencia.pojo.VwAutenticaciones;

@SuppressWarnings("serial")
public class ConsultaAutenticacionesForm extends BaseForm {

	private String txtNombreC;
	private String txtPaternoC;
	private String txtMaternoC;
	private String txtNombreP;
	private String txtPaternoP;
	private String txtMaternoP;
	private String txtFecIni;
	private String txtFecFin;
	private String op;
	private List<VwAutenticaciones> lstAutenticaciones;

	
	public void reset(){
		super.reset();
		txtNombreC = null;
		txtPaternoC = null;
		txtMaternoC = null;
		txtNombreP = null;
		txtPaternoP = null;
		txtMaternoP = null;
		txtFecIni = null;
		txtFecFin = null;
		op = null;
		lstAutenticaciones = null;
	}
	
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

	public List<VwAutenticaciones> getLstAutenticaciones() {
		if (lstAutenticaciones == null){
			lstAutenticaciones = new ArrayList<VwAutenticaciones>();
		}
		return lstAutenticaciones;
	}

	public void setLstAutenticaciones(List<VwAutenticaciones> lstAutenticaciones) {
		this.lstAutenticaciones = lstAutenticaciones;
	}

}
