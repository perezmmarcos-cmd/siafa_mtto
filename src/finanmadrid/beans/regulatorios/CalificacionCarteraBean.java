package finanmadrid.beans.regulatorios;

import java.io.Serializable;
import java.util.Date;

public class CalificacionCarteraBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 3168577066327073736L;
	
	private Long	idPeriodo;
	private Long 	idOper;
	private Long 	idUsuario;
	private Double 	capitalValor;
	private Double 	interesesDevengados;
	private String 	calificacionCartera;
	private Double 	importeReserva;
	private Date 	fechaCreacion;
	
	public CalificacionCarteraBean() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CalificacionCarteraBean(Long idPeriodo, Long idOper, Long idUsuario,
			Double capitalValor, Double interesesDevengados,
			String calificacionCartera, Double importeReserva,
			Date fechaCreacion) {
		super();
		this.idPeriodo = idPeriodo;
		this.idOper = idOper;
		this.idUsuario = idUsuario;
		this.capitalValor = capitalValor;
		this.interesesDevengados = interesesDevengados;
		this.calificacionCartera = calificacionCartera;
		this.importeReserva = importeReserva;
		this.fechaCreacion = fechaCreacion;
	}

	public Long getIdPeriodo() {
		return idPeriodo;
	}

	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Double getCapitalValor() {
		return capitalValor;
	}

	public void setCapitalValor(Double capitalValor) {
		this.capitalValor = capitalValor;
	}

	public Double getInteresesDevengados() {
		return interesesDevengados;
	}

	public void setInteresesDevengados(Double interesesDevengados) {
		this.interesesDevengados = interesesDevengados;
	}

	public String getCalificacionCartera() {
		return calificacionCartera;
	}

	public void setCalificacionCartera(String calificacionCartera) {
		this.calificacionCartera = calificacionCartera;
	}

	public Double getImporteReserva() {
		return importeReserva;
	}

	public void setImporteReserva(Double importeReserva) {
		this.importeReserva = importeReserva;
	}

	public Date getFechaCreacion() {
		return fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	
		
}

