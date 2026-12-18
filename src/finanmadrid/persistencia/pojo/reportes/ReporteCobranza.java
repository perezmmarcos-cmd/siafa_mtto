package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class ReporteCobranza implements Serializable{
	
	private Long 	numeroContrato;			//	(1) - numero_contrato
	private String 	nombreCliente;			//	(2) - nombre_cliente
	private String 	claveCliente;			//	(3) - clave_cliente
	private Double 	sdoCapitalIniPeriodo;	// 	(4)	- sdo_capital_ini_periodo
	private Double	cobroTotalPrincipal;	// 	(5)	- cobro_total_principal
	private	Double	cobroCapital;			// 	(6)	- cobro_capital 
	private	Double	cobroComision;			// 	(7)	- cobro_comision
	private	Double	saldoCapitalCierrePer;	//  (8)- saldo_capital_cierre_per
	private	Double	sdoInteresIniPeriodo;	//  (9)- sdo_interes_ini_periodo
	private	Double	interesesDevengados;	//  (10)- intereses_devengados
	private	Double	interesCobrados;		//  (11)- interes_cobrados
	private	Double	totalInteresesDevNocCob;//  (12)- total_intereses_dev_noc_cob
	private	Double	ajusteIntereses;		//  (13)- ajuste_inetereses
	private	Double	cierreCartera;			//  (14)- cierre_cartera

	
	public Long getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(Long numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public String getClaveCliente() {
		return claveCliente;
	}
	public void setClaveCliente(String claveCliente) {
		this.claveCliente = claveCliente;
	}
	public Double getSdoCapitalIniPeriodo() {
		return sdoCapitalIniPeriodo;
	}
	public void setSdoCapitalIniPeriodo(Double sdoCapitalIniPeriodo) {
		this.sdoCapitalIniPeriodo = sdoCapitalIniPeriodo;
	}
	public Double getCobroTotalPrincipal() {
		return cobroTotalPrincipal;
	}
	public void setCobroTotalPrincipal(Double cobroTotalPrincipal) {
		this.cobroTotalPrincipal = cobroTotalPrincipal;
	}
	public Double getCobroCapital() {
		return cobroCapital;
	}
	public void setCobroCapital(Double cobroCapital) {
		this.cobroCapital = cobroCapital;
	}
	public Double getCobroComision() {
		return cobroComision;
	}
	public void setCobroComision(Double cobroComision) {
		this.cobroComision = cobroComision;
	}
	public Double getSaldoCapitalCierrePer() {
		return saldoCapitalCierrePer;
	}
	public void setSaldoCapitalCierrePer(Double saldoCapitalCierrePer) {
		this.saldoCapitalCierrePer = saldoCapitalCierrePer;
	}
	public Double getSdoInteresIniPeriodo() {
		return sdoInteresIniPeriodo;
	}
	public void setSdoInteresIniPeriodo(Double sdoInteresIniPeriodo) {
		this.sdoInteresIniPeriodo = sdoInteresIniPeriodo;
	}
	public Double getInteresesDevengados() {
		return interesesDevengados;
	}
	public void setInteresesDevengados(Double interesesDevengados) {
		this.interesesDevengados = interesesDevengados;
	}
	public Double getInteresCobrados() {
		return interesCobrados;
	}
	public void setInteresCobrados(Double interesCobrados) {
		this.interesCobrados = interesCobrados;
	}
	public Double getTotalInteresesDevNocCob() {
		return totalInteresesDevNocCob;
	}
	public void setTotalInteresesDevNocCob(Double totalInteresesDevNocCob) {
		this.totalInteresesDevNocCob = totalInteresesDevNocCob;
	}
	public Double getAjusteIntereses() {
		return ajusteIntereses;
	}
	public void setAjusteIntereses(Double ajusteIntereses) {
		this.ajusteIntereses = ajusteIntereses;
	}
	public Double getCierreCartera() {
		return cierreCartera;
	}
	public void setCierreCartera(Double cierreCartera) {
		this.cierreCartera = cierreCartera;
	}

}
