package finanmadrid.persistencia.pojo.amortizacion;

import java.util.Date;


/**
 * FmatfTComisionCarenciaMensual entity. @author MyEclipse Persistence Tools
 */

public class FmatfTComisionCarenciaMensual implements java.io.Serializable {

	// Fields

	/**
	 * 
	 */
	private static final long serialVersionUID = 3980503711930405798L;
	private FmatfTComisionCarenciaMensualId id;
	private Date fechaInicio;
	private Date fechaFin;
	private Double interes;
	private Double iva;

	// Constructors

	/** default constructor */
	public FmatfTComisionCarenciaMensual() {
	}

	/** minimal constructor */
	public FmatfTComisionCarenciaMensual(FmatfTComisionCarenciaMensualId id,
			Double interes) {
		this.id = id;
		this.interes = interes;
	}

	/** full constructor */
	public FmatfTComisionCarenciaMensual(FmatfTComisionCarenciaMensualId id,
			Date fechaInicio, Date fechaFin, Double interes,
			Double iva) {
		this.id = id;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.interes = interes;
		this.iva = iva;
	}

	// Property accessors

	public FmatfTComisionCarenciaMensualId getId() {
		return this.id;
	}

	public void setId(FmatfTComisionCarenciaMensualId id) {
		this.id = id;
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