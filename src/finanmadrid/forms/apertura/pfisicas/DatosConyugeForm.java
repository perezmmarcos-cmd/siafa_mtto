package finanmadrid.forms.apertura.pfisicas;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.beans.solicitud.fisica.ConyugeBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.forms.apertura.AperturaBaseForm;

//@SuppressWarnings("unchecked")
public class DatosConyugeForm extends AperturaBaseForm implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private ConyugeBean conyuge;
	
    private String txtPaterno = null;
	private String txtNombre = null;
	private String txtMaterno = null;
	private String txtFechaNacimiento = null;
	private String txtRFC = null;
	private String cboProfesion = null;
	private String txtPuesto = null;
	private String txtEmpresa = null;
	private String cboGiroEmpresa = null;
	private String txtActEmpresa  = null;
	private String cboTipoContrato = null;
	private String txtContratoAct = null;
	private String txtIngresosFijos = null;
	private String txtIngresosVariables = null;
	private String txtConceptoVariables = null;
	private String txtOtrosIngresos = null;
	private String txtConceptoOtrosIngresos = null;
	private String txtInicioLaboral = null;
	private String op = null;
	private String msg  = null;
	
	private List<NombreValor> listaGiro = null;
	private List<NombreValor> listaProfesion = null;
	private List<NombreValor> listaTipoContrato = null;
	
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

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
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

	public ActionErrors validate(ActionMapping mapping, HttpServletRequest request) 
	{
		ActionErrors errores = super.validate(mapping, request);
		return errores;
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

	public String getTxtInicioLaboral() {
		return txtInicioLaboral;
	}

	public void setTxtInicioLaboral(String txtInicioLaboral) {
		this.txtInicioLaboral = txtInicioLaboral;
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

	public List<NombreValor> getListaGiro() {
		return listaGiro;
	}

	public void setListaGiro(List<NombreValor> listaGiro) {
		this.listaGiro = listaGiro;
	}

	public List<NombreValor> getListaProfesion() {
		return listaProfesion;
	}

	public void setListaProfesion(List<NombreValor> listaProfesion) {
		this.listaProfesion = listaProfesion;
	}

	public List<NombreValor> getListaTipoContrato() {
		return listaTipoContrato;
	}

	public void setListaTipoContrato(List<NombreValor> listaTipoContrato) {
		this.listaTipoContrato = listaTipoContrato;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public void setConyuge(ConyugeBean conyuge) {
		this.conyuge = conyuge;
	}

	public ConyugeBean getConyuge() {
		return conyuge;
	}	
	
	/**
	 * obtiene el identificador fisico de la persona de la operacion
	 */
	public Long getIdOwner()
	{
		return Parser.mkLong(getIdPersona());
	}
}
