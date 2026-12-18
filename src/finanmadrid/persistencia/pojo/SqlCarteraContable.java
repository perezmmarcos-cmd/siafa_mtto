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
public class SqlCarteraContable implements Serializable {

	private Long idOper;
	private String numeroContrato;
	
	private String cartera;
	
	private Date fechaFirma; //Feche firma del contrato
	private Date fechaActivacion; //Feche en la que se activa el contrato
	
	private String tipoPersona; // Tipo de personal fiscal FISICA o MORAL 
	private String estatus; // Estatus de la operación
	
	private Long plazo; // Plazo contractual del credito
	private Double tasaAnual;
	
	private String estatusRIA; // Estatus de acuerto al recibo impagado mas antiguo: VIGENTE, VENCIDO
	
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
}
