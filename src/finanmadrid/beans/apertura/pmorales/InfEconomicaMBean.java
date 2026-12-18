package finanmadrid.beans.apertura.pmorales;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.bo.VO.ValueObject;

@SuppressWarnings("unchecked")
public class InfEconomicaMBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private String txtIdProsOper = null;
	private String txtIdPersona = null;
	private String txtFacUltMes = null;
	private String txtFacUltEje = null;
	private String txtUtiUltEje = null;
	private String txtActivo = null;
	private String txtPasivo = null;
	private String txtDeudores = null;
	private String txtAcreedores = null;
	private String txtCapSocial = null;
	private String txtCapContable = null;
	private String txtNumEmp = null;
	private String cboRamoBanxico = null;
	private String cboDescBanxico = null;
	private String cboBanco1 = null;
	private String cboTipoCta1 = null;
	private String txtNumCuenta1 = null;
	private String txtIngresosUlt1 = null;
	private String txtIngresosPen1 = null;
	private String txtIngresosAnt1 = null;
	private String txtEgresosUlt1 = null;
	private String txtEgresosPen1 = null;
	private String txtEgresosAnt1 = null;
	private String txtPromedioUlt1 = null;
	private String txtPromedioPen1 = null;
	private String txtPromedioAnt1 = null;
	private String cboBanco2 = null;
	private String cboTipoCta2 = null;
	private String txtNumCuenta2 = null;
	private String txtIngresosUlt2 = null;
	private String txtIngresosPen2 = null;
	private String txtIngresosAnt2 = null;
	private String txtEgresosUlt2 = null;
	private String txtEgresosPen2 = null;
	private String txtEgresosAnt2 = null;
	private String txtPromedioUlt2 = null;
	private String txtPromedioPen2 = null;
	private String txtPromedioAnt2 = null;
	private String op = null;
	
	private List listRamoBanxico = null;
	private List listDescBanxico = null;
	private List listaBanco = null;
	private List listaTipoCuenta = null;
	
	
	private String txtOtrosPasivos = null;
	private String txtProveedores = null;
	private String txtPasivoCortoPlazo = null;
	private String txtPasivoLargoPlazo = null;
	private String txtActivoFijo = null;
	private String txtActivoCirculante = null;
	
	private Long comboRangoEmpleados;
	private List listaRangoEmpleados;	

	private Long comboTipoOrganizacion;
	private List   listaTipoOrganizacion;
	
	private Long idOrigenRecursos;
	private String detalleOrigenOtros;
	
	private String cboOrigenRecursos;	
	
	
	

	private String utilidadOperativaActualTxt;
	private String utilidadOperativaAnteriorTxt;
	private String ebitdaTxt;
	private String bancosCortoPlazoTxt;
	private String filialesCortoPlazoTxt;
	private String bancosLargoPlazoTxt;
	private String filialesLargoPlazoTxt;
	
	private String utilidadOperativaActualColor;
	private String utilidadOperativaAnteriorColor;
	private String ebitdaColor;
	private String bancosCortoPlazoColor;
	private String filialesCortoPlazoColor;
	private String bancosLargoPlazoColor;
	private String filialesLargoPlazoColor;
	
	public String getUtilidadOperativaActualColor() {
		return utilidadOperativaActualColor;
	}
	public void setUtilidadOperativaActualColor(String utilidadOperativaActualColor) {
		this.utilidadOperativaActualColor = utilidadOperativaActualColor;
	}
	public String getUtilidadOperativaAnteriorColor() {
		return utilidadOperativaAnteriorColor;
	}
	public void setUtilidadOperativaAnteriorColor(
			String utilidadOperativaAnteriorColor) {
		this.utilidadOperativaAnteriorColor = utilidadOperativaAnteriorColor;
	}
	public String getEbitdaColor() {
		return ebitdaColor;
	}
	public void setEbitdaColor(String ebitdaColor) {
		this.ebitdaColor = ebitdaColor;
	}
	public String getBancosCortoPlazoColor() {
		return bancosCortoPlazoColor;
	}
	public void setBancosCortoPlazoColor(String bancosCortoPlazoColor) {
		this.bancosCortoPlazoColor = bancosCortoPlazoColor;
	}
	public String getFilialesCortoPlazoColor() {
		return filialesCortoPlazoColor;
	}
	public void setFilialesCortoPlazoColor(String filialesCortoPlazoColor) {
		this.filialesCortoPlazoColor = filialesCortoPlazoColor;
	}
	public String getBancosLargoPlazoColor() {
		return bancosLargoPlazoColor;
	}
	public void setBancosLargoPlazoColor(String bancosLargoPlazoColor) {
		this.bancosLargoPlazoColor = bancosLargoPlazoColor;
	}
	public String getFilialesLargoPlazoColor() {
		return filialesLargoPlazoColor;
	}
	public void setFilialesLargoPlazoColor(String filialesLargoPlazoColor) {
		this.filialesLargoPlazoColor = filialesLargoPlazoColor;
	}
	
	
	
	public String getUtilidadOperativaActualTxt() {
		return utilidadOperativaActualTxt;
	}
	public void setUtilidadOperativaActualTxt(String utilidadOperativaActualTxt) {
		this.utilidadOperativaActualTxt = utilidadOperativaActualTxt;
	}
	public String getUtilidadOperativaAnteriorTxt() {
		return utilidadOperativaAnteriorTxt;
	}
	public void setUtilidadOperativaAnteriorTxt(String utilidadOperativaAnteriorTxt) {
		this.utilidadOperativaAnteriorTxt = utilidadOperativaAnteriorTxt;
	}
	public String getEbitdaTxt() {
		return ebitdaTxt;
	}
	public void setEbitdaTxt(String ebitdaTxt) {
		this.ebitdaTxt = ebitdaTxt;
	}
	public String getBancosCortoPlazoTxt() {
		return bancosCortoPlazoTxt;
	}
	public void setBancosCortoPlazoTxt(String bancosCortoPlazoTxt) {
		this.bancosCortoPlazoTxt = bancosCortoPlazoTxt;
	}
	public String getFilialesCortoPlazoTxt() {
		return filialesCortoPlazoTxt;
	}
	public void setFilialesCortoPlazoTxt(String filialesCortoPlazoTxt) {
		this.filialesCortoPlazoTxt = filialesCortoPlazoTxt;
	}
	public String getBancosLargoPlazoTxt() {
		return bancosLargoPlazoTxt;
	}
	public void setBancosLargoPlazoTxt(String bancosLargoPlazoTxt) {
		this.bancosLargoPlazoTxt = bancosLargoPlazoTxt;
	}
	public String getFilialesLargoPlazoTxt() {
		return filialesLargoPlazoTxt;
	}
	public void setFilialesLargoPlazoTxt(String filialesLargoPlazoTxt) {
		this.filialesLargoPlazoTxt = filialesLargoPlazoTxt;
	}
	public Long getComboTipoOrganizacion() {
		return comboTipoOrganizacion;
	}
	public void setComboTipoOrganizacion(Long comboTipoOrganizacion) {
		this.comboTipoOrganizacion = comboTipoOrganizacion;
	}
	public List getListaTipoOrganizacion() {
		return listaTipoOrganizacion;
	}
	public void setListaTipoOrganizacion(List listaTipoOrganizacion) {
		this.listaTipoOrganizacion = listaTipoOrganizacion;
	}
	

	
	public Long getComboRangoEmpleados() {
		return comboRangoEmpleados;
	}

	public void setComboRangoEmpleados(Long comboRangoEmpleados) {
		this.comboRangoEmpleados = comboRangoEmpleados;
	}

	public List getListaRangoEmpleados() {
		return listaRangoEmpleados;
	}

	public void setListaRangoEmpleados(List listaRangoEmpleados) {
		this.listaRangoEmpleados = listaRangoEmpleados;
	}

	public String getTxtOtrosPasivos() {
		return txtOtrosPasivos;
	}

	public void setTxtOtrosPasivos(String txtOtrosPasivos) {
		this.txtOtrosPasivos = txtOtrosPasivos;
	}

	public String getTxtProveedores() {
		return txtProveedores;
	}

	public void setTxtProveedores(String txtProveedores) {
		this.txtProveedores = txtProveedores;
	}

	public String getTxtPasivoCortoPlazo() {
		return txtPasivoCortoPlazo;
	}

	public void setTxtPasivoCortoPlazo(String txtPasivoCortoPlazo) {
		this.txtPasivoCortoPlazo = txtPasivoCortoPlazo;
	}

	public String getTxtPasivoLargoPlazo() {
		return txtPasivoLargoPlazo;
	}

	public void setTxtPasivoLargoPlazo(String txtPasivoLargoPlazo) {
		this.txtPasivoLargoPlazo = txtPasivoLargoPlazo;
	}

	public String getTxtActivoFijo() {
		return txtActivoFijo;
	}

	public void setTxtActivoFijo(String txtActivoFijo) {
		this.txtActivoFijo = txtActivoFijo;
	}

	public String getTxtActivoCirculante() {
		return txtActivoCirculante;
	}

	public void setTxtActivoCirculante(String txtActivoCirculante) {
		this.txtActivoCirculante = txtActivoCirculante;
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

	public List getListDescBanxico() {
		if (listDescBanxico == null)
			listDescBanxico = new ArrayList();
		return listDescBanxico;
	}

	public void setListDescBanxico(List listDescBanxico) {
		this.listDescBanxico = listDescBanxico;
	}

	public List getListRamoBanxico() {
		if (listRamoBanxico == null)
			listRamoBanxico = new ArrayList();
		return listRamoBanxico;
	}

	public void setListRamoBanxico(List listRamoBanxico) {
		this.listRamoBanxico = listRamoBanxico;
	}

	public String getCboBanco1() {
		return cboBanco1;
	}

	public void setCboBanco1(String cboBanco1) {
		this.cboBanco1 = cboBanco1;
	}

	public String getCboBanco2() {
		return cboBanco2;
	}

	public void setCboBanco2(String cboBanco2) {
		this.cboBanco2 = cboBanco2;
	}

	public String getCboTipoCta1() {
		return cboTipoCta1;
	}

	public void setCboTipoCta1(String cboTipoCta1) {
		this.cboTipoCta1 = cboTipoCta1;
	}

	public String getCboTipoCta2() {
		return cboTipoCta2;
	}

	public void setCboTipoCta2(String cboTipoCta2) {
		this.cboTipoCta2 = cboTipoCta2;
	}

	public String getOp() {
		return op;
	}

	public void setOp(String op) {
		this.op = op;
	}

	public String getTxtAcreedores() {
		return txtAcreedores;
	}

	public void setTxtAcreedores(String txtAcreedores) {
		this.txtAcreedores = txtAcreedores;
	}

	public String getTxtActivo() {
		return txtActivo;
	}

	public void setTxtActivo(String txtActivo) {
		this.txtActivo = txtActivo;
	}

	public String getTxtCapContable() {
		return txtCapContable;
	}

	public void setTxtCapContable(String txtCapContable) {
		this.txtCapContable = txtCapContable;
	}

	public String getTxtCapSocial() {
		return txtCapSocial;
	}

	public void setTxtCapSocial(String txtCapSocial) {
		this.txtCapSocial = txtCapSocial;
	}

	public String getTxtDeudores() {
		return txtDeudores;
	}

	public void setTxtDeudores(String txtDeudores) {
		this.txtDeudores = txtDeudores;
	}

	public String getTxtEgresosAnt1() {
		return txtEgresosAnt1;
	}

	public void setTxtEgresosAnt1(String txtEgresosAnt1) {
		this.txtEgresosAnt1 = txtEgresosAnt1;
	}

	public String getTxtEgresosAnt2() {
		return txtEgresosAnt2;
	}

	public void setTxtEgresosAnt2(String txtEgresosAnt2) {
		this.txtEgresosAnt2 = txtEgresosAnt2;
	}

	public String getTxtEgresosPen1() {
		return txtEgresosPen1;
	}

	public void setTxtEgresosPen1(String txtEgresosPen1) {
		this.txtEgresosPen1 = txtEgresosPen1;
	}

	public String getTxtEgresosPen2() {
		return txtEgresosPen2;
	}

	public void setTxtEgresosPen2(String txtEgresosPen2) {
		this.txtEgresosPen2 = txtEgresosPen2;
	}

	public String getTxtEgresosUlt1() {
		return txtEgresosUlt1;
	}

	public void setTxtEgresosUlt1(String txtEgresosUlt1) {
		this.txtEgresosUlt1 = txtEgresosUlt1;
	}

	public String getTxtEgresosUlt2() {
		return txtEgresosUlt2;
	}

	public void setTxtEgresosUlt2(String txtEgresosUlt2) {
		this.txtEgresosUlt2 = txtEgresosUlt2;
	}

	public String getTxtFacUltEje() {
		return txtFacUltEje;
	}

	public void setTxtFacUltEje(String txtFacUltEje) {
		this.txtFacUltEje = txtFacUltEje;
	}

	public String getTxtFacUltMes() {
		return txtFacUltMes;
	}

	public void setTxtFacUltMes(String txtFacUltMes) {
		this.txtFacUltMes = txtFacUltMes;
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

	public String getTxtIngresosAnt1() {
		return txtIngresosAnt1;
	}

	public void setTxtIngresosAnt1(String txtIngresosAnt1) {
		this.txtIngresosAnt1 = txtIngresosAnt1;
	}

	public String getTxtIngresosAnt2() {
		return txtIngresosAnt2;
	}

	public void setTxtIngresosAnt2(String txtIngresosAnt2) {
		this.txtIngresosAnt2 = txtIngresosAnt2;
	}

	public String getTxtIngresosPen1() {
		return txtIngresosPen1;
	}

	public void setTxtIngresosPen1(String txtIngresosPen1) {
		this.txtIngresosPen1 = txtIngresosPen1;
	}

	public String getTxtIngresosPen2() {
		return txtIngresosPen2;
	}

	public void setTxtIngresosPen2(String txtIngresosPen2) {
		this.txtIngresosPen2 = txtIngresosPen2;
	}

	public String getTxtIngresosUlt1() {
		return txtIngresosUlt1;
	}

	public void setTxtIngresosUlt1(String txtIngresosUlt1) {
		this.txtIngresosUlt1 = txtIngresosUlt1;
	}

	public String getTxtIngresosUlt2() {
		return txtIngresosUlt2;
	}

	public void setTxtIngresosUlt2(String txtIngresosUlt2) {
		this.txtIngresosUlt2 = txtIngresosUlt2;
	}

	public String getTxtNumCuenta1() {
		return txtNumCuenta1;
	}

	public void setTxtNumCuenta1(String txtNumCuenta1) {
		this.txtNumCuenta1 = txtNumCuenta1;
	}

	public String getTxtNumCuenta2() {
		return txtNumCuenta2;
	}

	public void setTxtNumCuenta2(String txtNumCuenta2) {
		this.txtNumCuenta2 = txtNumCuenta2;
	}

	public String getTxtPasivo() {
		return txtPasivo;
	}

	public void setTxtPasivo(String txtPasivo) {
		this.txtPasivo = txtPasivo;
	}

	public String getTxtPromedioAnt1() {
		return txtPromedioAnt1;
	}

	public void setTxtPromedioAnt1(String txtPromedioAnt1) {
		this.txtPromedioAnt1 = txtPromedioAnt1;
	}

	public String getTxtPromedioAnt2() {
		return txtPromedioAnt2;
	}

	public void setTxtPromedioAnt2(String txtPromedioAnt2) {
		this.txtPromedioAnt2 = txtPromedioAnt2;
	}

	public String getTxtPromedioPen1() {
		return txtPromedioPen1;
	}

	public void setTxtPromedioPen1(String txtPromedioPen1) {
		this.txtPromedioPen1 = txtPromedioPen1;
	}

	public String getTxtPromedioPen2() {
		return txtPromedioPen2;
	}

	public void setTxtPromedioPen2(String txtPromedioPen2) {
		this.txtPromedioPen2 = txtPromedioPen2;
	}

	public String getTxtPromedioUlt1() {
		return txtPromedioUlt1;
	}

	public void setTxtPromedioUlt1(String txtPromedioUlt1) {
		this.txtPromedioUlt1 = txtPromedioUlt1;
	}

	public String getTxtPromedioUlt2() {
		return txtPromedioUlt2;
	}

	public void setTxtPromedioUlt2(String txtPromedioUlt2) {
		this.txtPromedioUlt2 = txtPromedioUlt2;
	}

	public String getTxtUtiUltEje() {
		return txtUtiUltEje;
	}

	public void setTxtUtiUltEje(String txtUtiUltEje) {
		this.txtUtiUltEje = txtUtiUltEje;
	}

	public String getTxtNumEmp() {
		return txtNumEmp;
	}

	public void setTxtNumEmp(String txtNumEmp) {
		this.txtNumEmp = txtNumEmp;
	}

	public String getCboDescBanxico() {
		return cboDescBanxico;
	}

	public void setCboDescBanxico(String cboDescBanxico) {
		this.cboDescBanxico = cboDescBanxico;
	}

	public String getCboRamoBanxico() {
		return cboRamoBanxico;
	}

	public void setCboRamoBanxico(String cboRamoBanxico) {
		this.cboRamoBanxico = cboRamoBanxico;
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

}
