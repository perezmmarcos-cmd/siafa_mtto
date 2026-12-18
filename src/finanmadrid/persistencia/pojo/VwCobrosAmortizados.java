package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class VwCobrosAmortizados implements Serializable 
{
	private CobrosAmortizacionId id;
	private Double pagoAmortizacion;
	private Double pagoInteres;
	private Double pagoIva;
	
	private Long abonos;
	public Long getAbonos() {
		return abonos;
	}
	public void setAbonos(Long abonos) {
		this.abonos = abonos;
	}

	public VwCobrosAmortizados(CobrosAmortizacionId id,Double pagoAmortizacion, Double pagoInteres, Double pagoIva,Long abonos) 
	{
		super();
		this.id = id;
		this.pagoAmortizacion = pagoAmortizacion;
		this.pagoInteres = pagoInteres;
		this.pagoIva = pagoIva;
		this.abonos = abonos;
	}
	public VwCobrosAmortizados() {
		super();
	}
	public CobrosAmortizacionId getId() {
		return id;
	}
	public void setId(CobrosAmortizacionId id) {
		this.id = id;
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
}
