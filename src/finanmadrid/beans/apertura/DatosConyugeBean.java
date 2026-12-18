package finanmadrid.beans.apertura;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class DatosConyugeBean implements ValueObject 
{	
	private static final long serialVersionUID = 1L;
	private String txtIdProsOper = null;	
	private String txtIdPersona = null;
    private String txtPaterno = null;
	private String txtNombre = null;
	private String txtMaterno = null;
	private String txtFechaNacimiento = null;
	private String txtRFC = null;
	private String cboProfesion = null;
	private String descProfesion;	
	private String txtPuesto = null;
	private String txtEmpresa = null;
	private String cboGiroEmpresa = null;
	private String descGiroEmpresa;
	private String txtActEmpresa  = null;
	private String cboTipoContrato = null;
	private String desTipoContrato="";
	private String txtContratoAct = null;
	private String txtIngresosFijos = null;
	private String txtIngresosVariables = null;
	private String txtConceptoVariables = null;
	private String txtOtrosIngresos = null;
	private String txtConceptoOtrosIngresos = null;
	private String txtInicioLaboral = null;
	private String msg  = null;
	private List  listaGiro = null;
	private List  listaProfesion = null;
	private List  listaTipoContrato = null;
	
	public String getDescProfesion() {
		return descProfesion;
	}

	public void setDescProfesion(String descProfesion) {
		this.descProfesion = descProfesion;
	}

	public String getDescGiroEmpresa() {
		return descGiroEmpresa;
	}

	public void setDescGiroEmpresa(String descGiroEmpresa) {
		this.descGiroEmpresa = descGiroEmpresa;
	}

	public String getDesTipoContrato() {
		return desTipoContrato;
	}

	public void setDesTipoContrato(String desTipoContrato) {
		this.desTipoContrato = desTipoContrato;
	}

	public String getTxtInicioLaboral() {
		return txtInicioLaboral;
	}

	public void setTxtInicioLaboral(String txtInicioLaboral) {
		this.txtInicioLaboral = txtInicioLaboral;
	}

	public String getCboGiroEmpresa() {
		return cboGiroEmpresa;
	}

	public void setCboGiroEmpresa(String cboGiroEmpresa) {
		this.cboGiroEmpresa = cboGiroEmpresa;
	}

	public String getCboProfesion() {
		return cboProfesion;
	}

	public void setCboProfesion(String cboProfesion) {
		this.cboProfesion = cboProfesion;
	}

	public String getCboTipoContrato() {
		return cboTipoContrato;
	}

	public void setCboTipoContrato(String cboTipoContrato) {
		this.cboTipoContrato = cboTipoContrato;
	}

	public String getTxtActEmpresa() {
		return txtActEmpresa;
	}

	public void setTxtActEmpresa(String txtActEmpresa) {
		this.txtActEmpresa = txtActEmpresa;
	}

	public String getTxtContratoAct() {
		return txtContratoAct;
	}

	public void setTxtContratoAct(String txtContratoAct) {
		this.txtContratoAct = txtContratoAct;
	}

	public String getTxtEmpresa() {
		return txtEmpresa;
	}

	public void setTxtEmpresa(String txtEmpresa) {
		this.txtEmpresa = txtEmpresa;
	}

	public String getTxtIngresosFijos() {
		return txtIngresosFijos;
	}

	public void setTxtIngresosFijos(String txtIngresosFijos) {
		this.txtIngresosFijos = txtIngresosFijos;
	}

	public String getTxtIngresosVariables() {
		return txtIngresosVariables;
	}

	public void setTxtIngresosVariables(String txtIngresosVariables) {
		this.txtIngresosVariables = txtIngresosVariables;
	}

	public String getTxtOtrosIngresos() {
		return txtOtrosIngresos;
	}

	public void setTxtOtrosIngresos(String txtOtrosIngresos) {
		this.txtOtrosIngresos = txtOtrosIngresos;
	}

	public String getTxtPuesto() {
		return txtPuesto;
	}

	public void setTxtPuesto(String txtPuesto) {
		this.txtPuesto = txtPuesto;
	}

	public String getTxtRFC() {
		return txtRFC;
	}

	public void setTxtRFC(String txtRFC) {
		this.txtRFC = txtRFC;
	}

	public String getTxtFechaNacimiento() {
		return txtFechaNacimiento;
	}

	public void setTxtFechaNacimiento(String txtFechaNacimiento) {
		this.txtFechaNacimiento = txtFechaNacimiento;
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

	public String getTxtConceptoVariables() {
		return txtConceptoVariables;
	}

	public void setTxtConceptoVariables(String txtConceptoVariables) {
		this.txtConceptoVariables = txtConceptoVariables;
	}

	public String getTxtConceptoOtrosIngresos() {
		return txtConceptoOtrosIngresos;
	}

	public void setTxtConceptoOtrosIngresos(String txtConceptoOtrosIngresos) {
		this.txtConceptoOtrosIngresos = txtConceptoOtrosIngresos;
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

	public List getListaGiro() {
		return listaGiro;
	}

	public void setListaGiro(List listaGiro) {
		this.listaGiro = listaGiro;
	}

	public List getListaProfesion() {
		return listaProfesion;
	}

	public void setListaProfesion(List listaProfesion) {
		this.listaProfesion = listaProfesion;
	}

	public List getListaTipoContrato() {
		return listaTipoContrato;
	}

	public void setListaTipoContrato(List listaTipoContrato) {
		this.listaTipoContrato = listaTipoContrato;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

}
