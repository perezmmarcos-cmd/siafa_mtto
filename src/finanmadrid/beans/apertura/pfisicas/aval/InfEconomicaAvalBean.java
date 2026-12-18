package finanmadrid.beans.apertura.pfisicas.aval;

import java.util.List;

import finanmadrid.bo.VO.ValueObject;

public class InfEconomicaAvalBean implements ValueObject {	
	private static final long serialVersionUID = 1L;
	private String txtIdProsOper = null;
	private String txtIdPersona = null;
	private String txtIdPersonaAval = null;
	private String txtNeto = null;
	private String txtFijo = null;
	private String txtVariable = null;
	private String txtConceptoVariable = null;
	private String txtAlquiler = null;
	private String txtOtrosIngresos = null;
	private String txtConceptoOtrosIngresos = null;
	private String cboVehiculoPropio = null;
	private String txtModeloAnio = null;
	private String txtPatrimonio = null;
	private String txtConceptoPatrimonio = null;
	private String cboBanco = null;
	private String cboTipoCta = null;
	private String txtNumCuenta = null;
	private String txtIngresosUlt = null;
	private String txtIngresosPen = null;
	private String txtIngresosAnt = null;
	private String txtEgresosUlt = null;
	private String txtEgresosPen = null;
	private String txtEgresosAnt = null;
	private String txtPromedioUlt = null;
	private String txtPromedioPen = null;
	private String txtPromedioAnt = null;
	
	private List listaBanco = null;
	private List listaTipoCuenta = null;
	
	private Long idOrigenRecursos;
	private String detalleOrigenOtros;
	
	private String cboOrigenRecursos;
	private String efirma;
	private String txtBruto = null;
	
	public String getEfirma() {
		return efirma;
	}

	public void setEfirma(String efirma) {
		this.efirma = efirma;
	}

	public String getCboBanco() {
		return cboBanco;
	}

	public void setCboBanco(String cboBanco) {
		this.cboBanco = cboBanco;
	}

	public String getCboTipoCta() {
		return cboTipoCta;
	}

	public void setCboTipoCta(String cboTipoCta) {
		this.cboTipoCta = cboTipoCta;
	}

	public String getCboVehiculoPropio() {
		return cboVehiculoPropio;
	}

	public void setCboVehiculoPropio(String cboVehiculoPropio) {
		this.cboVehiculoPropio = cboVehiculoPropio;
	}

	public String getTxtAlquiler() {
		return txtAlquiler;
	}

	public void setTxtAlquiler(String txtAlquiler) {
		this.txtAlquiler = txtAlquiler;
	}

	public String getTxtConceptoOtrosIngresos() {
		return txtConceptoOtrosIngresos;
	}

	public void setTxtConceptoOtrosIngresos(String txtConceptoOtrosIngresos) {
		this.txtConceptoOtrosIngresos = txtConceptoOtrosIngresos;
	}

	public String getTxtConceptoPatrimonio() {
		return txtConceptoPatrimonio;
	}

	public void setTxtConceptoPatrimonio(String txtConceptoPatrimonio) {
		this.txtConceptoPatrimonio = txtConceptoPatrimonio;
	}

	public String getTxtConceptoVariable() {
		return txtConceptoVariable;
	}

	public void setTxtConceptoVariable(String txtConceptoVariable) {
		this.txtConceptoVariable = txtConceptoVariable;
	}

	public String getTxtEgresosAnt() {
		return txtEgresosAnt;
	}

	public void setTxtEgresosAnt(String txtEgresosAnt) {
		this.txtEgresosAnt = txtEgresosAnt;
	}

	public String getTxtEgresosPen() {
		return txtEgresosPen;
	}

	public void setTxtEgresosPen(String txtEgresosPen) {
		this.txtEgresosPen = txtEgresosPen;
	}

	public String getTxtEgresosUlt() {
		return txtEgresosUlt;
	}

	public void setTxtEgresosUlt(String txtEgresosUlt) {
		this.txtEgresosUlt = txtEgresosUlt;
	}

	public String getTxtFijo() {
		return txtFijo;
	}

	public void setTxtFijo(String txtFijo) {
		this.txtFijo = txtFijo;
	}

	public String getTxtIngresosAnt() {
		return txtIngresosAnt;
	}

	public void setTxtIngresosAnt(String txtIngresosAnt) {
		this.txtIngresosAnt = txtIngresosAnt;
	}

	public String getTxtIngresosPen() {
		return txtIngresosPen;
	}

	public void setTxtIngresosPen(String txtIngresosPen) {
		this.txtIngresosPen = txtIngresosPen;
	}

	public String getTxtIngresosUlt() {
		return txtIngresosUlt;
	}

	public void setTxtIngresosUlt(String txtIngresosUlt) {
		this.txtIngresosUlt = txtIngresosUlt;
	}

	public String getTxtModeloAnio() {
		return txtModeloAnio;
	}

	public void setTxtModeloAnio(String txtModeloAnio) {
		this.txtModeloAnio = txtModeloAnio;
	}

	public String getTxtNeto() {
		return txtNeto;
	}

	public void setTxtNeto(String txtNeto) {
		this.txtNeto = txtNeto;
	}

	public String getTxtNumCuenta() {
		return txtNumCuenta;
	}

	public void setTxtNumCuenta(String txtNumCuenta) {
		this.txtNumCuenta = txtNumCuenta;
	}

	public String getTxtOtrosIngresos() {
		return txtOtrosIngresos;
	}

	public void setTxtOtrosIngresos(String txtOtrosIngresos) {
		this.txtOtrosIngresos = txtOtrosIngresos;
	}

	public String getTxtPatrimonio() {
		return txtPatrimonio;
	}

	public void setTxtPatrimonio(String txtPatrimonio) {
		this.txtPatrimonio = txtPatrimonio;
	}

	public String getTxtPromedioAnt() {
		return txtPromedioAnt;
	}

	public void setTxtPromedioAnt(String txtPromedioAnt) {
		this.txtPromedioAnt = txtPromedioAnt;
	}

	public String getTxtPromedioPen() {
		return txtPromedioPen;
	}

	public void setTxtPromedioPen(String txtPromedioPen) {
		this.txtPromedioPen = txtPromedioPen;
	}

	public String getTxtPromedioUlt() {
		return txtPromedioUlt;
	}

	public void setTxtPromedioUlt(String txtPromedioUlt) {
		this.txtPromedioUlt = txtPromedioUlt;
	}

	public String getTxtVariable() {
		return txtVariable;
	}

	public void setTxtVariable(String txtVariable) {
		this.txtVariable = txtVariable;
	}

	public String getTxtIdProsOper() {
		return txtIdProsOper;
	}

	public void setTxtIdProsOper(String txtIdProsOper) {
		this.txtIdProsOper = txtIdProsOper;
	}

	public String getTxtIdPersona() {
		return txtIdPersona;
	}

	public void setTxtIdPersona(String txtIdPersona) {
		this.txtIdPersona = txtIdPersona;
	}

	public String getTxtIdPersonaAval() {
		return txtIdPersonaAval;
	}

	public void setTxtIdPersonaAval(String txtIdPersonaAval) {
		this.txtIdPersonaAval = txtIdPersonaAval;
	}

	public List getListaBanco() {
		return listaBanco;
	}

	public void setListaBanco(List listaBanco) {
		this.listaBanco = listaBanco;
	}

	public List getListaTipoCuenta() {
		return listaTipoCuenta;
	}

	public void setListaTipoCuenta(List listaTipoCuenta) {
		this.listaTipoCuenta = listaTipoCuenta;
	}

	public Long getIdOrigenRecursos() {
		return idOrigenRecursos;
	}

	public void setIdOrigenRecursos(Long idOrigenRecursos) {
		this.idOrigenRecursos = idOrigenRecursos;
	}

	public String getDetalleOrigenOtros() {
		return detalleOrigenOtros;
	}

	public void setDetalleOrigenOtros(String detalleOrigenOtros) {
		this.detalleOrigenOtros = detalleOrigenOtros;
	}

	public String getCboOrigenRecursos() {
		return cboOrigenRecursos;
	}

	public void setCboOrigenRecursos(String cboOrigenRecursos) {
		this.cboOrigenRecursos = cboOrigenRecursos;
	}

	public String getTxtBruto() {
		return txtBruto;
	}

	public void setTxtBruto(String txtBruto) {
		this.txtBruto = txtBruto;
	}
	

}
