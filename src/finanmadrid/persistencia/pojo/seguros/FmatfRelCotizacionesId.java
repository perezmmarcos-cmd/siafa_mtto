package finanmadrid.persistencia.pojo.seguros;

import finanmadrid.persistencia.pojo.Cotizaciones;


/**
 * FmatfTCotizacionSeguro entity. @author MyEclipse Persistence Tools
 */

public class FmatfRelCotizacionesId implements java.io.Serializable {

	private static final long serialVersionUID = 6163478726715364091L;
	
	private FmatfTCotizacionSeguro fmatfTCotizacionSeguro; 
	private Cotizaciones cotizaciones;
	
	public FmatfRelCotizacionesId(
			FmatfTCotizacionSeguro fmatfTCotizacionSeguro,
			Cotizaciones cotizaciones) {
		super();
		this.fmatfTCotizacionSeguro = fmatfTCotizacionSeguro;
		this.cotizaciones = cotizaciones;
	}
	
	public FmatfTCotizacionSeguro getFmatfTCotizacionSeguro() {
		return fmatfTCotizacionSeguro;
	}
	public void setFmatfTCotizacionSeguro(
			FmatfTCotizacionSeguro fmatfTCotizacionSeguro) {
		this.fmatfTCotizacionSeguro = fmatfTCotizacionSeguro;
	}
	public Cotizaciones getCotizaciones() {
		return cotizaciones;
	}
	public void setCotizaciones(Cotizaciones cotizaciones) {
		this.cotizaciones = cotizaciones;
	} 
	
}