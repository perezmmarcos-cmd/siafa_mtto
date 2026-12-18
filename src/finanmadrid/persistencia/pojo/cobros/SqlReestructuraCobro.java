package finanmadrid.persistencia.pojo.cobros;

import java.io.Serializable;
import java.util.Date;

public class SqlReestructuraCobro implements Serializable {
	
	private Long idOper;
	private Double amortizacion;
	private Double extra;
	private Double interes;
	private Double iva;
	private Double amortizacionCobrado;
	private Double interesCobrado;
	private Double ivaCobrado;
	private Long   numeroRecibo;
	private Date   fechaInicio;
	private Double totalAmortiza;
	private Double totalCobro;
	
	public SqlReestructuraCobro() {
		super();
	}

	public SqlReestructuraCobro(Long idOper, Double amortizacion, Double extra,
			Double interes, Double iva, Double amortizacionCobrado,
			Double interesCobrado, Double ivaCobrado, Long numeroRecibo,
			Date fechaInicio, Double totalAmortiza, Double totalCobro) {
		super();
		this.idOper = idOper;
		this.amortizacion = amortizacion;
		this.extra = extra;
		this.interes = interes;
		this.iva = iva;
		this.amortizacionCobrado = amortizacionCobrado;
		this.interesCobrado = interesCobrado;
		this.ivaCobrado = ivaCobrado;
		this.numeroRecibo = numeroRecibo;
		this.fechaInicio = fechaInicio;
		this.totalAmortiza = totalAmortiza;
		this.totalCobro = totalCobro;
	}




	public Double getTotalAmortiza() {
		return totalAmortiza;
	}

	public void setTotalAmortiza(Double totalAmortiza) {
		this.totalAmortiza = totalAmortiza;
	}

	public Double getTotalCobro() {
		return totalCobro;
	}

	public void setTotalCobro(Double totalCobro) {
		this.totalCobro = totalCobro;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Double getAmortizacion() {
		return amortizacion;
	}

	public void setAmortizacion(Double amortizacion) {
		this.amortizacion = amortizacion;
	}

	public Double getExtra() {
		return extra;
	}

	public void setExtra(Double extra) {
		this.extra = extra;
	}

	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Double getAmortizacionCobrado() {
		return amortizacionCobrado;
	}

	public void setAmortizacionCobrado(Double amortizacionCobrado) {
		this.amortizacionCobrado = amortizacionCobrado;
	}

	public Double getInteresCobrado() {
		return interesCobrado;
	}

	public void setInteresCobrado(Double interesCobrado) {
		this.interesCobrado = interesCobrado;
	}

	public Double getIvaCobrado() {
		return ivaCobrado;
	}

	public void setIvaCobrado(Double ivaCobrado) {
		this.ivaCobrado = ivaCobrado;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}
	
}
