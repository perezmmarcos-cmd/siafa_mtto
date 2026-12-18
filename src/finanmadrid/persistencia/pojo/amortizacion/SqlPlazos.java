package finanmadrid.persistencia.pojo.amortizacion;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlPlazos implements Serializable {

	private static final long serialVersionUID = 1167809502947239007L;
	
	private Long idOper;
	private Date fechaInicio;
	private Date primerExigible;
	private Date ultimoExigible;
	private Long plazoActual;
	private Long plazoRemanente;
	
	public SqlPlazos() {
		super();
	}

	public SqlPlazos(Long idOper) {
		super();
		this.idOper = idOper;
	}

	public SqlPlazos(Long idOper, Date fechaInicio, Date primerExigible, Date ultimoExigible, Long plazoActual, Long plazoRemanente) {
		super();
		this.idOper = idOper;
		this.fechaInicio = fechaInicio;
		this.primerExigible = primerExigible;
		this.ultimoExigible = ultimoExigible;
		this.plazoActual = plazoActual;
		this.plazoRemanente = plazoRemanente;
	}
	
	public SqlPlazos(Long idOper, Date fechaInicio, Date primerExigible, Date ultimoExigible, Integer plazoActual, Integer plazoRemanente) {
		super();
		this.idOper = idOper;
		this.fechaInicio = fechaInicio;
		this.primerExigible = primerExigible;
		this.ultimoExigible = ultimoExigible;
		this.plazoActual = plazoActual.longValue();
		this.plazoRemanente = plazoRemanente.longValue();
	}
	
	public SqlPlazos(Long idOper, Date fechaInicio, Date primerExigible, Date ultimoExigible, Float plazoActual, Float plazoRemanente) {
		super();
		this.idOper = idOper;
		this.fechaInicio = fechaInicio;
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

	public Date getFechaInicio() {
		return fechaInicio;
	}

	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
	}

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

	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	
	public boolean equals(Object other) {
		if ((this == other)) 
			return true;
		if ((other == null))
			return false;
		SqlRecibo castOther = (SqlRecibo) other;
		return (this.getIdOper() == castOther.getIdOper()) || (this
						.getIdOper() != null
						&& castOther.getIdOper() != null && this
						.getIdOper().equals(castOther.getIdOper()));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		return result;
	}
}
