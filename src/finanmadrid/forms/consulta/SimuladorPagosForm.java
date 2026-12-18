package finanmadrid.forms.consulta;

import java.util.List;

import finanmadrid.beans.consulta.SimuladorPagosBean;
import finanmadrid.bo.VO.ValueObject;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.forms.BaseForm;

public class SimuladorPagosForm extends BaseForm implements ValueObject{
	private static final long serialVersionUID = 1L;
	private String idProsOper;

	private String txtContrato;
	private String txtCliente;
	private String txtFecha;
	private String cboEsquema;
	private String txtMonto;
	private String txtSaldo;
	private String txtImpagados;
	private String txtPago;
	private String txtNuevoSaldo;
	private String txtMensualidad;
	private String txtMensualidadAntes;
	private String txtLiquidacion;
	private String txtPlazo;
	private String txtPlazoNow;
	private String txtPlazoSimu;
	private String muestraImpagados="N";
	private String muestraAnticipo="N";
	
	private List<NombreValor> lstEsquemas;
	
	
	//Comision Interes COVID
	private Double pendienteComisionInteres;
	private Double pendienteComisionIva;
	private Double cobradoComisionInteres;
	private Double cobradoComisionIva;
	private Double origenComisionInteres;
	private Double origenComisionIva;
	
	private Double comisionInteresParcial;
	private Double comisionIvaParcial;
	
	public Double getComisionInteresParcial() {
		return comisionInteresParcial;
	}
	public void setComisionInteresParcial(Double comisionInteresParcial) {
		this.comisionInteresParcial = comisionInteresParcial;
	}
	public Double getComisionIvaParcial() {
		return comisionIvaParcial;
	}
	public void setComisionIvaParcial(Double comisionIvaParcial) {
		this.comisionIvaParcial = comisionIvaParcial;
	}
	public Double getPendienteComisionInteres() {
		return pendienteComisionInteres;
	}
	public void setPendienteComisionInteres(Double pendienteComisionInteres) {
		this.pendienteComisionInteres = pendienteComisionInteres;
	}
	public Double getPendienteComisionIva() {
		return pendienteComisionIva;
	}
	public void setPendienteComisionIva(Double pendienteComisionIva) {
		this.pendienteComisionIva = pendienteComisionIva;
	}
	public Double getCobradoComisionInteres() {
		return cobradoComisionInteres;
	}
	public void setCobradoComisionInteres(Double cobradoComisionInteres) {
		this.cobradoComisionInteres = cobradoComisionInteres;
	}
	public Double getCobradoComisionIva() {
		return cobradoComisionIva;
	}
	public void setCobradoComisionIva(Double cobradoComisionIva) {
		this.cobradoComisionIva = cobradoComisionIva;
	}
	public Double getOrigenComisionInteres() {
		return origenComisionInteres;
	}
	public void setOrigenComisionInteres(Double origenComisionInteres) {
		this.origenComisionInteres = origenComisionInteres;
	}
	public Double getOrigenComisionIva() {
		return origenComisionIva;
	}
	public void setOrigenComisionIva(Double origenComisionIva) {
		this.origenComisionIva = origenComisionIva;
	}
	private SimuladorPagosBean bean = new SimuladorPagosBean();
	public String getTxtContrato() {
		return txtContrato;
	}
	public void setTxtContrato(String txtContrato) {
		this.txtContrato = txtContrato;
	}
	public String getTxtCliente() {
		return txtCliente;
	}
	public void setTxtCliente(String txtCliente) {
		this.txtCliente = txtCliente;
	}
	public String getTxtMonto() {
		return txtMonto;
	}
	public void setTxtMonto(String txtMonto) {
		this.txtMonto = txtMonto;
	}
	public String getTxtSaldo() {
		return txtSaldo;
	}
	public void setTxtSaldo(String txtSaldo) {
		this.txtSaldo = txtSaldo;
	}
	public String getTxtImpagados() {
		return txtImpagados;
	}
	public void setTxtImpagados(String txtTotal) {
		this.txtImpagados = txtTotal;
	}
	public String getTxtFecha() {
		return txtFecha;
	}
	public void setTxtFecha(String txtFecha) {
		this.txtFecha = txtFecha;
	}
	public String getTxtPago() {
		return txtPago;
	}
	public void setTxtPago(String txtPago) {
		this.txtPago = txtPago;
	}
	public String getTxtNuevoSaldo() {
		return txtNuevoSaldo;
	}
	public void setTxtNuevoSaldo(String txtNuevoSaldo) {
		this.txtNuevoSaldo = txtNuevoSaldo;
	}
	public String getCboEsquema() {
		return cboEsquema;
	}
	public void setCboEsquema(String cboEsquema) {
		this.cboEsquema = cboEsquema;
	}
	public String getTxtPlazo() {
		return txtPlazo;
	}
	public void setTxtPlazo(String txtPlazo) {
		this.txtPlazo = txtPlazo;
	}
	public String getTxtMensualidad() {
		return txtMensualidad;
	}
	public void setTxtMensualidad(String txtMensualidad) {
		this.txtMensualidad = txtMensualidad;
	}
	public List<NombreValor> getLstEsquemas() {
		return lstEsquemas;
	}
	public void setLstEsquemas(List<NombreValor> lstEsquemas) {
		this.lstEsquemas = lstEsquemas;
	}
	public String getTxtMensualidadAntes() {
		return txtMensualidadAntes;
	}
	public void setTxtMensualidadAntes(String txtMensualidadAntes) {
		this.txtMensualidadAntes = txtMensualidadAntes;
	}
	public String getMuestraImpagados() {
		return muestraImpagados;
	}
	public void setMuestraImpagados(String muestraImpagados) {
		this.muestraImpagados = muestraImpagados;
	}
	public String getTxtLiquidacion() {
		return txtLiquidacion;
	}
	public void setTxtLiquidacion(String txtLiquidacion) {
		this.txtLiquidacion = txtLiquidacion;
	}
	public String getMuestraAnticipo() {
		return muestraAnticipo;
	}
	public void setMuestraAnticipo(String muestraAnticipo) {
		this.muestraAnticipo = muestraAnticipo;
	}
	public SimuladorPagosBean getBean() {
		return bean;
	}
	public void setBean(SimuladorPagosBean bean) {
		this.bean = bean;
	}
	public String getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(String idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getTxtPlazoNow() {
		return txtPlazoNow;
	}
	public void setTxtPlazoNow(String txtPlazoNow) {
		this.txtPlazoNow = txtPlazoNow;
	}
	public String getTxtPlazoSimu() {
		return txtPlazoSimu;
	}
	public void setTxtPlazoSimu(String txtPlazoSimu) {
		this.txtPlazoSimu = txtPlazoSimu;
	}
}
