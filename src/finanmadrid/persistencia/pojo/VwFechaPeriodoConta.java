package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * VwFechaPeriodoConta entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwFechaPeriodoConta implements java.io.Serializable {

	// Fields

	private Long idPeriodo;
	private String periodo;
	private String abierto;
	private Date fechaInicio;
	private Date fechaFin;

	// Constructors

	/** default constructor */
	public VwFechaPeriodoConta() {
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

	public String getAbierto() {
		return abierto;
	}

	public void setAbierto(String abierto) {
		this.abierto = abierto;
	}

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

	public Date getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(Date fechaFin) {
		this.fechaFin = fechaFin;
	}

	public VwFechaPeriodoConta(Long idPeriodo, String periodo, String abierto,
			Date fechaInicio, Date fechaFin) {
		super();
		this.idPeriodo = idPeriodo;
		this.periodo = periodo;
		this.abierto = abierto;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}

	

}