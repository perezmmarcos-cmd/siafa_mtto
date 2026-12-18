package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwRecibosPendientes entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwRecibosPendientes implements java.io.Serializable {
	
	public static final String SALDO_INSOLUTO = "insolutoNeto";
	
	private AmortizacionesId id;
	private Long idStatusRecibo;
	private Long idStatusPago; //1 pagado, 2 parcial, 3 impagado/no adeudado
	private Date fechaExigibilidad;

	private Double saldoIva;
	private Double saldoInteres;
	private Double saldoAmortiza;
	private Double moratorios;
	private Double ivaMoratorios;
	private Double gastosCobranza;
	private Double ivaGastosCobranza;
	private Double mensualidad;
	private Double moraAsignada;
	private Double moraPagada;
	private Double saldoComision;
	private Double saldoIvaComision;


	private Double insolutoNeto;

	
	public VwRecibosPendientes() {}
	
	public VwRecibosPendientes(Long idOper, Long numeroRecibo, Date fechaExigibilidad, Double saldoAmortiza, Double saldoInteres, Double saldoIva, Double mensualidad, Double insolutoNeto) {
		super();
		this.id = new AmortizacionesId(numeroRecibo, idOper);
		this.fechaExigibilidad = fechaExigibilidad;
		this.saldoIva = saldoIva;
		this.saldoInteres = saldoInteres;
		this.saldoAmortiza = saldoAmortiza;
		this.mensualidad = mensualidad;
		this.insolutoNeto = insolutoNeto;
	}


	public Double getSaldoIva() {
		return saldoIva;
	}

	public void setSaldoIva(Double saldoIva) {
		this.saldoIva = saldoIva;
	}

	public Double getSaldoInteres() {
		return saldoInteres;
	}

	public void setSaldoInteres(Double saldoInteres) {
		this.saldoInteres = saldoInteres;
	}

	public Double getSaldoAmortiza() {
		return saldoAmortiza;
	}

	public void setSaldoAmortiza(Double saldoAmortiza) {
		this.saldoAmortiza = saldoAmortiza;
	}

	public Double getMoratorios() {
		return moratorios;
	}

	public void setMoratorios(Double moratorios) {
		this.moratorios = moratorios;
	}

	public Double getIvaMoratorios() {
		return ivaMoratorios;
	}

	public void setIvaMoratorios(Double ivaMoratorios) {
		this.ivaMoratorios = ivaMoratorios;
	}

	public Double getGastosCobranza() {
		return gastosCobranza;
	}

	public void setGastosCobranza(Double gastosCobranza) {
		this.gastosCobranza = gastosCobranza;
	}

	public Double getIvaGastosCobranza() {
		return ivaGastosCobranza;
	}

	public void setIvaGastosCobranza(Double ivaGastosCobranza) {
		this.ivaGastosCobranza = ivaGastosCobranza;
	}

	public Long getIdStatusRecibo() {
		return idStatusRecibo;
	}

	public void setIdStatusRecibo(Long idStatusRecibo) {
		this.idStatusRecibo = idStatusRecibo;
	}

	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}

	public Date getFechaExigibilidad() {
		return fechaExigibilidad;
	}

	public void setFechaExigibilidad(Date fechaExigibilidad) {
		this.fechaExigibilidad = fechaExigibilidad;
	}

	public AmortizacionesId getId() {
		return id;
	}

	public void setId(AmortizacionesId id) {
		this.id = id;
	}

	public VwRecibosPendientes(AmortizacionesId id, Double saldoIva,
			Double saldoInteres, Double saldoAmortiza, Double moratorios,
			Double ivaMoratorios, Double gastosCobranza,
			Double ivaGastosCobranza, Long idStatusRecibo, Double mensualidad,
			Date fechaExigibilidad, Double moraAsignada, Double moraPagada) {
		super();
		this.id = id;
		this.saldoIva = saldoIva;
		this.saldoInteres = saldoInteres;
		this.saldoAmortiza = saldoAmortiza;
		this.moratorios = moratorios;
		this.ivaMoratorios = ivaMoratorios;
		this.gastosCobranza = gastosCobranza;
		this.ivaGastosCobranza = ivaGastosCobranza;
		this.idStatusRecibo = idStatusRecibo;
		this.mensualidad = mensualidad;
		this.fechaExigibilidad = fechaExigibilidad;
		this.moraAsignada = moraAsignada;
		this.moraPagada = moraPagada;
	}

	public Double getMoraAsignada() {
		return moraAsignada;
	}

	public void setMoraAsignada(Double moraAsignada) {
		this.moraAsignada = moraAsignada;
	}

	public Double getMoraPagada() {
		return moraPagada;
	}

	public void setMoraPagada(Double moraPagada) {
		this.moraPagada = moraPagada;
	}

	public Long getIdStatusPago() {
		return idStatusPago;
	}

	public void setIdStatusPago(Long idStatusPago) {
		this.idStatusPago = idStatusPago;
	}

	public VwRecibosPendientes(AmortizacionesId id, Long idStatusRecibo,
			Long idStatusPago, Date fechaExigibilidad, Double saldoIva,
			Double saldoInteres, Double saldoAmortiza, Double moratorios,
			Double ivaMoratorios, Double gastosCobranza,
			Double ivaGastosCobranza, Double mensualidad, Double moraAsignada,
			Double moraPagada) {
		super();
		this.id = id;
		this.idStatusRecibo = idStatusRecibo;
		this.idStatusPago = idStatusPago;
		this.fechaExigibilidad = fechaExigibilidad;
		this.saldoIva = saldoIva;
		this.saldoInteres = saldoInteres;
		this.saldoAmortiza = saldoAmortiza;
		this.moratorios = moratorios;
		this.ivaMoratorios = ivaMoratorios;
		this.gastosCobranza = gastosCobranza;
		this.ivaGastosCobranza = ivaGastosCobranza;
		this.mensualidad = mensualidad;
		this.moraAsignada = moraAsignada;
		this.moraPagada = moraPagada;
	}

	public VwRecibosPendientes(AmortizacionesId id, Long idStatusRecibo,
			Long idStatusPago, Date fechaExigibilidad, Double saldoIva,
			Double saldoInteres, Double saldoAmortiza, Double moratorios,
			Double ivaMoratorios, Double gastosCobranza,
			Double ivaGastosCobranza, Double mensualidad, Double moraAsignada,
			Double moraPagada, Double insolutoNeto) {
		super();
		this.id = id;
		this.idStatusRecibo = idStatusRecibo;
		this.idStatusPago = idStatusPago;
		this.fechaExigibilidad = fechaExigibilidad;
		this.saldoIva = saldoIva;
		this.saldoInteres = saldoInteres;
		this.saldoAmortiza = saldoAmortiza;
		this.moratorios = moratorios;
		this.ivaMoratorios = ivaMoratorios;
		this.gastosCobranza = gastosCobranza;
		this.ivaGastosCobranza = ivaGastosCobranza;
		this.mensualidad = mensualidad;
		this.moraAsignada = moraAsignada;
		this.moraPagada = moraPagada;
		this.insolutoNeto = insolutoNeto;
	}

	public Double getInsolutoNeto() {
		return insolutoNeto;
	}

	public void setInsolutoNeto(Double insolutoNeto) {
		this.insolutoNeto = insolutoNeto;
	}

	public Double getSaldoComision() {
		return saldoComision;
	}

	public void setSaldoComision(Double saldoComision) {
		this.saldoComision = saldoComision;
	}

	public Double getSaldoIvaComision() {
		return saldoIvaComision;
	}

	public void setSaldoIvaComision(Double saldoIvaComision) {
		this.saldoIvaComision = saldoIvaComision;
	}
	public VwRecibosPendientes(AmortizacionesId id, Long idStatusRecibo,
			Long idStatusPago, Date fechaExigibilidad, Double saldoIva,
			Double saldoInteres, Double saldoAmortiza, Double moratorios,
			Double ivaMoratorios, Double gastosCobranza,
			Double ivaGastosCobranza, Double mensualidad, Double moraAsignada,
			Double moraPagada, Double insolutoNeto,Double saldoComision, Double saldoIvaComision) {
		super();
		this.id = id;
		this.idStatusRecibo = idStatusRecibo;
		this.idStatusPago = idStatusPago;
		this.fechaExigibilidad = fechaExigibilidad;
		this.saldoIva = saldoIva;
		this.saldoInteres = saldoInteres;
		this.saldoAmortiza = saldoAmortiza;
		this.moratorios = moratorios;
		this.ivaMoratorios = ivaMoratorios;
		this.gastosCobranza = gastosCobranza;
		this.ivaGastosCobranza = ivaGastosCobranza;
		this.mensualidad = mensualidad;
		this.moraAsignada = moraAsignada;
		this.moraPagada = moraPagada;
		this.insolutoNeto = insolutoNeto;
		this.saldoComision =saldoComision;
		this.saldoIvaComision=saldoComision;
	}
	
}