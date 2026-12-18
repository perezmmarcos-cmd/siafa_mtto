package finanmadrid.forms.comision;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.forms.BaseForm;
import finanmadrid.forms.Paginador;
import finanmadrid.persistencia.pojo.SqlComisionesOperacion;

@SuppressWarnings("serial")
public class ConsultaComisionesForm extends BaseForm  {

	private Paginador attPagOperaciones;
	private String txtContrato;
	private String txtFechaInicio;
	private String txtFechaFin;
	private String txtFechaActual;
	private String txtRfcC;
	private String txtNombreC;
	private String txtPaternoC;
	private String txtMaternoC;
	private String txtRfcA;
	private String txtNombreA;
	private String txtPaternoA;
	private String txtMaternoA;
	private String txtRfcP;
	private String txtNombreP;
	private String txtPaternoP;
	private String txtMaternoP;
	private String actualiza;
	private List<SqlComisionesOperacion> lsConsulta = new ArrayList<SqlComisionesOperacion>();
	private String idNivel1;

	
	public String getIdNivel1() {
		if(idNivel1==null)
			idNivel1= "";
		return idNivel1;
	}

	public void setIdNivel1(String idNivel1) {
		this.idNivel1 = idNivel1;
	}

	public String getTxtFechaInicio() {
		return txtFechaInicio;
	}

	public void setTxtFechaInicio(String txtFechaInicio) {
		this.txtFechaInicio = txtFechaInicio;
	}

	public String getTxtFechaFin() {
		return txtFechaFin;
	}

	public void setTxtFechaFin(String txtFechaFin) {
		this.txtFechaFin = txtFechaFin;
	}

	public String getTxtFechaActual() {
		return txtFechaActual;
	}

	public void setTxtFechaActual(String txtFechaActual) {
		this.txtFechaActual = txtFechaActual;
	}

	public String getTxtRfcC() {
		return txtRfcC;
	}

	public void setTxtRfcC(String txtRfcC) {
		this.txtRfcC = txtRfcC;
	}

	public String getTxtNombreC() {
		return txtNombreC;
	}

	public void setTxtNombreC(String txtNombreC) {
		this.txtNombreC = txtNombreC;
	}

	public String getTxtPaternoC() {
		return txtPaternoC;
	}

	public void setTxtPaternoC(String txtPaternoC) {
		this.txtPaternoC = txtPaternoC;
	}

	public String getTxtMaternoC() {
		return txtMaternoC;
	}

	public void setTxtMaternoC(String txtMaternoC) {
		this.txtMaternoC = txtMaternoC;
	}

	public String getTxtRfcA() {
		return txtRfcA;
	}

	public void setTxtRfcA(String txtRfcA) {
		this.txtRfcA = txtRfcA;
	}

	public String getTxtNombreA() {
		return txtNombreA;
	}

	public void setTxtNombreA(String txtNombreA) {
		this.txtNombreA = txtNombreA;
	}

	public String getTxtPaternoA() {
		return txtPaternoA;
	}

	public void setTxtPaternoA(String txtPaternoA) {
		this.txtPaternoA = txtPaternoA;
	}

	public String getTxtMaternoA() {
		return txtMaternoA;
	}

	public void setTxtMaternoA(String txtMaternoA) {
		this.txtMaternoA = txtMaternoA;
	}

	public String getTxtRfcP() {
		return txtRfcP;
	}

	public void setTxtRfcP(String txtRfcP) {
		this.txtRfcP = txtRfcP;
	}

	public String getTxtNombreP() {
		return txtNombreP;
	}

	public void setTxtNombreP(String txtNombreP) {
		this.txtNombreP = txtNombreP;
	}

	public String getTxtPaternoP() {
		return txtPaternoP;
	}

	public void setTxtPaternoP(String txtPaternoP) {
		this.txtPaternoP = txtPaternoP;
	}

	public String getTxtMaternoP() {
		return txtMaternoP;
	}

	public void setTxtMaternoP(String txtMaternoP) {
		this.txtMaternoP = txtMaternoP;
	}

	public String getTxtContrato() {
		return txtContrato;
	}

	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}

	public String getActualiza() {
		return actualiza;
	}

	public void setActualiza(String actualiza) {
		this.actualiza = actualiza;
	}

	public List<SqlComisionesOperacion> getLsConsulta() {
		if (lsConsulta == null) {
			lsConsulta = new ArrayList<SqlComisionesOperacion>();
		}
		return lsConsulta;
	}

	public void setLsConsulta(List<SqlComisionesOperacion> lsConsulta) {
		this.lsConsulta = lsConsulta;
	}

	public Paginador getAttPagOperaciones() {
		if (attPagOperaciones == null){
			attPagOperaciones = new Paginador("d-16544-p");
		}
		return attPagOperaciones;
	}

	public void setAttPagOperaciones(Paginador attPagOperaciones) {
		this.attPagOperaciones = attPagOperaciones;
	}

}
