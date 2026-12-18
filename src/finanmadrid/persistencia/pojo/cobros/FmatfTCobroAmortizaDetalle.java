package finanmadrid.persistencia.pojo.cobros;

import finanmadrid.persistencia.pojo.CobrosAmortizacion;
import finanmadrid.persistencia.pojo.FmatfTAmortizacionesDetalle;
import finanmadrid.persistencia.pojo.FmatfTCatAccesorioAmortiza;

/**
 * FmatfTCobroAmortizaDetalle entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCobroAmortizaDetalle implements java.io.Serializable {

	private static final long serialVersionUID = -8955925302972937917L;
	
	private FmatfTCobroAmortizaDetalleId id;
	private CobrosAmortizacion cobrosAmortizacion;
	private FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle; 
	private FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza;
	private Double capital = 0.0;
	private Double interes = 0.0;
	private Double iva = 0.0;

	// Constructors

	/** default constructor */
	public FmatfTCobroAmortizaDetalle() {
	}
	
	public FmatfTCobroAmortizaDetalle(Long idOper, Long numeroRecibo, Long idAccesorio, Long idDetCobro) {
		this.id = new FmatfTCobroAmortizaDetalleId(idOper, numeroRecibo, idAccesorio, idDetCobro);
	}
	
	public FmatfTCobroAmortizaDetalle(FmatfTCobroAmortizaDetalleId id, CobrosAmortizacion cobrosAmortizacion, FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle,
			FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza, Double capital, Double interes, Double iva) {
		super();
		this.id = id;
		this.cobrosAmortizacion = cobrosAmortizacion;
		this.fmatfTAmortizacionesDetalle = fmatfTAmortizacionesDetalle;
		this.fmatfTCatAccesorioAmortiza = fmatfTCatAccesorioAmortiza;
		this.capital = capital;
		this.interes = interes;
		this.iva = iva;
	}


	/** full constructor */
	public FmatfTCobroAmortizaDetalle(FmatfTCobroAmortizaDetalleId id, CobrosAmortizacion cobrosAmortizacion, FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza, Double capital, Double interes,
			Double iva, Double extraordinario) {
		this.id = id;
		this.cobrosAmortizacion = cobrosAmortizacion;
		this.fmatfTCatAccesorioAmortiza = fmatfTCatAccesorioAmortiza;
		this.capital = capital;
		this.interes = interes;
		this.iva = iva;
	}

	// Property accessors

	public FmatfTCobroAmortizaDetalleId getId() {
		return this.id;
	}

	public void setId(FmatfTCobroAmortizaDetalleId id) {
		this.id = id;
	}

	public CobrosAmortizacion getCobrosAmortizacion() {
		return this.cobrosAmortizacion;
	}

	public void setCobrosAmortizacion(CobrosAmortizacion cobrosAmortizacion) {
		this.cobrosAmortizacion = cobrosAmortizacion;
	}

	public FmatfTAmortizacionesDetalle getFmatfTAmortizacionesDetalle() {
		return fmatfTAmortizacionesDetalle;
	}

	public void setFmatfTAmortizacionesDetalle(FmatfTAmortizacionesDetalle fmatfTAmortizacionesDetalle) {
		this.fmatfTAmortizacionesDetalle = fmatfTAmortizacionesDetalle;
	}

	public FmatfTCatAccesorioAmortiza getFmatfTCatAccesorioAmortiza() {
		return this.fmatfTCatAccesorioAmortiza;
	}

	public void setFmatfTCatAccesorioAmortiza(FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza) {
		this.fmatfTCatAccesorioAmortiza = fmatfTCatAccesorioAmortiza;
	}

	public Double getCapital() {
		return this.capital;
	}

	public void setCapital(Double capital) {
		this.capital = capital;
	}

	public Double getInteres() {
		return this.interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	public Double getIva() {
		return this.iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

}