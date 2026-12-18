package finanmadrid.persistencia.pojo.reportes.eprc;

import java.util.Date;

import finanmadrid.persistencia.pojo.CatPeriodosContables;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.Operaciones;


/**
 * FmatfTCalificaBuro entity. @author MyEclipse Persistence Tools
 */

public class FmatfTMontoexgPagosrealz  implements java.io.Serializable {


	private static final long serialVersionUID = 1816682093403036081L;

	private FmatfTMontoexgPagosrealzId id;
	private Operaciones operaciones;
	private CatPeriodosContables catPeriodosContables;
	private Double montoExigibleCapital;
	private Double montoExigibleInteres;
	private Double montoExigibleComisiones;
	private Double montoExigibleIva;
	private Double montoExigibleComisionesfp;
	private Double pagoRealizadoCapital;
	private Double pagoRealizadoInteres;
	private Double pagoRealizadoComisiones;
	private Double pagoRealizadoIva;
	private Double pagoRealizadoComisionesfp;
	private CatUsuarios catUsuarios;
	private Date fechaCreacion;
	
	
    // Constructors

	public FmatfTMontoexgPagosrealz() {
		super();
	}
	
	public FmatfTMontoexgPagosrealz(FmatfTMontoexgPagosrealzId id) {
		super();
		this.id = id;
	}

	public FmatfTMontoexgPagosrealz(FmatfTMontoexgPagosrealzId id,
			Operaciones operaciones, CatPeriodosContables catPeriodosContables,
			CatUsuarios catUsuarios, Date fechaCreacion) {
		super();
		this.id = id;
		this.operaciones = operaciones;
		this.catPeriodosContables = catPeriodosContables;
		this.catUsuarios = catUsuarios;
		this.fechaCreacion = fechaCreacion;
	}

	public FmatfTMontoexgPagosrealz(FmatfTMontoexgPagosrealzId id,
			Operaciones operaciones, CatPeriodosContables catPeriodosContables,
			Double montoExigibleCapital, Double montoExigibleInteres,
			Double montoExigibleComisiones, Double montoExigibleIva,
			Double montoExigibleComisionesfp, Double pagoRealizadoCapital,
			Double pagoRealizadoInteres, Double pagoRealizadoComisiones,
			Double pagoRealizadoIva, Double pagoRealizadoComisionesfp,
			CatUsuarios catUsuarios, Date fechaCreacion) {
		super();
		this.id = id;
		this.operaciones = operaciones;
		this.catPeriodosContables = catPeriodosContables;
		this.montoExigibleCapital = montoExigibleCapital;
		this.montoExigibleInteres = montoExigibleInteres;
		this.montoExigibleComisiones = montoExigibleComisiones;
		this.montoExigibleIva = montoExigibleIva;
		this.montoExigibleComisionesfp = montoExigibleComisionesfp;
		this.pagoRealizadoCapital = pagoRealizadoCapital;
		this.pagoRealizadoInteres = pagoRealizadoInteres;
		this.pagoRealizadoComisiones = pagoRealizadoComisiones;
		this.pagoRealizadoIva = pagoRealizadoIva;
		this.pagoRealizadoComisionesfp = pagoRealizadoComisionesfp;
		this.catUsuarios = catUsuarios;
		this.fechaCreacion = fechaCreacion;
	}

	public FmatfTMontoexgPagosrealzId getId() {
		return id;
	}

	public void setId(FmatfTMontoexgPagosrealzId id) {
		this.id = id;
	}

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public CatPeriodosContables getCatPeriodosContables() {
		return catPeriodosContables;
	}

	public void setCatPeriodosContables(CatPeriodosContables catPeriodosContables) {
		this.catPeriodosContables = catPeriodosContables;
	}

	public Double getMontoExigibleCapital() {
		return montoExigibleCapital;
	}

	public void setMontoExigibleCapital(Double montoExigibleCapital) {
		this.montoExigibleCapital = montoExigibleCapital;
	}

	public Double getMontoExigibleInteres() {
		return montoExigibleInteres;
	}

	public void setMontoExigibleInteres(Double montoExigibleInteres) {
		this.montoExigibleInteres = montoExigibleInteres;
	}

	public Double getMontoExigibleComisiones() {
		return montoExigibleComisiones;
	}

	public void setMontoExigibleComisiones(Double montoExigibleComisiones) {
		this.montoExigibleComisiones = montoExigibleComisiones;
	}

	public Double getMontoExigibleIva() {
		return montoExigibleIva;
	}

	public void setMontoExigibleIva(Double montoExigibleIva) {
		this.montoExigibleIva = montoExigibleIva;
	}

	public Double getMontoExigibleComisionesfp() {
		return montoExigibleComisionesfp;
	}

	public void setMontoExigibleComisionesfp(Double montoExigibleComisionesfp) {
		this.montoExigibleComisionesfp = montoExigibleComisionesfp;
	}

	public Double getPagoRealizadoCapital() {
		return pagoRealizadoCapital;
	}

	public void setPagoRealizadoCapital(Double pagoRealizadoCapital) {
		this.pagoRealizadoCapital = pagoRealizadoCapital;
	}

	public Double getPagoRealizadoInteres() {
		return pagoRealizadoInteres;
	}

	public void setPagoRealizadoInteres(Double pagoRealizadoInteres) {
		this.pagoRealizadoInteres = pagoRealizadoInteres;
	}

	public Double getPagoRealizadoComisiones() {
		return pagoRealizadoComisiones;
	}

	public void setPagoRealizadoComisiones(Double pagoRealizadoComisiones) {
		this.pagoRealizadoComisiones = pagoRealizadoComisiones;
	}

	public Double getPagoRealizadoIva() {
		return pagoRealizadoIva;
	}

	public void setPagoRealizadoIva(Double pagoRealizadoIva) {
		this.pagoRealizadoIva = pagoRealizadoIva;
	}

	public Double getPagoRealizadoComisionesfp() {
		return pagoRealizadoComisionesfp;
	}

	public void setPagoRealizadoComisionesfp(Double pagoRealizadoComisionesfp) {
		this.pagoRealizadoComisionesfp = pagoRealizadoComisionesfp;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

}