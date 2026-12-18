package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.Date;

import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Operaciones;

/**
 * FmatfTCalificacionCartera entity. @author MyEclipse Persistence Tools
 */

public class FmatfTCalificacionCartera implements java.io.Serializable {

	private static final long serialVersionUID = 803549203891803600L;
	
	private FmatfTCalificacionCarteraId id;
	private CatPeriodosContables catPeriodosContables;
	private Operaciones operaciones;
	private CatUsuarios catUsuarios;
	private Double capitalValor;
	private Double interesesDevengados;
	private String calificacionCartera;
	private Double importeReserva;
	private Date fechaCreacion;
	private Long idPropietario;

	// Constructors

	/** default constructor */
	public FmatfTCalificacionCartera() {
	}

	/** minimal constructor */
	public FmatfTCalificacionCartera(FmatfTCalificacionCarteraId id,
			CatPeriodosContables catPeriodosContables, Operaciones operaciones) {
		this.id = id;
		this.catPeriodosContables = catPeriodosContables;
		this.operaciones = operaciones;
	}

	/** full constructor */
	public FmatfTCalificacionCartera(FmatfTCalificacionCarteraId id,
			CatPeriodosContables catPeriodosContables, Operaciones operaciones,
			Double capitalValor, Double interesesDevengados,
			String calificacionCartera, Double importeReserva,
			Date fechaCreacion, CatUsuarios usuario, Long idPropietario) {
		this.id = id;
		this.catPeriodosContables = catPeriodosContables;
		this.operaciones = operaciones;
		this.capitalValor = capitalValor;
		this.interesesDevengados = interesesDevengados;
		this.calificacionCartera = calificacionCartera;
		this.importeReserva = importeReserva;
		this.fechaCreacion = fechaCreacion;
		this.catUsuarios = usuario;
		this.idPropietario = idPropietario;
	}

	// Property accessors

	public FmatfTCalificacionCarteraId getId() {
		return this.id;
	}

	public void setId(FmatfTCalificacionCarteraId id) {
		this.id = id;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return this.catPeriodosContables;
	}

	public void setCatPeriodosContables(
			CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public Double getCapitalValor() {
		return this.capitalValor;
	}

	public void setCapitalValor(Double capitalValor) {
		this.capitalValor = capitalValor;
	}

	public Double getInteresesDevengados() {
		return this.interesesDevengados;
	}

	public void setInteresesDevengados(Double interesesDevengados) {
		this.interesesDevengados = interesesDevengados;
	}

	public String getCalificacionCartera() {
		return this.calificacionCartera;
	}

	public void setCalificacionCartera(String calificacionCartera) {
		this.calificacionCartera = calificacionCartera;
	}

	public Double getImporteReserva() {
		return this.importeReserva;
	}

	public void setImporteReserva(Double importeReserva) {
		this.importeReserva = importeReserva;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Long getIdPropietario() {
		return idPropietario;
	}

	public void setIdPropietario(Long idPropietario) {
		this.idPropietario = idPropietario;
	}


}