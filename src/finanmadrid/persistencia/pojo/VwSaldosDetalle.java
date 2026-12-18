package finanmadrid.persistencia.pojo;

/**
 * VwSaldosDetalle entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwSaldosDetalle implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Double amortizacionActual;
	private Double amortizacionSiguiente;
	private Double insoluto;
	private Double saldoVencido;
	private Double pagosRealizados;
	private Double saldoVdoDevengado;
	
	public Double getSaldoVdoDevengado() {
		return saldoVdoDevengado;
	}
	public void setSaldoVdoDevengado(Double saldoVdoDevengado) {
		this.saldoVdoDevengado = saldoVdoDevengado;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Double getAmortizacionActual() {
		return amortizacionActual;
	}
	public void setAmortizacionActual(Double amortizacionActual) {
		this.amortizacionActual = amortizacionActual;
	}
	public Double getAmortizacionSiguiente() {
		return amortizacionSiguiente;
	}
	public void setAmortizacionSiguiente(Double amortizacionSiguiente) {
		this.amortizacionSiguiente = amortizacionSiguiente;
	}
	public Double getInsoluto() {
		return insoluto;
	}
	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}
	public Double getSaldoVencido() {
		return saldoVencido;
	}
	public void setSaldoVencido(Double saldoVencido) {
		this.saldoVencido = saldoVencido;
	}
	public Double getPagosRealizados() {
		return pagosRealizados;
	}
	public void setPagosRealizados(Double pagosRealizados) {
		this.pagosRealizados = pagosRealizados;
	}
	public VwSaldosDetalle(Long idOper, Double amortizacionActual,
			Double amortizacionSiguiente, Double insoluto, Double saldoVencido,
			Double pagosRealizados, Double saldoVdoDevengado) {
		super();
		this.idOper = idOper;
		this.amortizacionActual = amortizacionActual;
		this.amortizacionSiguiente = amortizacionSiguiente;
		this.insoluto = insoluto;
		this.saldoVencido = saldoVencido;
		this.pagosRealizados = pagosRealizados;
		this.saldoVdoDevengado = saldoVdoDevengado;
	}
	public VwSaldosDetalle() {
		super();
	}
	
	
}