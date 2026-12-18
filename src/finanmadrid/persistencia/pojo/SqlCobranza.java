package finanmadrid.persistencia.pojo;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlCobranza implements java.io.Serializable {

	private Long idOper;
	private Date fechaInicio;
	private Date primerExigible;
	private Date ultimoExigible;
	private Long plazoActual;
	private Double mensualidadActual;
	private Double insultoInicial;
	private Integer numeroCobros;
	private Date ultimaFechaCobro;
	private Double amortizaciones;
	private Date fechaVencimientoPago;
	private Double mesesAtraso;
	private Integer factuacionesImpagadas;
	private Double insoluto;
	private Double saldoImpagado;
	private Double capitalVencido;
	private Double interesMes;
	private Double ivaMes;
	private Double moratorios;
	private Integer incidencias;
	private String peorCartera;
	private Double totalLiquidar;

	public SqlCobranza() {
		super();
	}

	@Id
	@Column(name="id_oper")
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	@Column(name="fecha_inicio")
	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	@Column(name="primer_exigible")
	public Date getPrimerExigible() {
		return primerExigible;
	}

	public void setPrimerExigible(Date primerExigible) {
		this.primerExigible = primerExigible;
	}

	@Column(name="ultimo_exigible")
	public Date getUltimoExigible() {
		return ultimoExigible;
	}

	public void setUltimoExigible(Date ultimoExigible) {
		this.ultimoExigible = ultimoExigible;
	}

	@Column(name="plazo_actual")
	public Long getPlazoActual() {
		return plazoActual;
	}

	public void setPlazoActual(Long plazoActual) {
		this.plazoActual = plazoActual;
	}

	@Column(name="mensualidad_actual")
	public Double getMensualidadActual() {
		return mensualidadActual;
	}

	public void setMensualidadActual(Double mensualidadActual) {
		this.mensualidadActual = mensualidadActual;
	}

	@Column(name="insoluto_inicial")
	public Double getInsultoInicial() {
		return insultoInicial;
	}

	public void setInsultoInicial(Double insultoInicial) {
		this.insultoInicial = insultoInicial;
	}

	@Column(name="numero_cobros")
	public Integer getNumeroCobros() {
		return numeroCobros;
	}

	public void setNumeroCobros(Integer numeroCobros) {
		this.numeroCobros = numeroCobros;
	}

	@Column(name="ULTIMA_FECHA_COBRO")
	public Date getUltimaFechaCobro() {
		return ultimaFechaCobro;
	}

	public void setUltimaFechaCobro(Date ultimaFechaCobro) {
		this.ultimaFechaCobro = ultimaFechaCobro;
	}

	@Column(name="amortizaciones")
	public Double getAmortizaciones() {
		return amortizaciones;
	}

	public void setAmortizaciones(Double amortizaciones) {
		this.amortizaciones = amortizaciones;
	}

	@Column(name="fecha_vencimiento_pago")
	public Date getFechaVencimientoPago() {
		return fechaVencimientoPago;
	}

	public void setFechaVencimientoPago(Date fechaVencimientoPago) {
		this.fechaVencimientoPago = fechaVencimientoPago;
	}

	@Column(name="meses_atraso")
	public Double getMesesAtraso() {
		return mesesAtraso;
	}

	public void setMesesAtraso(Double mesesAtraso) {
		this.mesesAtraso = mesesAtraso;
	}
	
	@Column(name="facturaciones_impagadas")
	public Integer getFactuacionesImpagadas() {
		return factuacionesImpagadas;
	}

	public void setFactuacionesImpagadas(Integer factuacionesImpagadas) {
		this.factuacionesImpagadas = factuacionesImpagadas;
	}

	@Column(name="insoluto")
	public Double getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}

	@Column(name="saldo_impagado")
	public Double getSaldoImpagado() {
		return saldoImpagado;
	}

	public void setSaldoImpagado(Double saldoImpagado) {
		this.saldoImpagado = saldoImpagado;
	}

	@Column(name="capital_vencido")
	public Double getCapitalVencido() {
		return capitalVencido;
	}

	public void setCapitalVencido(Double capitalVencido) {
		this.capitalVencido = capitalVencido;
	}

	@Column(name="interes_mes")
	public Double getInteresMes() {
		return interesMes;
	}

	public void setInteresMes(Double interesMes) {
		this.interesMes = interesMes;
	}

	@Column(name="iva_mes")
	public Double getIvaMes() {
		return ivaMes;
	}

	public void setIvaMes(Double ivaMes) {
		this.ivaMes = ivaMes;
	}

	@Column(name="moratorios")
	public Double getMoratorios() {
		return moratorios;
	}

	public void setMoratorios(Double moratorios) {
		this.moratorios = moratorios;
	}

	@Column(name="incidencias")
	public Integer getIncidencias() {
		return incidencias;
	}

	public void setIncidencias(Integer incidencias) {
		this.incidencias = incidencias;
	}

	@Column(name="peor_cartera")
	public String getPeorCartera() {
		return peorCartera;
	}

	public void setPeorCartera(String peorCartera) {
		this.peorCartera = peorCartera;
	}

	@Column(name="total_liquidar")
	public Double getTotalLiquidar() {
		return totalLiquidar;
	}

	public void setTotalLiquidar(Double totalLiquidar) {
		this.totalLiquidar = totalLiquidar;
	}

	
	
}