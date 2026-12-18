package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlDatosTablaAmortizacion implements Serializable {

	private static final long serialVersionUID = -472870921235042302L;

	
	private Long idOper;
//	private Date fechaInicio;
	private Date primerExigible;
	private Date ultimoExigible;	
	private Long plazoActual;
	private Long plazoRemanente;
	
	
	public SqlDatosTablaAmortizacion() {
		super();
	}

	public SqlDatosTablaAmortizacion(Long idOper, Date primerExigible, Date ultimoExigible, Number plazoActual, Number plazoRemanente) {
		super();
		this.idOper = idOper;
//		this.fechaInicio = fechaInicio;
		this.primerExigible = primerExigible;
		this.ultimoExigible = ultimoExigible;
		this.plazoActual = plazoActual.longValue();
		this.plazoRemanente = plazoRemanente.longValue();
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

//	public Date getFechaInicio() {
//		return fechaInicio;
//	}
//
//	public void setFechaInicio(Date fechaInicio) {
//		this.fechaInicio = fechaInicio;
//	}

	public Date getPrimerExigible() {
		return primerExigible;
	}

	public void setPrimerExigible(Date primerExigible) {
		this.primerExigible = primerExigible;
	}

	public Date getUltimoExigible() {
		return ultimoExigible;
	}

	public void setUltimoExigible(Date ultimoExigible) {
		this.ultimoExigible = ultimoExigible;
	}

	public Long getPlazoActual() {
		return plazoActual;
	}

	public void setPlazoActual(Long plazoActual) {
		this.plazoActual = plazoActual;
	}

	public Long getPlazoRemanente() {
		return plazoRemanente;
	}

	public void setPlazoRemanente(Long plazoRemanente) {
		this.plazoRemanente = plazoRemanente;
	}

	
}
