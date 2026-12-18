package finanmadrid.beans.procesos.cierre;

import java.text.SimpleDateFormat;
import java.util.Date;

public class ReservaPreventivaVO {

	private Date FechaReg;
	private Date FechaVto;
	private String numContrato;
	private String nombreCliente;
	private String numCliente;
	private String tipoCredito;
	private double saldoCapital;
	private double interesDevengado;
	private double carteraTotal;
	private double reserva;
	private Date fechaVtoContrato;
	private double valorFactura;
	private double importeFinanciado;
	private int vigencia;

	private Date fechaPago;
	private Date fechaVtoPago;
	private int diasAtraso;
	private double atrSinRedondeo;
	private int atr;

	private double exigibleT4;
	private double exigibleMasSaldoPendienteT4;
	private double pagoT4;
	private double voluntadDePagoT4;
	private double saldoPendienteT4;

	private double exigibleT3;
	private double exigibleMasSaldoPendienteT3;
	private double pagoT3;
	private double voluntadDePagoT3;
	private double saldoPendienteT3;

	private double exigibleT2;
	private double exigibleMasSaldoPendienteT2;
	private double pagoT2;
	private double voluntadDePagoT2;
	private double saldoPendienteT2;

	private double exigibleT1;
	private double exigibleMasSaldoPendienteT1;
	private double pagoT1;
	private double voluntadDePagoT1;
	private double saldoPendienteT1;

	private double exigibleT0;
	private double exigibleMasSaldoPendienteT0;
	private double pagoT0;
	private double voluntadDePagoT0;
	private double saldoPendienteT0;

	private double vencidosNoPagados;

	private double sumaCuatroPeriodos;
	private double porcentajePeriodos;

	private double ppa;
	private double vbf;
	private double veces;
	private double constanteBeta;
	private double facAtr;
	private double facVeces;
	private double facPagos;
	private int credAuto;
	private double facAuto;
	private int credPers;
	private double facPer;
	private double sumaBetas;
	private double eExp;
	private double unoMasE;
	private double unoEntreUnoMasE;
	private double probIncumpl;
	private double severidadPerdida;
	private double exposicionIncumplimiento;
	private double importeReserva;
	private double porcentajeReserva;
	
	private SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
	
	

	public String getFechaReg() {
		return sdf.format(FechaReg);
//		return FechaReg;
	}




	public String getFechaVto() {
		return sdf.format(FechaVto);
//		return FechaVto;
	}




	public String getNumContrato() {
		return numContrato;
	}




	public String getNombreCliente() {
		return nombreCliente;
	}




	public String getNumCliente() {
		return numCliente;
	}




	public String getTipoCredito() {
		return tipoCredito;
	}




	public double getSaldoCapital() {
		return saldoCapital;
	}




	public double getInteresDevengado() {
		return interesDevengado;
	}




	public double getCarteraTotal() {
		return carteraTotal;
	}




	public double getReserva() {
		return reserva;
	}




	public String getFechaVtoContrato() {
//		return fechaVtoContrato;
		return sdf.format(fechaVtoContrato);
	}




	public double getValorFactura() {
		return valorFactura;
	}




	public double getImporteFinanciado() {
		return importeFinanciado;
	}




	public int getVigencia() {
		return vigencia;
	}




	public String getFechaPago() {
		return sdf.format(fechaPago);
//		return fechaPago;
		
	}




	public String getFechaVtoPago() {
		return sdf.format(fechaVtoPago);
//		return fechaVtoPago;
	}




	public int getDiasAtraso() {
		return diasAtraso;
	}




	public double getAtrSinRedondeo() {
		return atrSinRedondeo;
	}




	public int getAtr() {
		return atr;
	}




	public double getExigibleT4() {
		return exigibleT4;
	}




	public double getExigibleMasSaldoPendienteT4() {
		return exigibleMasSaldoPendienteT4;
	}




	public double getPagoT4() {
		return pagoT4;
	}




	public double getVoluntadDePagoT4() {
		return voluntadDePagoT4;
	}




	public double getSaldoPendienteT4() {
		return saldoPendienteT4;
	}




	public double getExigibleT3() {
		return exigibleT3;
	}




	public double getExigibleMasSaldoPendienteT3() {
		return exigibleMasSaldoPendienteT3;
	}




	public double getPagoT3() {
		return pagoT3;
	}




	public double getVoluntadDePagoT3() {
		return voluntadDePagoT3;
	}




	public double getSaldoPendienteT3() {
		return saldoPendienteT3;
	}




	public double getExigibleT2() {
		return exigibleT2;
	}




	public double getExigibleMasSaldoPendienteT2() {
		return exigibleMasSaldoPendienteT2;
	}




	public double getPagoT2() {
		return pagoT2;
	}




	public double getVoluntadDePagoT2() {
		return voluntadDePagoT2;
	}




	public double getSaldoPendienteT2() {
		return saldoPendienteT2;
	}




	public double getExigibleT1() {
		return exigibleT1;
	}




	public double getExigibleMasSaldoPendienteT1() {
		return exigibleMasSaldoPendienteT1;
	}




	public double getPagoT1() {
		return pagoT1;
	}




	public double getVoluntadDePagoT1() {
		return voluntadDePagoT1;
	}




	public double getSaldoPendienteT1() {
		return saldoPendienteT1;
	}




	public double getExigibleT0() {
		return exigibleT0;
	}




	public double getExigibleMasSaldoPendienteT0() {
		return exigibleMasSaldoPendienteT0;
	}




	public double getPagoT0() {
		return pagoT0;
	}




	public double getVoluntadDePagoT0() {
		return voluntadDePagoT0;
	}




	public double getSaldoPendienteT0() {
		return saldoPendienteT0;
	}




	public double getVencidosNoPagados() {
		return vencidosNoPagados;
	}




	public double getSumaCuatroPeriodos() {
		return sumaCuatroPeriodos;
	}




	public double getPorcentajePeriodos() {
		return porcentajePeriodos;
	}




	public double getPpa() {
		return ppa;
	}




	public double getVbf() {
		return vbf;
	}




	public double getVeces() {
		return veces;
	}




	public double getConstanteBeta() {
		return constanteBeta;
	}




	public double getFacAtr() {
		return facAtr;
	}




	public double getFacVeces() {
		return facVeces;
	}




	public double getFacPagos() {
		return facPagos;
	}




	public int getCredAuto() {
		return credAuto;
	}




	public double getFacAuto() {
		return facAuto;
	}




	public int getCredPers() {
		return credPers;
	}




	public double getFacPer() {
		return facPer;
	}




	public double getSumaBetas() {
		return sumaBetas;
	}




	public double geteExp() {
		return eExp;
	}




	public double getUnoMasE() {
		return unoMasE;
	}




	public double getUnoEntreUnoMasE() {
		return unoEntreUnoMasE;
	}




	public double getProbIncumpl() {
		return probIncumpl;
	}




	public double getSeveridadPerdida() {
		return severidadPerdida;
	}




	public double getExposicionIncumplimiento() {
		return exposicionIncumplimiento;
	}




	public double getImporteReserva() {
		return importeReserva;
	}




	public double getPorcentajeReserva() {
		return porcentajeReserva;
	}




	public void setFechaReg(Date fechaReg) {
		FechaReg = fechaReg;
	}




	public void setFechaVto(Date fechaVto) {
		FechaVto = fechaVto;
	}




	public void setNumContrato(String numContrato) {
		this.numContrato = numContrato;
	}




	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}




	public void setNumCliente(String numCliente) {
		this.numCliente = numCliente;
	}




	public void setTipoCredito(String tipoCredito) {
		this.tipoCredito = tipoCredito;
	}




	public void setSaldoCapital(double saldoCapital) {
		this.saldoCapital = saldoCapital;
	}




	public void setInteresDevengado(double interesDevengado) {
		this.interesDevengado = interesDevengado;
	}




	public void setCarteraTotal(double carteraTotal) {
		this.carteraTotal = carteraTotal;
	}




	public void setReserva(double reserva) {
		this.reserva = reserva;
	}




	public void setFechaVtoContrato(Date fechaVtoContrato) {
		this.fechaVtoContrato = fechaVtoContrato;
	}




	public void setValorFactura(double valorFactura) {
		this.valorFactura = valorFactura;
	}




	public void setImporteFinanciado(double importeFinanciado) {
		this.importeFinanciado = importeFinanciado;
	}




	public void setVigencia(int vigencia) {
		this.vigencia = vigencia;
	}




	public void setFechaPago(Date fechaPago) {
		this.fechaPago = fechaPago;
	}




	public void setFechaVtoPago(Date fechaVtoPago) {
		this.fechaVtoPago = fechaVtoPago;
	}




	public void setDiasAtraso(int diasAtraso) {
		this.diasAtraso = diasAtraso;
	}




	public void setAtrSinRedondeo(double atrSinRedondeo) {
		this.atrSinRedondeo = atrSinRedondeo;
	}




	public void setAtr(int atr) {
		this.atr = atr;
	}




	public void setExigibleT4(double exigibleT4) {
		this.exigibleT4 = exigibleT4;
	}




	public void setExigibleMasSaldoPendienteT4(double exigibleMasSaldoPendienteT4) {
		this.exigibleMasSaldoPendienteT4 = exigibleMasSaldoPendienteT4;
	}




	public void setPagoT4(double pagoT4) {
		this.pagoT4 = pagoT4;
	}




	public void setVoluntadDePagoT4(double voluntadDePagoT4) {
		this.voluntadDePagoT4 = voluntadDePagoT4;
	}




	public void setSaldoPendienteT4(double saldoPendienteT4) {
		this.saldoPendienteT4 = saldoPendienteT4;
	}




	public void setExigibleT3(double exigibleT3) {
		this.exigibleT3 = exigibleT3;
	}




	public void setExigibleMasSaldoPendienteT3(double exigibleMasSaldoPendienteT3) {
		this.exigibleMasSaldoPendienteT3 = exigibleMasSaldoPendienteT3;
	}




	public void setPagoT3(double pagoT3) {
		this.pagoT3 = pagoT3;
	}




	public void setVoluntadDePagoT3(double voluntadDePagoT3) {
		this.voluntadDePagoT3 = voluntadDePagoT3;
	}




	public void setSaldoPendienteT3(double saldoPendienteT3) {
		this.saldoPendienteT3 = saldoPendienteT3;
	}




	public void setExigibleT2(double exigibleT2) {
		this.exigibleT2 = exigibleT2;
	}




	public void setExigibleMasSaldoPendienteT2(double exigibleMasSaldoPendienteT2) {
		this.exigibleMasSaldoPendienteT2 = exigibleMasSaldoPendienteT2;
	}




	public void setPagoT2(double pagoT2) {
		this.pagoT2 = pagoT2;
	}




	public void setVoluntadDePagoT2(double voluntadDePagoT2) {
		this.voluntadDePagoT2 = voluntadDePagoT2;
	}




	public void setSaldoPendienteT2(double saldoPendienteT2) {
		this.saldoPendienteT2 = saldoPendienteT2;
	}




	public void setExigibleT1(double exigibleT1) {
		this.exigibleT1 = exigibleT1;
	}




	public void setExigibleMasSaldoPendienteT1(double exigibleMasSaldoPendienteT1) {
		this.exigibleMasSaldoPendienteT1 = exigibleMasSaldoPendienteT1;
	}




	public void setPagoT1(double pagoT1) {
		this.pagoT1 = pagoT1;
	}




	public void setVoluntadDePagoT1(double voluntadDePagoT1) {
		this.voluntadDePagoT1 = voluntadDePagoT1;
	}




	public void setSaldoPendienteT1(double saldoPendienteT1) {
		this.saldoPendienteT1 = saldoPendienteT1;
	}




	public void setExigibleT0(double exigibleT0) {
		this.exigibleT0 = exigibleT0;
	}




	public void setExigibleMasSaldoPendienteT0(double exigibleMasSaldoPendienteT0) {
		this.exigibleMasSaldoPendienteT0 = exigibleMasSaldoPendienteT0;
	}




	public void setPagoT0(double pagoT0) {
		this.pagoT0 = pagoT0;
	}




	public void setVoluntadDePagoT0(double voluntadDePagoT0) {
		this.voluntadDePagoT0 = voluntadDePagoT0;
	}




	public void setSaldoPendienteT0(double saldoPendienteT0) {
		this.saldoPendienteT0 = saldoPendienteT0;
	}




	public void setVencidosNoPagados(double vencidosNoPagados) {
		this.vencidosNoPagados = vencidosNoPagados;
	}




	public void setSumaCuatroPeriodos(double sumaCuatroPeriodos) {
		this.sumaCuatroPeriodos = sumaCuatroPeriodos;
	}




	public void setPorcentajePeriodos(double porcentajePeriodos) {
		this.porcentajePeriodos = porcentajePeriodos;
	}




	public void setPpa(double ppa) {
		this.ppa = ppa;
	}




	public void setVbf(double vbf) {
		this.vbf = vbf;
	}




	public void setVeces(double veces) {
		this.veces = veces;
	}




	public void setConstanteBeta(double constanteBeta) {
		this.constanteBeta = constanteBeta;
	}




	public void setFacAtr(double facAtr) {
		this.facAtr = facAtr;
	}




	public void setFacVeces(double facVeces) {
		this.facVeces = facVeces;
	}




	public void setFacPagos(double facPagos) {
		this.facPagos = facPagos;
	}




	public void setCredAuto(int credAuto) {
		this.credAuto = credAuto;
	}




	public void setFacAuto(double facAuto) {
		this.facAuto = facAuto;
	}




	public void setCredPers(int credPers) {
		this.credPers = credPers;
	}




	public void setFacPer(double facPer) {
		this.facPer = facPer;
	}




	public void setSumaBetas(double sumaBetas) {
		this.sumaBetas = sumaBetas;
	}




	public void seteExp(double eExp) {
		this.eExp = eExp;
	}




	public void setUnoMasE(double unoMasE) {
		this.unoMasE = unoMasE;
	}




	public void setUnoEntreUnoMasE(double unoEntreUnoMasE) {
		this.unoEntreUnoMasE = unoEntreUnoMasE;
	}




	public void setProbIncumpl(double probIncumpl) {
		this.probIncumpl = probIncumpl;
	}




	public void setSeveridadPerdida(double severidadPerdida) {
		this.severidadPerdida = severidadPerdida;
	}




	public void setExposicionIncumplimiento(double exposicionIncumplimiento) {
		this.exposicionIncumplimiento = exposicionIncumplimiento;
	}




	public void setImporteReserva(double importeReserva) {
		this.importeReserva = importeReserva;
	}




	public void setPorcentajeReserva(double porcentajeReserva) {
		this.porcentajeReserva = porcentajeReserva;
	}




	public String toString(){
		StringBuffer string = new StringBuffer();
		string	.append(sdf.format(FechaReg)).append(" | ")
		.append(sdf.format(FechaVto)).append(" | ")
		.append(numContrato).append(" | ")
		.append(nombreCliente).append(" | ")
		.append(numCliente).append(" | ")
		.append(tipoCredito).append(" | ")
		.append(saldoCapital).append(" | ")
		.append(interesDevengado).append(" | ")
		.append(carteraTotal).append(" | ")
		.append(reserva).append(" | ")
		.append(sdf.format(fechaVtoContrato)).append(" | ")
		.append(valorFactura).append(" | ")
		.append(importeFinanciado).append(" | ")
		.append(vigencia).append(" | |")
		.append(sdf.format(fechaPago)).append(" | ")
		.append(sdf.format(fechaVtoPago)).append(" | ")
		.append(diasAtraso).append(" | ")
		.append(atrSinRedondeo).append(" | ")
		.append(atr).append(" | | ")
		.append(exigibleT4).append(" | ")
		.append(exigibleMasSaldoPendienteT4).append(" | ")
		.append(pagoT4).append(" | ")
		.append(voluntadDePagoT4).append(" | ")
		.append(saldoPendienteT4).append(" | ")
		.append(exigibleT3).append(" | ")
		.append(exigibleMasSaldoPendienteT3).append(" | ")
		.append(pagoT3).append(" | ")
		.append(voluntadDePagoT3).append(" | ")
		.append(saldoPendienteT3).append(" | ")
		.append(exigibleT2).append(" | ")
		.append(exigibleMasSaldoPendienteT2).append(" | ")
		.append(pagoT2).append(" | ")
		.append(voluntadDePagoT2).append(" | ")
		.append(saldoPendienteT2).append(" | ")
		.append(exigibleT1).append(" | ")
		.append(exigibleMasSaldoPendienteT1).append(" | ")
		.append(pagoT1).append(" | ")
		.append(voluntadDePagoT1).append(" | ")
		.append(saldoPendienteT1).append(" | ")
		.append(exigibleT0).append(" | ")
		.append(exigibleMasSaldoPendienteT0).append(" | ")
		.append(pagoT0).append(" | ")
		.append(voluntadDePagoT0).append(" | ")
		.append(saldoPendienteT0).append(" | ")
		.append(vencidosNoPagados).append(" | | ")
		.append(sumaCuatroPeriodos).append(" | ")
		.append(porcentajePeriodos).append(" | | ")
		.append(ppa).append(" | ")
		.append(vbf).append(" | ")
		.append(veces).append(" | |")
		.append(constanteBeta).append(" | ")
		.append(facAtr).append(" | ")
		.append(facVeces).append(" | ")
		.append(facPagos).append(" | ")
		.append(credAuto).append(" | ")
		.append(facAuto).append(" | ")
		.append(credPers).append(" | ")
		.append(facPer).append(" | ")
		.append(sumaBetas).append(" | |")
		.append(eExp).append(" | ")
		.append(unoMasE).append(" | ")
		.append(unoEntreUnoMasE).append(" | | ")
		.append(probIncumpl).append(" | ")
		.append(severidadPerdida).append(" | ")
		.append(exposicionIncumplimiento).append(" | | ")
		.append(importeReserva).append(" | ")
		.append(porcentajeReserva).append(" | ")
		;
		
		return string.toString();
		
	}
	
}
