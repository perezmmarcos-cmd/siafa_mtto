package finanmadrid.persistencia.pojo;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import finanmadrid.constantes.CobrosConstantes.EstadoRecibo;
import finanmadrid.persistencia.pojo.cobros.FmatfTCobroAmortizaDetalle;

/**
 * FmatfTAmortizacionesDetalle entity. @author MyEclipse Persistence Tools
 */

public class FmatfTAmortizacionesDetalle implements java.io.Serializable {

	private static final long serialVersionUID = -991189777285351682L;
	
	private FmatfTAmortizacionesDetalleId id;
	private FmatfTCatEstadoRecibo fmatfTCatEstadoRecibo;
	private Amortizaciones amortizaciones;
	private FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza;
	private Date fechaInicio;
	private Date fechaFin;
	private Double insoluto;
	private Double capital;
	private Double interes;
	private Double iva;
	private Double extraordinario;
	
	private Set<FmatfTCobroAmortizaDetalle> fmatfTCobroAmortizaDetalles = new HashSet<FmatfTCobroAmortizaDetalle>(0); 

	// Constructors

	/** default constructor */
	public FmatfTAmortizacionesDetalle() {
	}

	public FmatfTAmortizacionesDetalle(Long idOper, Long numeroRecibo, Long idAccesorio) {
		this.id =  new FmatfTAmortizacionesDetalleId(idOper, numeroRecibo, idAccesorio);
		this.fmatfTCatEstadoRecibo = new FmatfTCatEstadoRecibo(EstadoRecibo.PENDIENTE.getId());
	}
	
	public FmatfTAmortizacionesDetalle(Long idOper, Long numeroRecibo, Long idAccesorio, Date fechaInicio, Date fechaFin) {
		this.id =  new FmatfTAmortizacionesDetalleId(idOper, numeroRecibo, idAccesorio);
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.fmatfTCatEstadoRecibo = new FmatfTCatEstadoRecibo(EstadoRecibo.PENDIENTE.getId());
	}
	
	/** full constructor */
	public FmatfTAmortizacionesDetalle(FmatfTAmortizacionesDetalleId id, FmatfTCatEstadoRecibo fmatfTCatEstadoRecibo, Amortizaciones amortizaciones,
			FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza, Date fechaInicio, Date fechaFin, Double insoluto, Double capital, Double interes, Double iva, Double extraordinario) {
		this.id = id;
		this.fmatfTCatEstadoRecibo = fmatfTCatEstadoRecibo;
		this.amortizaciones = amortizaciones;
		this.fmatfTCatAccesorioAmortiza = fmatfTCatAccesorioAmortiza;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.insoluto = insoluto;
		this.capital = capital;
		this.interes = interes;
		this.iva = iva;
		this.extraordinario = extraordinario;
	}

	public FmatfTAmortizacionesDetalle(FmatfTAmortizacionesDetalleId id, FmatfTCatEstadoRecibo fmatfTCatEstadoRecibo, Amortizaciones amortizaciones,
			FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza, Date fechaInicio, Date fechaFin, Double insoluto, Double capital, Double interes, Double iva, Double extraordinario,
			Set<FmatfTCobroAmortizaDetalle> fmatfTCobroAmortizaDetalles) {
		super();
		this.id = id;
		this.fmatfTCatEstadoRecibo = fmatfTCatEstadoRecibo;
		this.amortizaciones = amortizaciones;
		this.fmatfTCatAccesorioAmortiza = fmatfTCatAccesorioAmortiza;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.insoluto = insoluto;
		this.capital = capital;
		this.interes = interes;
		this.iva = iva;
		this.extraordinario = extraordinario;
		this.fmatfTCobroAmortizaDetalles = fmatfTCobroAmortizaDetalles;
	}

	// Property accessors

	public FmatfTAmortizacionesDetalleId getId() {
		return this.id;
	}

	public void setId(FmatfTAmortizacionesDetalleId id) {
		this.id = id;
	}

	public FmatfTCatEstadoRecibo getFmatfTCatEstadoRecibo() {
		return this.fmatfTCatEstadoRecibo;
	}

	public void setFmatfTCatEstadoRecibo(FmatfTCatEstadoRecibo fmatfTCatEstadoRecibo) {
		this.fmatfTCatEstadoRecibo = fmatfTCatEstadoRecibo;
	}

	public Amortizaciones getAmortizaciones() {
		return this.amortizaciones;
	}

	public void setAmortizaciones(Amortizaciones amortizaciones) {
		this.amortizaciones = amortizaciones;
	}

	public FmatfTCatAccesorioAmortiza getFmatfTCatAccesorioAmortiza() {
		return this.fmatfTCatAccesorioAmortiza;
	}

	public void setFmatfTCatAccesorioAmortiza(FmatfTCatAccesorioAmortiza fmatfTCatAccesorioAmortiza) {
		this.fmatfTCatAccesorioAmortiza = fmatfTCatAccesorioAmortiza;
	}

	public Date getFechaInicio() {
		return this.fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public Date getFechaFin() {
		return this.fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Double getInsoluto() {
		return this.insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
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

	public Double getExtraordinario() {
		return this.extraordinario;
	}

	public void setExtraordinario(Double extraordinario) {
		this.extraordinario = extraordinario;
	}

	public Set<FmatfTCobroAmortizaDetalle> getFmatfTCobroAmortizaDetalles() {
		return fmatfTCobroAmortizaDetalles;
	}

	public void setFmatfTCobroAmortizaDetalles(Set<FmatfTCobroAmortizaDetalle> fmatfTCobroAmortizaDetalles) {
		this.fmatfTCobroAmortizaDetalles = fmatfTCobroAmortizaDetalles;
	}

}