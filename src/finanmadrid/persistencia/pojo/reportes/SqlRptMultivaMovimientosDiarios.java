package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

/**
 * @author AMARROQUIN
 *
 */
@SuppressWarnings("serial")
public class SqlRptMultivaMovimientosDiarios implements Serializable {

	private Long id;
	private Long noCredito;

	private String nombreCliente;
	private Date fechaDisposicion;
	private Date fechaVencimiento;
	private Double tasaInteres;
	private Double importeCredito;
	private Double saldo;
	private Double interes;

	private Date fechaAppCapital;
	private Date fechaCobroCapital;
	private Double montoPagoCapital;

	private Date fechaAppInteres;
	private Date fechaCobroInteres;
	private Double montoPagoIntereses;

	private Date fechaAppIva;
	private Date fechaCobroIva;
	private Double montoPagoIva;

	private Date fechaAppAbonoCapital;
	private Date fechaCobroAbonoCapital;
	private Double montoAbonoCapital;

	private Date fechaAppCapitalAdela;
	private Date fechaCobroCapitalAdela;
	private Double montoCapitalAdela;

	private Date fechaAppInteresesAdela;
	private Date fechaCobroInteresesAdela;
	private Double montoInteresesAdela;

	private Date fechaAppIvaAdela;
	private Date fechaCobroIvaAdela;
	private Double montoIvaAdela;

	private Date fechaAppLiquidacion;
	private Date fechaLiquidacion;
	private Double montoLiqCapital;
	private Double montoLiqInteres;
	private Double montoLiqIva;

	private Date fechaAppCapitalVencido;
	private Date fechaCobroCapitalVencido;
	private Double montoPagoCapitalVencido;

	private Date fechaAppInteresVencido;
	private Date fechaCobroInteresVencido;
	private Double montoPagoInteresVencido;

	private Date fechaAppIvaInteres;
	private Date fechaCobroIvaInteres;
	private Double montoPagoIvaInteres;

	private Date fechaAppInteresMoratorio;
	private Date fechaCobroInteresMoratorio;
	private Double montoInteresMoratorio;

	private Date fechaAppIvaIntMoratorios;
	private Date fechaCobroIvaIntMoratorios;
	private Double montoIvaIntMoratorios;

	private String situacioncredito;

	private Long diasAtraso;

	private Double coutaT24;
	private Date fechaProxAmortizacion;
	private Double principalProxVencer;
	private Double interesProxVencer;
	private Double ivaProxVencer;
	private Double capitalVencido;
	private Double interesVencido;
	private Double ivaInteres;
	private Double interesMoratorio;
	private Double ivaInteresMoratorio;
	
	
	
	public SqlRptMultivaMovimientosDiarios() {
		super();
	}

	
	public SqlRptMultivaMovimientosDiarios(Long id, Long noCredito, String nombreCliente, Date fechaDisposicion, Date fechaVencimiento, Double tasaInteres, Double importeCredito, Double saldo,
			Double interes, Date fechaAppCapital, Date fechaCobroCapital, Double montoPagoCapital, Date fechaAppInteres, Date fechaCobroInteres, Double montoPagoIntereses, Date fechaAppIva,
			Date fechaCobroIva, Double montoPagoIva, Date fechaAppAbonoCapital, Date fechaCobroAbonoCapital, Double montoAbonoCapital, Date fechaAppCapitalAdela, Date fechaCobroCapitalAdela,
			Double montoCapitalAdela, Date fechaAppInteresesAdela, Date fechaCobroInteresesAdela, Double montoInteresesAdela, Date fechaAppIvaAdela, Date fechaCobroIvaAdela, Double montoIvaAdela,
			Date fechaAppLiquidacion, Date fechaLiquidacion, Double montoLiqCapital, Double montoLiqInteres, Double montoLiqIva, Date fechaAppCapitalVencido, Date fechaCobroCapitalVencido,
			Double montoPagoCapitalVencido, Date fechaAppInteresVencido, Date fechaCobroInteresVencido, Double montoPagoInteresVencido, Date fechaAppIvaInteres, Date fechaCobroIvaInteres,
			Double montoPagoIvaInteres, Date fechaAppInteresMoratorio, Date fechaCobroInteresMoratorio, Double montoInteresMoratorio, Date fechaAppIvaIntMoratorios, Date fechaCobroIvaIntMoratorios,
			Double montoIvaIntMoratorios, String situacioncredito, Long diasAtraso, Double coutaT24, Date fechaProxAmortizacion, Double principalProxVencer, Double interesProxVencer,
			Double ivaProxVencer, Double capitalVencido, Double interesVencido, Double ivaInteres, Double interesMoratorio, Double ivaInteresMoratorio) {
		super();
		this.id = id;
		this.noCredito = noCredito;
		this.nombreCliente = nombreCliente;
		this.fechaDisposicion = fechaDisposicion;
		this.fechaVencimiento = fechaVencimiento;
		this.tasaInteres = tasaInteres;
		this.importeCredito = importeCredito;
		this.saldo = saldo;
		this.interes = interes;
		this.fechaAppCapital = fechaAppCapital;
		this.fechaCobroCapital = fechaCobroCapital;
		this.montoPagoCapital = montoPagoCapital;
		this.fechaAppInteres = fechaAppInteres;
		this.fechaCobroInteres = fechaCobroInteres;
		this.montoPagoIntereses = montoPagoIntereses;
		this.fechaAppIva = fechaAppIva;
		this.fechaCobroIva = fechaCobroIva;
		this.montoPagoIva = montoPagoIva;
		this.fechaAppAbonoCapital = fechaAppAbonoCapital;
		this.fechaCobroAbonoCapital = fechaCobroAbonoCapital;
		this.montoAbonoCapital = montoAbonoCapital;
		this.fechaAppCapitalAdela = fechaAppCapitalAdela;
		this.fechaCobroCapitalAdela = fechaCobroCapitalAdela;
		this.montoCapitalAdela = montoCapitalAdela;
		this.fechaAppInteresesAdela = fechaAppInteresesAdela;
		this.fechaCobroInteresesAdela = fechaCobroInteresesAdela;
		this.montoInteresesAdela = montoInteresesAdela;
		this.fechaAppIvaAdela = fechaAppIvaAdela;
		this.fechaCobroIvaAdela = fechaCobroIvaAdela;
		this.montoIvaAdela = montoIvaAdela;
		this.fechaAppLiquidacion = fechaAppLiquidacion;
		this.fechaLiquidacion = fechaLiquidacion;
		this.montoLiqCapital = montoLiqCapital;
		this.montoLiqInteres = montoLiqInteres;
		this.montoLiqIva = montoLiqIva;
		this.fechaAppCapitalVencido = fechaAppCapitalVencido;
		this.fechaCobroCapitalVencido = fechaCobroCapitalVencido;
		this.montoPagoCapitalVencido = montoPagoCapitalVencido;
		this.fechaAppInteresVencido = fechaAppInteresVencido;
		this.fechaCobroInteresVencido = fechaCobroInteresVencido;
		this.montoPagoInteresVencido = montoPagoInteresVencido;
		this.fechaAppIvaInteres = fechaAppIvaInteres;
		this.fechaCobroIvaInteres = fechaCobroIvaInteres;
		this.montoPagoIvaInteres = montoPagoIvaInteres;
		this.fechaAppInteresMoratorio = fechaAppInteresMoratorio;
		this.fechaCobroInteresMoratorio = fechaCobroInteresMoratorio;
		this.montoInteresMoratorio = montoInteresMoratorio;
		this.fechaAppIvaIntMoratorios = fechaAppIvaIntMoratorios;
		this.fechaCobroIvaIntMoratorios = fechaCobroIvaIntMoratorios;
		this.montoIvaIntMoratorios = montoIvaIntMoratorios;
		this.situacioncredito = situacioncredito;
		this.diasAtraso = diasAtraso;
		this.coutaT24 = coutaT24;
		this.fechaProxAmortizacion = fechaProxAmortizacion;
		this.principalProxVencer = principalProxVencer;
		this.interesProxVencer = interesProxVencer;
		this.ivaProxVencer = ivaProxVencer;
		this.capitalVencido = capitalVencido;
		this.interesVencido = interesVencido;
		this.ivaInteres = ivaInteres;
		this.interesMoratorio = interesMoratorio;
		this.ivaInteresMoratorio = ivaInteresMoratorio;
	}


	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getNoCredito() {
		return noCredito;
	}
	public void setNoCredito(Long noCredito) {
		this.noCredito = noCredito;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public Date getFechaDisposicion() {
		return fechaDisposicion;
	}
	public void setFechaDisposicion(Date fechaDisposicion) {
		this.fechaDisposicion = fechaDisposicion;
	}
	public Date getFechaVencimiento() {
		return fechaVencimiento;
	}
	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}
	public Double getTasaInteres() {
		return tasaInteres;
	}
	public void setTasaInteres(Double tasaInteres) {
		this.tasaInteres = tasaInteres;
	}
	public Double getImporteCredito() {
		return importeCredito;
	}
	public void setImporteCredito(Double importeCredito) {
		this.importeCredito = importeCredito;
	}
	public Double getSaldo() {
		return saldo;
	}
	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}
	public Double getInteres() {
		return interes;
	}
	public void setInteres(Double interes) {
		this.interes = interes;
	}
	public Date getFechaAppCapital() {
		return fechaAppCapital;
	}
	public void setFechaAppCapital(Date fechaAppCapital) {
		this.fechaAppCapital = fechaAppCapital;
	}
	public Date getFechaCobroCapital() {
		return fechaCobroCapital;
	}
	public void setFechaCobroCapital(Date fechaCobroCapital) {
		this.fechaCobroCapital = fechaCobroCapital;
	}
	public Double getMontoPagoCapital() {
		return montoPagoCapital;
	}
	public void setMontoPagoCapital(Double montoPagoCapital) {
		this.montoPagoCapital = montoPagoCapital;
	}
	public Date getFechaAppInteres() {
		return fechaAppInteres;
	}
	public void setFechaAppInteres(Date fechaAppInteres) {
		this.fechaAppInteres = fechaAppInteres;
	}
	public Date getFechaCobroInteres() {
		return fechaCobroInteres;
	}
	public void setFechaCobroInteres(Date fechaCobroInteres) {
		this.fechaCobroInteres = fechaCobroInteres;
	}
	public Double getMontoPagoIntereses() {
		return montoPagoIntereses;
	}
	public void setMontoPagoIntereses(Double montoPagoIntereses) {
		this.montoPagoIntereses = montoPagoIntereses;
	}
	public Date getFechaAppIva() {
		return fechaAppIva;
	}
	public void setFechaAppIva(Date fechaAppIva) {
		this.fechaAppIva = fechaAppIva;
	}
	public Date getFechaCobroIva() {
		return fechaCobroIva;
	}
	public void setFechaCobroIva(Date fechaCobroIva) {
		this.fechaCobroIva = fechaCobroIva;
	}
	public Double getMontoPagoIva() {
		return montoPagoIva;
	}
	public void setMontoPagoIva(Double montoPagoIva) {
		this.montoPagoIva = montoPagoIva;
	}
	public Date getFechaAppAbonoCapital() {
		return fechaAppAbonoCapital;
	}
	public void setFechaAppAbonoCapital(Date fechaAppAbonoCapital) {
		this.fechaAppAbonoCapital = fechaAppAbonoCapital;
	}
	public Date getFechaCobroAbonoCapital() {
		return fechaCobroAbonoCapital;
	}
	public void setFechaCobroAbonoCapital(Date fechaCobroAbonoCapital) {
		this.fechaCobroAbonoCapital = fechaCobroAbonoCapital;
	}
	public Double getMontoAbonoCapital() {
		return montoAbonoCapital;
	}
	public void setMontoAbonoCapital(Double montoAbonoCapital) {
		this.montoAbonoCapital = montoAbonoCapital;
	}
	public Date getFechaAppCapitalAdela() {
		return fechaAppCapitalAdela;
	}
	public void setFechaAppCapitalAdela(Date fechaAppCapitalAdela) {
		this.fechaAppCapitalAdela = fechaAppCapitalAdela;
	}
	public Date getFechaCobroCapitalAdela() {
		return fechaCobroCapitalAdela;
	}
	public void setFechaCobroCapitalAdela(Date fechaCobroCapitalAdela) {
		this.fechaCobroCapitalAdela = fechaCobroCapitalAdela;
	}
	public Double getMontoCapitalAdela() {
		return montoCapitalAdela;
	}
	public void setMontoCapitalAdela(Double montoCapitalAdela) {
		this.montoCapitalAdela = montoCapitalAdela;
	}
	public Date getFechaAppInteresesAdela() {
		return fechaAppInteresesAdela;
	}
	public void setFechaAppInteresesAdela(Date fechaAppInteresesAdela) {
		this.fechaAppInteresesAdela = fechaAppInteresesAdela;
	}
	public Date getFechaCobroInteresesAdela() {
		return fechaCobroInteresesAdela;
	}
	public void setFechaCobroInteresesAdela(Date fechaCobroInteresesAdela) {
		this.fechaCobroInteresesAdela = fechaCobroInteresesAdela;
	}
	public Double getMontoInteresesAdela() {
		return montoInteresesAdela;
	}
	public void setMontoInteresesAdela(Double montoInteresesAdela) {
		this.montoInteresesAdela = montoInteresesAdela;
	}
	public Date getFechaAppIvaAdela() {
		return fechaAppIvaAdela;
	}
	public void setFechaAppIvaAdela(Date fechaAppIvaAdela) {
		this.fechaAppIvaAdela = fechaAppIvaAdela;
	}
	public Date getFechaCobroIvaAdela() {
		return fechaCobroIvaAdela;
	}
	public void setFechaCobroIvaAdela(Date fechaCobroIvaAdela) {
		this.fechaCobroIvaAdela = fechaCobroIvaAdela;
	}
	public Double getMontoIvaAdela() {
		return montoIvaAdela;
	}
	public void setMontoIvaAdela(Double montoIvaAdela) {
		this.montoIvaAdela = montoIvaAdela;
	}
	public Date getFechaAppLiquidacion() {
		return fechaAppLiquidacion;
	}
	public void setFechaAppLiquidacion(Date fechaAppLiquidacion) {
		this.fechaAppLiquidacion = fechaAppLiquidacion;
	}
	public Date getFechaLiquidacion() {
		return fechaLiquidacion;
	}
	public void setFechaLiquidacion(Date fechaLiquidacion) {
		this.fechaLiquidacion = fechaLiquidacion;
	}
	public Double getMontoLiqCapital() {
		return montoLiqCapital;
	}
	public void setMontoLiqCapital(Double montoLiqCapital) {
		this.montoLiqCapital = montoLiqCapital;
	}
	public Double getMontoLiqInteres() {
		return montoLiqInteres;
	}
	public void setMontoLiqInteres(Double montoLiqInteres) {
		this.montoLiqInteres = montoLiqInteres;
	}
	public Double getMontoLiqIva() {
		return montoLiqIva;
	}
	public void setMontoLiqIva(Double montoLiqIva) {
		this.montoLiqIva = montoLiqIva;
	}
	public Date getFechaAppCapitalVencido() {
		return fechaAppCapitalVencido;
	}
	public void setFechaAppCapitalVencido(Date fechaAppCapitalVencido) {
		this.fechaAppCapitalVencido = fechaAppCapitalVencido;
	}
	public Date getFechaCobroCapitalVencido() {
		return fechaCobroCapitalVencido;
	}
	public void setFechaCobroCapitalVencido(Date fechaCobroCapitalVencido) {
		this.fechaCobroCapitalVencido = fechaCobroCapitalVencido;
	}
	public Double getMontoPagoCapitalVencido() {
		return montoPagoCapitalVencido;
	}
	public void setMontoPagoCapitalVencido(Double montoPagoCapitalVencido) {
		this.montoPagoCapitalVencido = montoPagoCapitalVencido;
	}
	public Date getFechaAppInteresVencido() {
		return fechaAppInteresVencido;
	}
	public void setFechaAppInteresVencido(Date fechaAppInteresVencido) {
		this.fechaAppInteresVencido = fechaAppInteresVencido;
	}
	public Date getFechaCobroInteresVencido() {
		return fechaCobroInteresVencido;
	}
	public void setFechaCobroInteresVencido(Date fechaCobroInteresVencido) {
		this.fechaCobroInteresVencido = fechaCobroInteresVencido;
	}
	public Double getMontoPagoInteresVencido() {
		return montoPagoInteresVencido;
	}
	public void setMontoPagoInteresVencido(Double montoPagoInteresVencido) {
		this.montoPagoInteresVencido = montoPagoInteresVencido;
	}
	public Date getFechaAppIvaInteres() {
		return fechaAppIvaInteres;
	}
	public void setFechaAppIvaInteres(Date fechaAppIvaInteres) {
		this.fechaAppIvaInteres = fechaAppIvaInteres;
	}
	public Date getFechaCobroIvaInteres() {
		return fechaCobroIvaInteres;
	}
	public void setFechaCobroIvaInteres(Date fechaCobroIvaInteres) {
		this.fechaCobroIvaInteres = fechaCobroIvaInteres;
	}
	public Double getMontoPagoIvaInteres() {
		return montoPagoIvaInteres;
	}
	public void setMontoPagoIvaInteres(Double montoPagoIvaInteres) {
		this.montoPagoIvaInteres = montoPagoIvaInteres;
	}
	public Date getFechaAppInteresMoratorio() {
		return fechaAppInteresMoratorio;
	}
	public void setFechaAppInteresMoratorio(Date fechaAppInteresMoratorio) {
		this.fechaAppInteresMoratorio = fechaAppInteresMoratorio;
	}
	public Date getFechaCobroInteresMoratorio() {
		return fechaCobroInteresMoratorio;
	}
	public void setFechaCobroInteresMoratorio(Date fechaCobroInteresMoratorio) {
		this.fechaCobroInteresMoratorio = fechaCobroInteresMoratorio;
	}
	public Double getMontoInteresMoratorio() {
		return montoInteresMoratorio;
	}
	public void setMontoInteresMoratorio(Double montoInteresMoratorio) {
		this.montoInteresMoratorio = montoInteresMoratorio;
	}
	public Date getFechaAppIvaIntMoratorios() {
		return fechaAppIvaIntMoratorios;
	}
	public void setFechaAppIvaIntMoratorios(Date fechaAppIvaIntMoratorios) {
		this.fechaAppIvaIntMoratorios = fechaAppIvaIntMoratorios;
	}
	public Date getFechaCobroIvaIntMoratorios() {
		return fechaCobroIvaIntMoratorios;
	}
	public void setFechaCobroIvaIntMoratorios(Date fechaCobroIvaIntMoratorios) {
		this.fechaCobroIvaIntMoratorios = fechaCobroIvaIntMoratorios;
	}
	public Double getMontoIvaIntMoratorios() {
		return montoIvaIntMoratorios;
	}
	public void setMontoIvaIntMoratorios(Double montoIvaIntMoratorios) {
		this.montoIvaIntMoratorios = montoIvaIntMoratorios;
	}
	public String getSituacioncredito() {
		return situacioncredito;
	}
	public void setSituacioncredito(String situacioncredito) {
		this.situacioncredito = situacioncredito;
	}
	public Long getDiasAtraso() {
		return diasAtraso;
	}
	public void setDiasAtraso(Long diasAtraso) {
		this.diasAtraso = diasAtraso;
	}
	public Double getCoutaT24() {
		return coutaT24;
	}
	public void setCoutaT24(Double coutaT24) {
		this.coutaT24 = coutaT24;
	}
	public Date getFechaProxAmortizacion() {
		return fechaProxAmortizacion;
	}
	public void setFechaProxAmortizacion(Date fechaProxAmortizacion) {
		this.fechaProxAmortizacion = fechaProxAmortizacion;
	}
	public Double getPrincipalProxVencer() {
		return principalProxVencer;
	}
	public void setPrincipalProxVencer(Double principalProxVencer) {
		this.principalProxVencer = principalProxVencer;
	}
	public Double getInteresProxVencer() {
		return interesProxVencer;
	}
	public void setInteresProxVencer(Double interesProxVencer) {
		this.interesProxVencer = interesProxVencer;
	}
	public Double getIvaProxVencer() {
		return ivaProxVencer;
	}
	public void setIvaProxVencer(Double ivaProxVencer) {
		this.ivaProxVencer = ivaProxVencer;
	}
	public Double getCapitalVencido() {
		return capitalVencido;
	}
	public void setCapitalVencido(Double capitalVencido) {
		this.capitalVencido = capitalVencido;
	}
	public Double getInteresVencido() {
		return interesVencido;
	}
	public void setInteresVencido(Double interesVencido) {
		this.interesVencido = interesVencido;
	}
	public Double getIvaInteres() {
		return ivaInteres;
	}
	public void setIvaInteres(Double ivaInteres) {
		this.ivaInteres = ivaInteres;
	}
	public Double getInteresMoratorio() {
		return interesMoratorio;
	}
	public void setInteresMoratorio(Double interesMoratorio) {
		this.interesMoratorio = interesMoratorio;
	}
	public Double getIvaInteresMoratorio() {
		return ivaInteresMoratorio;
	}
	public void setIvaInteresMoratorio(Double ivaInteresMoratorio) {
		this.ivaInteresMoratorio = ivaInteresMoratorio;
	}
	
	
}
