package finanmadrid.beans.procesos.cobros;

import finanmadrid.comun.dominio.Str;
import finanmadrid.comun.dominio.parser.Parser;

public class CalculaMoratoriosBean {
	
	private String numeroRecibo;
	private String saldoIva;
	private String saldoInteres;
	private String ivaMoratorios;
	private String gastosCobranza;
	private String ivaGastosCobranza;
	private String idStatusRecibo;
	private String fechaExigibilidad;
	private String descCobranza;
	private String registroPar;
	/**
	 * saldo del recibo 
	 */
	private String saldoAmortiza;
	/**
	 * saldo amortizacion
	 */
	private String saldoAmortizacion;
	private String moratorios;
	private String mensualidad;
	private String descMoratorios;
	private String nominal;
	private String total;
	private String tasaDiez;
	private String DobleTasa;
	
	private String moraAsignada;
	private String moraPagada;
	
	private Double montoMensualidadNominal;
	private Double montoMensualidadCovid;
	private Double comisionInteresDeber;
	private Double comisionIvaDeber;
	private Double comisionInteresCobrado;
	private Double comisionIvaCobrado;
	private Double penalizacionDeber;
	private Double penalizacionCobrado;
	private Double pendienteNominal;
	private Double pendienteCovid;
	private Double pendientePenalizacion;
	private Double pendienteTotal;
	private Double moratorioCalculado;
	
	
	public Double getMoratorioCalculado() {
		return moratorioCalculado;
	}

	public void setMoratorioCalculado(Double moratorioCalculado) {
		this.moratorioCalculado = moratorioCalculado;
	}

	public Double getPendienteTotal() {
		return pendienteTotal;
	}

	public void setPendienteTotal(Double pendienteTotal) {
		this.pendienteTotal = pendienteTotal;
	}

	public Double getPendientePenalizacion() {
		return pendientePenalizacion;
	}

	public void setPendientePenalizacion(Double pendientePenalizacion) {
		this.pendientePenalizacion = pendientePenalizacion;
	}

	public Double getPenalizacionDeber() {
		return penalizacionDeber;
	}

	public void setPenalizacionDeber(Double penalizacionDeber) {
		this.penalizacionDeber = penalizacionDeber;
	}

	public Double getPenalizacionCobrado() {
		return penalizacionCobrado;
	}

	public void setPenalizacionCobrado(Double penalizacionCobrado) {
		this.penalizacionCobrado = penalizacionCobrado;
	}

	public Double getPendienteNominal() {
		return pendienteNominal;
	}

	public void setPendienteNominal(Double pendienteNominal) {
		this.pendienteNominal = pendienteNominal;
	}

	public Double getPendienteCovid() {
		return pendienteCovid;
	}

	public void setPendienteCovid(Double pendienteCovid) {
		this.pendienteCovid = pendienteCovid;
	}

	public Double getMontoMensualidadNominal() {
		return montoMensualidadNominal;
	}

	public void setMontoMensualidadNominal(Double montoMensualidadNominal) {
		this.montoMensualidadNominal = montoMensualidadNominal;
	}

	public Double getMontoMensualidadCovid() {
		return montoMensualidadCovid;
	}

	public void setMontoMensualidadCovid(Double montoMensualidadCovid) {
		this.montoMensualidadCovid = montoMensualidadCovid;
	}

	public Double getComisionInteresDeber() {
		return comisionInteresDeber;
	}

	public void setComisionInteresDeber(Double comisionInteresDeber) {
		this.comisionInteresDeber = comisionInteresDeber;
	}

	public Double getComisionIvaDeber() {
		return comisionIvaDeber;
	}

	public void setComisionIvaDeber(Double comisionIvaDeber) {
		this.comisionIvaDeber = comisionIvaDeber;
	}

	public Double getComisionInteresCobrado() {
		return comisionInteresCobrado;
	}

	public void setComisionInteresCobrado(Double comisionInteresCobrado) {
		this.comisionInteresCobrado = comisionInteresCobrado;
	}

	public Double getComisionIvaCobrado() {
		return comisionIvaCobrado;
	}

	public void setComisionIvaCobrado(Double comisionIvaCobrado) {
		this.comisionIvaCobrado = comisionIvaCobrado;
	}

	public String getCobranza() {
		Double gc = Parser.mkDouble(gastosCobranza); 
		Double igc = Parser.mkDouble(ivaGastosCobranza);
		return ((gc == null ? 0 : gc) + (igc == null ? 0 : igc)) + "";
	}
	
	public String getTasaDiez() {
		return tasaDiez;
	}

	public void setTasaDiez(String tasaDiez) {
		this.tasaDiez = tasaDiez;
	}
	
	public String getTasaDiezMnd() {
		return Str.toMoneda(tasaDiez);
	}

	public String getDobleTasa() {
		return DobleTasa;
	}

	public void setDobleTasa(String dobleTasa) {
		DobleTasa = dobleTasa;
	}
	
	public String getDobleTasaMnd() {
		return Str.toMoneda(DobleTasa);
	}

	public String getRegistroPar() {
		return registroPar;
	}

	public void setRegistroPar(String registroPar) {
		this.registroPar = registroPar;
	}

	public String getDescCobranza() {
		return descCobranza;
	}
	
	public String getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(String numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public String getSaldoIva() {
		return saldoIva;
	}

	public void setSaldoIva(String saldoIva) {
		this.saldoIva = saldoIva;
	}

	public String getSaldoInteres() {
		return saldoInteres;
	}

	public void setSaldoInteres(String saldoInteres) {
		this.saldoInteres = saldoInteres;
	}

	public String getSaldoAmortiza() {
		return saldoAmortiza;
	}

	public String getSaldoAmortizaMnd() {
		return Str.toMoneda(saldoAmortiza);
	}
	public void setSaldoAmortiza(String saldoAmortiza) {
		this.saldoAmortiza = saldoAmortiza;
	}

	public String getMoratorios() {
		return moratorios;
	}

	public String getMoratoriosMnd() {
		return Str.toMoneda(moratorios);
	}

	public void setMoratorios(String moratorios) {
		this.moratorios = moratorios;
	}
	
	public String getPendienteMoraMnd() {
		return Str.toMoneda(moratorios);
	}

	public String getIvaMoratorios() {
		return ivaMoratorios;
	}

	public void setIvaMoratorios(String ivaMoratorios) {
		this.ivaMoratorios = ivaMoratorios;
	}

	public String getGastosCobranza() {
		return gastosCobranza;
	}

	public void setGastosCobranza(String gastosCobranza) {
		this.gastosCobranza = gastosCobranza;
	}

	public String getIvaGastosCobranza() {
		return ivaGastosCobranza;
	}

	public void setIvaGastosCobranza(String ivaGastosCobranza) {
		this.ivaGastosCobranza = ivaGastosCobranza;
	}

	public String getIdStatusRecibo() {
		return idStatusRecibo;
	}

	public void setIdStatusRecibo(String idStatusRecibo) {
		this.idStatusRecibo = idStatusRecibo;
	}

	public String getMensualidad() {
		return mensualidad;
	}

	public String getMensualidadMnd() {
		return Str.toMoneda(mensualidad);
	}

	public void setMensualidad(String mensualidad) {
		this.mensualidad = mensualidad;
	}

	public String getFechaExigibilidad() {
		return fechaExigibilidad;
	}

	public void setFechaExigibilidad(String fechaExigibilidad) {
		this.fechaExigibilidad = fechaExigibilidad;
	}

	public String getDescMoratorios() {
		return descMoratorios;
	}

	public String getDescMoratoriosMnd() {
		return Str.toMoneda(descMoratorios);
	}

	public void setDescMoratorios(String descMoratorios) {
		this.descMoratorios = descMoratorios;
	}

	public void setDescCobranza(String descCobranza) {
		this.descCobranza = descCobranza;
	}

	public String getNominal() {
		return nominal;
	}

	public String getNominalMnd() {
		return Str.toMoneda(nominal);
	}

	public void setNominal(String nominal) {
		this.nominal = nominal;
	}

	public String getTotal() {
		return total;
	}

	public String getTotalMnd() {
		return Str.toMoneda(total);
	}

	public void setTotal(String total) {
		this.total = total;
	}

	public String getMoraAsignada() {
		return moraAsignada;
	}
	
	public String getMoraAsignadaMnd() {
		return Str.toMoneda(moraAsignada);
	}

	public void setMoraAsignada(String moraAsignada) {
		this.moraAsignada = moraAsignada;
	}

	public String getMoraPagada() {
		return moraPagada;
	}
	
	public String getMoraPagadaMnd() {
		return Str.toMoneda(moraPagada);
	}

	public void setMoraPagada(String moraPagada) {
		this.moraPagada = moraPagada;
	}

	public String getSaldoAmortizacion() {
		return saldoAmortizacion;
	}

	public void setSaldoAmortizacion(String saldoAmortizacion) {
		this.saldoAmortizacion = saldoAmortizacion;
	}

}
