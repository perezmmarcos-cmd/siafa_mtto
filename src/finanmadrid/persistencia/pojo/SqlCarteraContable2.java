package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


/**
 * 
 * @author amarroqu
 *
 */
@SuppressWarnings("serial")
public class SqlCarteraContable2 implements Serializable {

	private Long idOper;
	private String numeroContrato;
	
	private String cartera;
	
	private Date fechaFirma; //Feche firma del contrato
	private Date fechaActivacion; //Feche en la que se activa el contrato
	
	private String tipoCartera;
	private String estatusCartera;
	private Date fechaVencimiento;
	private Date fechaVencimientoAct;
	private Double tasaIVA;
	private String titular;
	private String rfcCliente;
	
	private String tipoPersona; // Tipo de personal fiscal FISICA o MORAL 
	private String estatus; // Estatus de la operación
	
	private Long plazo; // Plazo contractual del credito
	private Double tasaAnual;
	
	private String estatusRIA; // Estatus de acuerto al recibo impagado mas antiguo: VIGENTE, VENCIDO
	
	private BigDecimal comAperXDev; //Capital Vigente Exigible
	private BigDecimal ivaComAperXDev; //Capital Vigente NO Exigible
	
	private BigDecimal capVigEx; //Capital Vigente Exigible
	private BigDecimal capVigNoEx; //Capital Vigente NO Exigible
	private BigDecimal capVenEx; //Capital Vencido Exigible
	private BigDecimal capVenNoEx; //Capital Vencido NO Exigible

	private BigDecimal intVigEx; //Interes Vigente Exigible
	private BigDecimal intVigNoEx; //Interes Vigente NO Exigible
	private BigDecimal intVenEx; //Interes Vencido Exigible
	private BigDecimal intVenNoEx; //Interes Vencido NO Exigible

	private BigDecimal ivaVigEx; //IVA Vigente Exigible
	private BigDecimal ivaVigNoEx; //IVA Vigente NO Exigible
	private BigDecimal ivaVenEx; //IVA Vencido Exigible
	private BigDecimal ivaVenNoEx; //IVA Vencido NO Exigible
	
	private Date fechaUltImp;
	private BigDecimal recibosImp;

	private BigDecimal comiIntVigEx; //comision diferi Interes Vigente Exigible
	private BigDecimal comiIntVigNoEx; //comision diferi Interes Vigente NO Exigible
	private BigDecimal comiIntVenEx; //comision diferi Interes Vencido Exigible
	private BigDecimal comiIntVenNoEx; //comision diferi Interes Vencido NO Exigible

	private BigDecimal comiIvaVigEx; //comision diferi IVA Vigente Exigible
	private BigDecimal comiIvaVigNoEx; //comision diferi IVA Vigente NO Exigible
	private BigDecimal comiIvaVenEx; //comision diferi IVA Vencido Exigible
	private BigDecimal comiIvaVenNoEx; //comision diferi IVA Vencido NO Exigible

	
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getCartera() {
		return cartera;
	}
	public void setCartera(String cartera) {
		this.cartera = cartera;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	
	public Date getFechaFirma() {
		return fechaFirma;
	}
	public void setFechaFirma(Date fechaFirma) {
		this.fechaFirma = fechaFirma;
	}
	public Date getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public String getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	public Long getPlazo() {
		return plazo;
	}
	public void setPlazo(Long plazo) {
		this.plazo = plazo;
	}
	public Double getTasaAnual() {
		return tasaAnual;
	}
	public void setTasaAnual(Double tasaAnual) {
		this.tasaAnual = tasaAnual;
	}
	public String getEstatusRIA() {
		return estatusRIA;
	}
	public void setEstatusRIA(String estatusRIA) {
		this.estatusRIA = estatusRIA;
	}
	public BigDecimal getCapVigEx() {
		return capVigEx;
	}
	public void setCapVigEx(BigDecimal capVigEx) {
		this.capVigEx = capVigEx;
	}
	public BigDecimal getCapVigNoEx() {
		return capVigNoEx;
	}
	public void setCapVigNoEx(BigDecimal capVigNoEx) {
		this.capVigNoEx = capVigNoEx;
	}
	public BigDecimal getCapVenEx() {
		return capVenEx;
	}
	public void setCapVenEx(BigDecimal capVenEx) {
		this.capVenEx = capVenEx;
	}
	public BigDecimal getCapVenNoEx() {
		return capVenNoEx;
	}
	public void setCapVenNoEx(BigDecimal capVenNoEx) {
		this.capVenNoEx = capVenNoEx;
	}
	public BigDecimal getIntVigEx() {
		return intVigEx;
	}
	public void setIntVigEx(BigDecimal intVigEx) {
		this.intVigEx = intVigEx;
	}
	public BigDecimal getIntVigNoEx() {
		return intVigNoEx;
	}
	public void setIntVigNoEx(BigDecimal intVigNoEx) {
		this.intVigNoEx = intVigNoEx;
	}
	public BigDecimal getIntVenEx() {
		return intVenEx;
	}
	public void setIntVenEx(BigDecimal intVenEx) {
		this.intVenEx = intVenEx;
	}
	public BigDecimal getIntVenNoEx() {
		return intVenNoEx;
	}
	public void setIntVenNoEx(BigDecimal intVenNoEx) {
		this.intVenNoEx = intVenNoEx;
	}
	public BigDecimal getIvaVigEx() {
		return ivaVigEx;
	}
	public void setIvaVigEx(BigDecimal ivaVigEx) {
		this.ivaVigEx = ivaVigEx;
	}
	public BigDecimal getIvaVigNoEx() {
		return ivaVigNoEx;
	}
	public void setIvaVigNoEx(BigDecimal ivaVigNoEx) {
		this.ivaVigNoEx = ivaVigNoEx;
	}
	public BigDecimal getIvaVenEx() {
		return ivaVenEx;
	}
	public void setIvaVenEx(BigDecimal ivaVenEx) {
		this.ivaVenEx = ivaVenEx;
	}
	public BigDecimal getIvaVenNoEx() {
		return ivaVenNoEx;
	}
	public void setIvaVenNoEx(BigDecimal ivaVenNoEx) {
		this.ivaVenNoEx = ivaVenNoEx;
	}
	public String getTipoCartera() {
		return tipoCartera;
	}
	public void setTipoCartera(String tipoCartera) {
		this.tipoCartera = tipoCartera;
	}
	public String getEstatusCartera() {
		return estatusCartera;
	}
	public void setEstatusCartera(String estatusCartera) {
		this.estatusCartera = estatusCartera;
	}
	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	public Date getFechaVencimientoAct() {
		return fechaVencimientoAct;
	}
	public void setFechaVencimientoAct(Date fechaVencimientoAct) {
		this.fechaVencimientoAct = fechaVencimientoAct;
	}
	public Double getTasaIVA() {
		return tasaIVA;
	}
	public void setTasaIVA(Double tasaIVA) {
		this.tasaIVA = tasaIVA;
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public String getRfcCliente() {
		return rfcCliente;
	}
	public void setRfcCliente(String rfcCliente) {
		this.rfcCliente = rfcCliente;
	}
	public BigDecimal getComAperXDev() {
		return comAperXDev;
	}
	public void setComAperXDev(BigDecimal comAperXDev) {
		this.comAperXDev = comAperXDev;
	}
	public BigDecimal getIvaComAperXDev() {
		return ivaComAperXDev;
	}
	public void setIvaComAperXDev(BigDecimal ivaComAperXDev) {
		this.ivaComAperXDev = ivaComAperXDev;
	}
	public Date getFechaUltImp() {
		return fechaUltImp;
	}
	public void setFechaUltImp(Date fechaUltImp) {
		this.fechaUltImp = fechaUltImp;
	}
	public BigDecimal getRecibosImp() {
		return recibosImp;
	}
	public void setRecibosImp(BigDecimal recibosImp) {
		this.recibosImp = recibosImp;
	}
	public BigDecimal getComiIntVigEx() {
		return comiIntVigEx;
	}
	public void setComiIntVigEx(BigDecimal comiIntVigEx) {
		this.comiIntVigEx = comiIntVigEx;
	}
	public BigDecimal getComiIntVigNoEx() {
		return comiIntVigNoEx;
	}
	public void setComiIntVigNoEx(BigDecimal comiIntVigNoEx) {
		this.comiIntVigNoEx = comiIntVigNoEx;
	}
	public BigDecimal getComiIntVenEx() {
		return comiIntVenEx;
	}
	public void setComiIntVenEx(BigDecimal comiIntVenEx) {
		this.comiIntVenEx = comiIntVenEx;
	}
	public BigDecimal getComiIntVenNoEx() {
		return comiIntVenNoEx;
	}
	public void setComiIntVenNoEx(BigDecimal comiIntVenNoEx) {
		this.comiIntVenNoEx = comiIntVenNoEx;
	}
	public BigDecimal getComiIvaVigEx() {
		return comiIvaVigEx;
	}
	public void setComiIvaVigEx(BigDecimal comiIvaVigEx) {
		this.comiIvaVigEx = comiIvaVigEx;
	}
	public BigDecimal getComiIvaVigNoEx() {
		return comiIvaVigNoEx;
	}
	public void setComiIvaVigNoEx(BigDecimal comiIvaVigNoEx) {
		this.comiIvaVigNoEx = comiIvaVigNoEx;
	}
	public BigDecimal getComiIvaVenEx() {
		return comiIvaVenEx;
	}
	public void setComiIvaVenEx(BigDecimal comiIvaVenEx) {
		this.comiIvaVenEx = comiIvaVenEx;
	}
	public BigDecimal getComiIvaVenNoEx() {
		return comiIvaVenNoEx;
	}
	public void setComiIvaVenNoEx(BigDecimal comiIvaVenNoEx) {
		this.comiIvaVenNoEx = comiIvaVenNoEx;
	}
	
}
