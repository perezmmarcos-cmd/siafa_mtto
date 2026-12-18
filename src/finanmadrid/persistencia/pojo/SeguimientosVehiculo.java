package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * SeguimientosVehiculo entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class SeguimientosVehiculo implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Date fechaSeguimiento;
	private RelDetalleCartera relDetalleCartera;
	private Long idStatusRetirado;
	private Double montoVenta;
	private Long idProsOper;
	private Long idStatusDefinitivo;
	private Date fechaVenta;

	private Operaciones operaciones;

	// Constructors

	/** default constructor */
	public SeguimientosVehiculo() {
	}

	/** minimal constructor */
	public SeguimientosVehiculo(Long idOper, Operaciones operaciones) {
		this.idOper = idOper;
		this.operaciones = operaciones;
	}

	/** full constructor */
	public SeguimientosVehiculo(Long idOper,
			RelDetalleCartera relDetalleCartera, Operaciones operaciones,
			Date fechaSeguimiento) {
		this.idOper = idOper;
		this.relDetalleCartera = relDetalleCartera;
		this.operaciones = operaciones;
		this.fechaSeguimiento = fechaSeguimiento;
	}

	// Property accessors
	
	
	

	public Long getIdOper() {
		return this.idOper;
	}

	public Date getFechaVenta() {
		return fechaVenta;
	}

	public void setFechaVenta(Date fechaVenta) {
		this.fechaVenta = fechaVenta;
	}

	public Long getIdStatusDefinitivo() {
		return idStatusDefinitivo;
	}

	public void setIdStatusDefinitivo(Long idStatusDefinitivo) {
		this.idStatusDefinitivo = idStatusDefinitivo;
	}

	public Double getMontoVenta() {
		return montoVenta;
	}

	public void setMontoVenta(Double montoVenta) {
		this.montoVenta = montoVenta;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	

	public Long getIdStatusRetirado() {
		return idStatusRetirado;
	}

	public void setIdStatusRetirado(Long idStatusRetirado) {
		this.idStatusRetirado = idStatusRetirado;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public RelDetalleCartera getRelDetalleCartera() {
		return this.relDetalleCartera;
	}

	public void setRelDetalleCartera(RelDetalleCartera relDetalleCartera) {
		this.relDetalleCartera = relDetalleCartera;
	}

	public Operaciones getOperaciones() {
		return this.operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

	public Date getFechaSeguimiento() {
		return this.fechaSeguimiento;
	}

	public void setFechaSeguimiento(Date fechaSeguimiento) {
		this.fechaSeguimiento = fechaSeguimiento;
	}

}