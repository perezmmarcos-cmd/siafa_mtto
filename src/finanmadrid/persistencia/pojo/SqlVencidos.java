package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlVencidos implements Serializable 
{
	private static final long serialVersionUID = 1L;
	private AmortizacionesId id;
	private Amortizaciones amortizaciones; 
	private Double amortizacionExigible;
	private Double cobroAmortizacion;
	
	public AmortizacionesId getId() 
	{
		return id;
	}
	public void setId(AmortizacionesId id) {
		this.id = id;
	}
	public Amortizaciones getAmortizaciones() {
		return amortizaciones;
	}
	public void setAmortizaciones(Amortizaciones amortizaciones) {
		this.amortizaciones = amortizaciones;
	}
	public Double getAmortizacionExigible() {
		return amortizacionExigible;
	}
	public void setAmortizacionExigible(Double amortizacionExigible) {
		this.amortizacionExigible = amortizacionExigible;
	}
	public Double getCobroAmortizacion() {
		return cobroAmortizacion;
	}
	public void setCobroAmortizacion(Double cobroAmortizacion) {
		this.cobroAmortizacion = cobroAmortizacion;
	}	
}
