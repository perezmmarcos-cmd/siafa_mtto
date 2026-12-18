package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * FmatfTContingenciaDetalle entity. @author MyEclipse Persistence Tools
 */

public class FmatfTContingenciaDetalle implements java.io.Serializable {

	// Fields

	private FmatfTContingenciaDetalleId id;
	private Operaciones operaciones;
	private FmatfTContingencias fmatfTContingencias;
	private Short meses;
	private Date fechaInicio;
	private Date fechaFin;
	private Date fechaAplicacion;
	private Boolean llamada;

	// Constructors

	/** default constructor */
	public FmatfTContingenciaDetalle() {
	}

	/** minimal constructor */
	public FmatfTContingenciaDetalle(FmatfTContingenciaDetalleId id,
			Operaciones operaciones, FmatfTContingencias fmatfTContingencias) {
		this.id = id;
		this.operaciones = operaciones;
		this.fmatfTContingencias = fmatfTContingencias;
	}

	/** full constructor */
	public FmatfTContingenciaDetalle(FmatfTContingenciaDetalleId id,
			Operaciones operaciones, FmatfTContingencias fmatfTContingencias,
			Short meses, Date fechaInicio, Date fechaFin, Date fechaAplicacion,
			Boolean llamada) {
		this.id = id;
		this.operaciones = operaciones;
		this.fmatfTContingencias = fmatfTContingencias;
		this.meses = meses;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.fechaAplicacion = fechaAplicacion;
		this.llamada = llamada;
	}

	// Property accessors

	public FmatfTContingenciaDetalleId getId() {
		return this.id;
	}

	public void setId(FmatfTContingenciaDetalleId id) {
		this.id = id;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public FmatfTContingencias getFmatfTContingencias() {
		return this.fmatfTContingencias;
	}

	public void setFmatfTContingencias(FmatfTContingencias fmatfTContingencias) {
		this.fmatfTContingencias = fmatfTContingencias;
	}

	public Short getMeses() {
		return this.meses;
	}

	public void setMeses(Short meses) {
		this.meses = meses;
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

	public Date getFechaAplicacion() {
		return this.fechaAplicacion;
	}

	public void setFechaAplicacion(Date fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}

	public Boolean getLlamada() {
		return this.llamada;
	}

	public void setLlamada(Boolean llamada) {
		this.llamada = llamada;
	}

}