package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class VwBitCotizaciones implements Serializable {
	private VwBitCotizacionesId id;
	private Cotizaciones cotizaciones;
	private Double montoFinanciado;
	public VwBitCotizaciones() {
		super();
	}
	public VwBitCotizaciones(VwBitCotizacionesId id, Cotizaciones cotizaciones) {
		super();
		this.id = id;
		this.cotizaciones = cotizaciones;
	}
	public VwBitCotizacionesId getId() {
		return id;
	}
	public void setId(VwBitCotizacionesId id) {
		this.id = id;
	}
	public Cotizaciones getCotizaciones() {
		return cotizaciones;
	}
	public void setCotizaciones(Cotizaciones cotizaciones) {
		this.cotizaciones = cotizaciones;
	}
	public Double getMontoFinanciado() {
		return montoFinanciado;
	}
	public void setMontoFinanciado(Double montoFinanciado) {
		this.montoFinanciado = montoFinanciado;
	}
}
