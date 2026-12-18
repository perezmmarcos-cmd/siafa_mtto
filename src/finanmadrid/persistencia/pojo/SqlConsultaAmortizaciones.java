package finanmadrid.persistencia.pojo;

import java.util.Date;

import finanmadrid.comun.dominio.decora.AmortizaDeco;

/**
 * 
 * @author flagunas
 *
 */
public class SqlConsultaAmortizaciones implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	private Long numeroRecibo;
	private Date fechaFin;
	private Date fechaInicio;
	private Double cobroAmortizacion;
	private Double cobroIva;
	private Double cobroInteres;
	private Double pagoAmortizacion;
	private Double pagoInteres;
	private Double pagoIva;
	private DetCobros detCobros;
	private Cobros cobros;
	private CatTiposCobro catTiposCobro;
	
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	public Date getFechaFin() {		
		return fechaFin;
	}
	public Date getFechaExigibilidad() {
		Date fecha = fechaFin; 
		if (!fechaFin.equals(fechaInicio)){
			fecha = AmortizaDeco.getExige(this);
		}
		return fecha;
	}
	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}
	public Date getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	public void setFechaVencimiento(Date fechaVencimiento) {
		this.fechaFin = fechaVencimiento;
	}
	public Double getCobroAmortizacion() {
		return cobroAmortizacion;
	}
	public void setCobroAmortizacion(Double cobroAmortizacion) {
		this.cobroAmortizacion = cobroAmortizacion;
	}
	public Double getCobroIva() {
		return cobroIva;
	}
	public void setCobroIva(Double cobroIva) {
		this.cobroIva = cobroIva;
	}
	public Double getCobroInteres() {
		return cobroInteres;
	}
	public void setCobroInteres(Double cobroInteres) {
		this.cobroInteres = cobroInteres;
	}
	public Double getPagoAmortizacion() {
		return pagoAmortizacion;
	}
	public void setPagoAmortizacion(Double pagoAmortizacion) {
		this.pagoAmortizacion = pagoAmortizacion;
	}
	public Double getPagoInteres() {
		return pagoInteres;
	}
	public void setPagoInteres(Double pagoInteres) {
		this.pagoInteres = pagoInteres;
	}
	public Double getPagoIva() {
		return pagoIva;
	}
	public void setPagoIva(Double pagoIva) {
		this.pagoIva = pagoIva;
	}
	public DetCobros getDetCobros() {
		return detCobros;
	}
	public void setDetCobros(DetCobros detCobros) {
		this.detCobros = detCobros;
	}
	public Cobros getCobros() {
		return cobros;
	}
	public void setCobros(Cobros cobros) {
		this.cobros = cobros;
	}
	public CatTiposCobro getCatTiposCobro() {
		return catTiposCobro;
	}
	public void setCatTiposCobro(CatTiposCobro catTiposCobro) {
		this.catTiposCobro = catTiposCobro;
	}
	
}
