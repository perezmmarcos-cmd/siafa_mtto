package finanmadrid.forms.reportes.credito;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.forms.reportes.ReportesSiafaForm;
import finanmadrid.persistencia.pojo.SqlSaldosAfavor;

@SuppressWarnings("serial")
public class SaldosAfavorForm extends ReportesSiafaForm {

	private List<SqlSaldosAfavor> listaSaldosAfavor = null;
	private Long idOper;
	private Long idProsOper;
	
	private String txtContrato;
	private String txtNombre;
	private String txtPaterno;
	private String txtMaterno;
	private Long comboPropietario;
	private Long comboEstatus;
	private Long comboPeriodoLiquidacion;
	private List<ClaveDescripcion>listaPropietario;
	private List<ClaveDescripcion>listaEstatus;
	private List<ClaveDescripcion>listaPeriodoLiquidacion;
	private String fechaInicio;
	private String fechaFinal;
	
	
	private List<ClaveDescripcion> listaBanco;
	private List<ClaveDescripcion> listaTipoCta;
	
	private Long tipoCuenta;
	private Long bancos;
	

	private String txtMaternoBitacora;
	private String txtPaternoBitacora;
	private String txtNombreBitacora;
	private String txtContratoBitacora;
	private String txtRfcBitacora;
	
	private String cuenta;
	private String txtCuenta1 = null;
	private String txtCuenta2 = null;
	private String txtCuenta3 = null;
	private String txtCuenta4 = null;
	private String txtCuenta5 = null;
	private String txtCuenta6 = null;
	private String txtCuenta7 = null;
	private String txtCuenta8 = null;
	private String txtCuenta9 = null;
	private String txtCuenta10 = null;
	private String txtCuenta11 = null;
	private String txtCuenta12 = null;
	private String txtCuenta13 = null;
	private String txtCuenta14 = null;
	private String txtCuenta15 = null;
	private String txtCuenta16 = null;
	private String txtCuenta17 = null;
	private String txtCuenta18 = null;
	private String txtValCuenta1 = null;
	private String txtValCuenta2 = null;
	private String txtValCuenta3 = null;
	private String txtValCuenta4 = null;
	private String txtValCuenta5 = null;
	private String txtValCuenta6 = null;
	private String txtValCuenta7 = null;
	private String txtValCuenta8 = null;
	private String txtValCuenta9 = null;
	private String txtValCuenta10 = null;
	private String txtValCuenta11 = null;
	private String txtValCuenta12 = null;
	private String txtValCuenta13 = null;
	private String txtValCuenta14 = null;
	private String txtValCuenta15 = null;
	private String txtValCuenta16 = null;
	private String txtValCuenta17 = null;
	private String txtValCuenta18 = null;	
	
	private Long idSaldosDevolucion;
	
	private String txtContratoPago;
	private String txtNombrePago;
	private String txtPaternoPago;
	private String txtMaternoPago;
	private Long comboPropietarioPago;
	private List<ClaveDescripcion> listaPropietarioPago;
	private List<ClaveDescripcion> listaPeriodoLiquidacionPago;
	private Long comboPeriodoLiquidacionPago;
	private String fechaInicioPago;
	private String fechaFinalPago;
	
	private String cboHoraIni;
	private String cboMinIni;
	
	private String cboHoraFin;
	private String cboMinFin;
	
	private List<?> lstHoraIni;
	private List<?> lstMinIni;
	
	private List<?> lstHoraFin;
	private List<?> lstMinFin;

	
	private String tesoreriaAdmin;
	private String mensajeGuardarCatalogo;
	private Long idEstatusSaldos;
	
	private String observacionAdmin;
	private String flagEstatatusNotificado = "";
	
	public String getFlagEstatatusNotificado() {
		return flagEstatatusNotificado;
	}
	public void setFlagEstatatusNotificado(String flagEstatatusNotificado) {
		this.flagEstatatusNotificado = flagEstatatusNotificado;
	}
	public String getObservacionAdmin() {
		return observacionAdmin;
	}
	public void setObservacionAdmin(String observacionAdmin) {
		this.observacionAdmin = observacionAdmin;
	}
	public Long getIdEstatusSaldos() {
		return idEstatusSaldos;
	}
	public void setIdEstatusSaldos(Long idEstatusSaldos) {
		this.idEstatusSaldos = idEstatusSaldos;
	}
	public String getMensajeGuardarCatalogo() {
		return mensajeGuardarCatalogo;
	}
	public void setMensajeGuardarCatalogo(String mensajeGuardarCatalogo) {
		this.mensajeGuardarCatalogo = mensajeGuardarCatalogo;
	}
	public String getTesoreriaAdmin() {
		return tesoreriaAdmin;
	}
	public void setTesoreriaAdmin(String tesoreriaAdmin) {
		this.tesoreriaAdmin = tesoreriaAdmin;
	}
	public void setLstMinFin(List<?> lstMinFin) {
		this.lstMinFin = lstMinFin;
	}
	public List<?> getLstHoraIni() {
		return lstHoraIni;
	}
	public void setLstHoraIni(List<?> lstHoraIni) {
		this.lstHoraIni = lstHoraIni;
	}
	public List<?> getLstMinIni() {
		return lstMinIni;
	}
	public void setLstMinIni(List<?> lstMinIni) {
		this.lstMinIni = lstMinIni;
	}
	public List<?> getLstHoraFin() {
		return lstHoraFin;
	}
	public void setLstHoraFin(List<?> lstHoraFin) {
		this.lstHoraFin = lstHoraFin;
	}
	public List<?> getLstMinFin() {
		return lstMinFin;
	}
	public String getCboHoraIni() {
		return cboHoraIni;
	}
	public void setCboHoraIni(String cboHoraIni) {
		this.cboHoraIni = cboHoraIni;
	}
	public String getCboMinIni() {
		return cboMinIni;
	}
	public void setCboMinIni(String cboMinIni) {
		this.cboMinIni = cboMinIni;
	}
	public String getCboHoraFin() {
		return cboHoraFin;
	}
	public void setCboHoraFin(String cboHoraFin) {
		this.cboHoraFin = cboHoraFin;
	}
	public String getCboMinFin() {
		return cboMinFin;
	}
	public void setCboMinFin(String cboMinFin) {
		this.cboMinFin = cboMinFin;
	}
	public String getTxtContratoPago() {
		return txtContratoPago;
	}
	public void setTxtContratoPago(String txtContratoPago) {
		this.txtContratoPago = txtContratoPago;
	}
	public String getTxtNombrePago() {
		return txtNombrePago;
	}
	public void setTxtNombrePago(String txtNombrePago) {
		this.txtNombrePago = txtNombrePago;
	}
	public Long getComboPropietarioPago() {
		return comboPropietarioPago;
	}
	public void setComboPropietarioPago(Long comboPropietarioPago) {
		this.comboPropietarioPago = comboPropietarioPago;
	}
	public List<ClaveDescripcion> getListaPropietarioPago() {
		return listaPropietarioPago;
	}
	public void setListaPropietarioPago(List<ClaveDescripcion> listaPropietarioPago) {
		this.listaPropietarioPago = listaPropietarioPago;
	}
	public List<ClaveDescripcion> getListaPeriodoLiquidacionPago() {
		return listaPeriodoLiquidacionPago;
	}
	public void setListaPeriodoLiquidacionPago(
			List<ClaveDescripcion> listaPeriodoLiquidacionPago) {
		this.listaPeriodoLiquidacionPago = listaPeriodoLiquidacionPago;
	}
	public Long getComboPeriodoLiquidacionPago() {
		return comboPeriodoLiquidacionPago;
	}
	public void setComboPeriodoLiquidacionPago(Long comboPeriodoLiquidacionPago) {
		this.comboPeriodoLiquidacionPago = comboPeriodoLiquidacionPago;
	}
	public String getFechaInicioPago() {
		return fechaInicioPago;
	}
	public void setFechaInicioPago(String fechaInicioPago) {
		this.fechaInicioPago = fechaInicioPago;
	}
	public String getFechaFinalPago() {
		return fechaFinalPago;
	}
	public void setFechaFinalPago(String fechaFinalPago) {
		this.fechaFinalPago = fechaFinalPago;
	}
	
	
	
	public Long getIdSaldosDevolucion() {
		return idSaldosDevolucion;
	}
	public void setIdSaldosDevolucion(Long idSaldosDevolucion) {
		this.idSaldosDevolucion = idSaldosDevolucion;
	}
	public List<ClaveDescripcion> getListaBanco() {
		return listaBanco;
	}
	public void setListaBanco(List<ClaveDescripcion> listaBanco) {
		this.listaBanco = listaBanco;
	}
	public List<ClaveDescripcion> getListaTipoCta() {
		return listaTipoCta;
	}
	public void setListaTipoCta(List<ClaveDescripcion> listaTipoCta) {
		this.listaTipoCta = listaTipoCta;
	}
	public Long getTipoCuenta() {
		return tipoCuenta;
	}
	public void setTipoCuenta(Long tipoCuenta) {
		this.tipoCuenta = tipoCuenta;
	}
	public Long getBancos() {
		return bancos;
	}
	public void setBancos(Long bancos) {
		this.bancos = bancos;
	}
	public String getTxtMaternoBitacora() {
		return txtMaternoBitacora;
	}
	public void setTxtMaternoBitacora(String txtMaternoBitacora) {
		this.txtMaternoBitacora = txtMaternoBitacora;
	}
	public String getTxtPaternoBitacora() {
		return txtPaternoBitacora;
	}
	public void setTxtPaternoBitacora(String txtPaternoBitacora) {
		this.txtPaternoBitacora = txtPaternoBitacora;
	}
	public String getTxtNombreBitacora() {
		return txtNombreBitacora;
	}
	public void setTxtNombreBitacora(String txtNombreBitacora) {
		this.txtNombreBitacora = txtNombreBitacora;
	}
	public String getTxtContratoBitacora() {
		return txtContratoBitacora;
	}
	public void setTxtContratoBitacora(String txtContratoBitacora) {
		this.txtContratoBitacora = txtContratoBitacora;
	}
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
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
	public String getTxtMaterno() {
		return txtMaterno;
	}
	public void setTxtMaterno(String txtMaterno) {
		this.txtMaterno = txtMaterno;
	}
	public Long getComboPropietario() {
		return comboPropietario;
	}
	public void setComboPropietario(Long comboPropietario) {
		this.comboPropietario = comboPropietario;
	}
	public Long getComboEstatus() {
		return comboEstatus;
	}
	public void setComboEstatus(Long comboEstatus) {
		this.comboEstatus = comboEstatus;
	}
	public Long getComboPeriodoLiquidacion() {
		return comboPeriodoLiquidacion;
	}
	public void setComboPeriodoLiquidacion(Long comboPeriodoLiquidacion) {
		this.comboPeriodoLiquidacion = comboPeriodoLiquidacion;
	}
	
	
	public List<ClaveDescripcion> getListaPropietario() {
			if(listaPropietario==null){
				listaPropietario = new ArrayList<ClaveDescripcion>();
			}
		return listaPropietario;
	}
	public void setListaPropietario(List<ClaveDescripcion> listaPropietario) {
		this.listaPropietario = listaPropietario;
	}
	public List<ClaveDescripcion> getListaEstatus() {
		if(listaEstatus==null){
			listaEstatus = new ArrayList<ClaveDescripcion>();
		}
		return listaEstatus;
	}
	public void setListaEstatus(List<ClaveDescripcion> listaEstatus) {
		this.listaEstatus = listaEstatus;
	}
	public List<ClaveDescripcion> getListaPeriodoLiquidacion() {
		if(listaPeriodoLiquidacion==null){
			listaPeriodoLiquidacion = new ArrayList<ClaveDescripcion>();
		}
		return listaPeriodoLiquidacion;
	}
	public void setListaPeriodoLiquidacion(
			List<ClaveDescripcion> listaPeriodoLiquidacion) {
		this.listaPeriodoLiquidacion = listaPeriodoLiquidacion;
	}
	public String getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(String fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public String getFechaFinal() {
		return fechaFinal;
	}
	public void setFechaFinal(String fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public List<SqlSaldosAfavor> getListaSaldosAfavor() {
		return listaSaldosAfavor;
	}
	public void setListaSaldosAfavor(List<SqlSaldosAfavor> listaSaldosAfavor) {
		this.listaSaldosAfavor = listaSaldosAfavor;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getTxtCuenta1() {
		return txtCuenta1;
	}
	public void setTxtCuenta1(String txtCuenta1) {
		this.txtCuenta1 = txtCuenta1;
	}
	public String getTxtCuenta2() {
		return txtCuenta2;
	}
	public void setTxtCuenta2(String txtCuenta2) {
		this.txtCuenta2 = txtCuenta2;
	}
	public String getTxtCuenta3() {
		return txtCuenta3;
	}
	public void setTxtCuenta3(String txtCuenta3) {
		this.txtCuenta3 = txtCuenta3;
	}
	public String getTxtCuenta4() {
		return txtCuenta4;
	}
	public void setTxtCuenta4(String txtCuenta4) {
		this.txtCuenta4 = txtCuenta4;
	}
	public String getTxtCuenta5() {
		return txtCuenta5;
	}
	public void setTxtCuenta5(String txtCuenta5) {
		this.txtCuenta5 = txtCuenta5;
	}
	public String getTxtCuenta6() {
		return txtCuenta6;
	}
	public void setTxtCuenta6(String txtCuenta6) {
		this.txtCuenta6 = txtCuenta6;
	}
	public String getTxtCuenta7() {
		return txtCuenta7;
	}
	public void setTxtCuenta7(String txtCuenta7) {
		this.txtCuenta7 = txtCuenta7;
	}
	public String getTxtCuenta8() {
		return txtCuenta8;
	}
	public void setTxtCuenta8(String txtCuenta8) {
		this.txtCuenta8 = txtCuenta8;
	}
	public String getTxtCuenta9() {
		return txtCuenta9;
	}
	public void setTxtCuenta9(String txtCuenta9) {
		this.txtCuenta9 = txtCuenta9;
	}
	public String getTxtCuenta10() {
		return txtCuenta10;
	}
	public void setTxtCuenta10(String txtCuenta10) {
		this.txtCuenta10 = txtCuenta10;
	}
	public String getTxtCuenta11() {
		return txtCuenta11;
	}
	public void setTxtCuenta11(String txtCuenta11) {
		this.txtCuenta11 = txtCuenta11;
	}
	public String getTxtCuenta12() {
		return txtCuenta12;
	}
	public void setTxtCuenta12(String txtCuenta12) {
		this.txtCuenta12 = txtCuenta12;
	}
	public String getTxtCuenta13() {
		return txtCuenta13;
	}
	public void setTxtCuenta13(String txtCuenta13) {
		this.txtCuenta13 = txtCuenta13;
	}
	public String getTxtCuenta14() {
		return txtCuenta14;
	}
	public void setTxtCuenta14(String txtCuenta14) {
		this.txtCuenta14 = txtCuenta14;
	}
	public String getTxtCuenta15() {
		return txtCuenta15;
	}
	public void setTxtCuenta15(String txtCuenta15) {
		this.txtCuenta15 = txtCuenta15;
	}
	public String getTxtCuenta16() {
		return txtCuenta16;
	}
	public void setTxtCuenta16(String txtCuenta16) {
		this.txtCuenta16 = txtCuenta16;
	}
	public String getTxtCuenta17() {
		return txtCuenta17;
	}
	public void setTxtCuenta17(String txtCuenta17) {
		this.txtCuenta17 = txtCuenta17;
	}
	public String getTxtCuenta18() {
		return txtCuenta18;
	}
	public void setTxtCuenta18(String txtCuenta18) {
		this.txtCuenta18 = txtCuenta18;
	}
	public String getTxtValCuenta1() {
		return txtValCuenta1;
	}
	public void setTxtValCuenta1(String txtValCuenta1) {
		this.txtValCuenta1 = txtValCuenta1;
	}
	public String getTxtValCuenta2() {
		return txtValCuenta2;
	}
	public void setTxtValCuenta2(String txtValCuenta2) {
		this.txtValCuenta2 = txtValCuenta2;
	}
	public String getTxtValCuenta3() {
		return txtValCuenta3;
	}
	public void setTxtValCuenta3(String txtValCuenta3) {
		this.txtValCuenta3 = txtValCuenta3;
	}
	public String getTxtValCuenta4() {
		return txtValCuenta4;
	}
	public void setTxtValCuenta4(String txtValCuenta4) {
		this.txtValCuenta4 = txtValCuenta4;
	}
	public String getTxtValCuenta5() {
		return txtValCuenta5;
	}
	public void setTxtValCuenta5(String txtValCuenta5) {
		this.txtValCuenta5 = txtValCuenta5;
	}
	public String getTxtValCuenta6() {
		return txtValCuenta6;
	}
	public void setTxtValCuenta6(String txtValCuenta6) {
		this.txtValCuenta6 = txtValCuenta6;
	}
	public String getTxtValCuenta7() {
		return txtValCuenta7;
	}
	public void setTxtValCuenta7(String txtValCuenta7) {
		this.txtValCuenta7 = txtValCuenta7;
	}
	public String getTxtValCuenta8() {
		return txtValCuenta8;
	}
	public void setTxtValCuenta8(String txtValCuenta8) {
		this.txtValCuenta8 = txtValCuenta8;
	}
	public String getTxtValCuenta9() {
		return txtValCuenta9;
	}
	public void setTxtValCuenta9(String txtValCuenta9) {
		this.txtValCuenta9 = txtValCuenta9;
	}
	public String getTxtValCuenta10() {
		return txtValCuenta10;
	}
	public void setTxtValCuenta10(String txtValCuenta10) {
		this.txtValCuenta10 = txtValCuenta10;
	}
	public String getTxtValCuenta11() {
		return txtValCuenta11;
	}
	public void setTxtValCuenta11(String txtValCuenta11) {
		this.txtValCuenta11 = txtValCuenta11;
	}
	public String getTxtValCuenta12() {
		return txtValCuenta12;
	}
	public void setTxtValCuenta12(String txtValCuenta12) {
		this.txtValCuenta12 = txtValCuenta12;
	}
	public String getTxtValCuenta13() {
		return txtValCuenta13;
	}
	public void setTxtValCuenta13(String txtValCuenta13) {
		this.txtValCuenta13 = txtValCuenta13;
	}
	public String getTxtValCuenta14() {
		return txtValCuenta14;
	}
	public void setTxtValCuenta14(String txtValCuenta14) {
		this.txtValCuenta14 = txtValCuenta14;
	}
	public String getTxtValCuenta15() {
		return txtValCuenta15;
	}
	public void setTxtValCuenta15(String txtValCuenta15) {
		this.txtValCuenta15 = txtValCuenta15;
	}
	public String getTxtValCuenta16() {
		return txtValCuenta16;
	}
	public void setTxtValCuenta16(String txtValCuenta16) {
		this.txtValCuenta16 = txtValCuenta16;
	}
	public String getTxtValCuenta17() {
		return txtValCuenta17;
	}
	public void setTxtValCuenta17(String txtValCuenta17) {
		this.txtValCuenta17 = txtValCuenta17;
	}
	public String getTxtValCuenta18() {
		return txtValCuenta18;
	}
	public void setTxtValCuenta18(String txtValCuenta18) {
		this.txtValCuenta18 = txtValCuenta18;
	}
	public String getTxtRfcBitacora() {
		return txtRfcBitacora;
	}
	public void setTxtRfcBitacora(String txtRfcBitacora) {
		this.txtRfcBitacora = txtRfcBitacora;
	}
	public String getCuenta() {
		return cuenta;
	}
	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}
	public String getTxtPaternoPago() {
		return txtPaternoPago;
	}
	public void setTxtPaternoPago(String txtPaternoPago) {
		this.txtPaternoPago = txtPaternoPago;
	}
	public String getTxtMaternoPago() {
		return txtMaternoPago;
	}
	public void setTxtMaternoPago(String txtMaternoPago) {
		this.txtMaternoPago = txtMaternoPago;
	}
	
	
}
