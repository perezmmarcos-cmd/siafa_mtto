package finanmadrid.forms.apertura.pfisicas;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionMapping;

import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;
import finanmadrid.forms.apertura.menu.Menu;

@SuppressWarnings("unchecked")
public class InfEconomicaForm extends BaseForm{
	private static final long serialVersionUID = 1L;

	private String action;
	private Long idUsr;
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
	private String op = null;
	private String idProsOper;
	
	private List listaBanco = null;
	
	private List listaTipoCuenta = null;
	
	private ArrayList menuPrincipal = null;
	
	private ArrayList subMenu = null;

	private String cboRangoEmpleados;
	private List listaRangoEmpleados;
	
	private String cboTipoOrganizacion;
	private List   listaTipoOrganizacion;
	
	private String cboOrigenRecursos;
	
	private List<NombreValor> listaOrigenRecursos  = new ArrayList<NombreValor>();
	
	private String detalleOrigenOtros = null;
	
	private String txtBruto = null;
	
	private String efirma;
	
	
	public String getEfirma() {
		return efirma;
	}
	public void setEfirma(String efirma) {
		this.efirma = efirma;
	}
	public String getCboTipoOrganizacion() {
		return cboTipoOrganizacion;
	}
	public void setCboTipoOrganizacion(String cboTipoOrganizacion) {
		this.cboTipoOrganizacion = cboTipoOrganizacion;
	}
	public List getListaTipoOrganizacion() {
		return listaTipoOrganizacion;
	}
	public void setListaTipoOrganizacion(List listaTipoOrganizacion) {
		this.listaTipoOrganizacion = listaTipoOrganizacion;
	}
	
	
	public String getCboRangoEmpleados() {
		return cboRangoEmpleados;
	}
	public void setCboRangoEmpleados(String cboRangoEmpleados) {
		this.cboRangoEmpleados = cboRangoEmpleados;
	}
	public List getListaRangoEmpleados() {
		return listaRangoEmpleados;
	}
	public void setListaRangoEmpleados(List listaRangoEmpleados) {
		this.listaRangoEmpleados = listaRangoEmpleados;
	}
	
	
	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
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

	public ActionErrors validate(ActionMapping mapping,
			HttpServletRequest request) {
		ActionErrors errores = super.validate(mapping, request);
		return errores;
	}

	public ArrayList getMenuPrincipal() {
		return menuPrincipal;
	}

	public void setMenuPrincipal(ArrayList menuPrincipal) {
		this.menuPrincipal = menuPrincipal;
	}

	public ArrayList getSubMenu() {
		return subMenu;
	}

	public void setSubMenu(ArrayList subMenu) {
		this.subMenu = subMenu;
	}
	
	public void  setDataMenuPrincipal(int index, Menu value )
	{
		this.menuPrincipal.set(index, value);
	}
	
	public void  setDataSubMenu(int index, Menu value )
	{
		this.subMenu.set(index, value);
	}
	
	public void reset()
	{
		this.menuPrincipal = new ArrayList();
		this.subMenu = new ArrayList();
	}

	public List getListaTipoCuenta() {
		return listaTipoCuenta;
	}

	public void setListaTipoCuenta(List listaTipoCuenta) {
		this.listaTipoCuenta = listaTipoCuenta;
	}

	public List getListaBanco() {
		return listaBanco;
	}

	public void setListaBanco(List listaBanco) {
		this.listaBanco = listaBanco;
	}

	public Long getIdUsr() {
		return idUsr;
	}
	public void setIdUsr(Long idUsr) {
		this.idUsr = idUsr;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}
	public String getCboOrigenRecursos() {
		return cboOrigenRecursos;
	}
	public void setCboOrigenRecursos(String cboOrigenRecursos) {
		this.cboOrigenRecursos = cboOrigenRecursos;
	}
	public List<NombreValor> getListaOrigenRecursos() {
		return listaOrigenRecursos;
	}
	public void setListaOrigenRecursos(List<NombreValor> listaOrigenRecursos) {
		this.listaOrigenRecursos = listaOrigenRecursos;
	}
	public String getDetalleOrigenOtros() {
		return detalleOrigenOtros;
	}
	public void setDetalleOrigenOtros(String detalleOrigenOtros) {
		this.detalleOrigenOtros = detalleOrigenOtros;
	}
	public String getTxtBruto() {
		return txtBruto;
	}
	public void setTxtBruto(String txtBruto) {
		this.txtBruto = txtBruto;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	
}
