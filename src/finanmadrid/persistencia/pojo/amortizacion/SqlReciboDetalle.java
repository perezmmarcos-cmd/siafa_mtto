package finanmadrid.persistencia.pojo.amortizacion;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlReciboDetalle implements Serializable {

	private static final long serialVersionUID = -7087015451933655186L;
	
	private Long idOper;
	private Long numeroRecibo;
	private Long idAccesorio;

	private Date fechaInicio;
	private Date fechaFin;	
		
	private Double insoluto;
	
	private Double capital;
	private Double interes;
	private Double iva;
	
	private Double mensualidad;
	
	public SqlReciboDetalle() {
		super();
	}
	
	public SqlReciboDetalle(Long idOper, Long numeroRecibo, Long idAccesorio) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idAccesorio = idAccesorio;
	}

	public SqlReciboDetalle(Long idOper, Long numeroRecibo, Long idAccesorio, Date fechaInicio, Date fechaFin, Double insoluto, Double capital, Double interes, Double iva, Double mensualidad) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idAccesorio = idAccesorio;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.insoluto = insoluto;
		this.capital = capital;
		this.interes = interes;
		this.iva = iva;
		this.mensualidad = mensualidad;
	}

	

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}

	public Long getIdAccesorio() {
		return idAccesorio;
	}

	public void setIdAccesorio(Long idAccesorio) {
		this.idAccesorio = idAccesorio;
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

	public Double getInsoluto() {
		return insoluto;
	}

	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}

	public Double getCapital() {
		return capital;
	}

	public void setCapital(Double capital) {
		this.capital = capital;
	}

	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Double getMensualidad() {
		return mensualidad;
	}

	public void setMensualidad(Double mensualidad) {
		this.mensualidad = mensualidad;
	}

	public boolean equals(Object other) {
		if ((this == other))
			return true;
		if ((other == null))
			return false;
		if (!(other instanceof SqlReciboDetalle))
			return false;
		SqlReciboDetalle castOther = (SqlReciboDetalle) other;

		return ((this.getIdOper() == castOther.getIdOper()) || (this.getIdOper() != null && castOther.getIdOper() != null && this.getIdOper().equals(castOther.getIdOper())))
				&& ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this.getNumeroRecibo() != null && castOther.getNumeroRecibo() != null && this.getNumeroRecibo().equals(
						castOther.getNumeroRecibo())))
				&& ((this.getIdAccesorio() == castOther.getIdAccesorio()) || (this.getIdAccesorio() != null && castOther.getIdAccesorio() != null && this.getIdAccesorio().equals(castOther.getIdAccesorio())));
	}

	public int hashCode() {
		int result = 17;

		result = 37 * result + (getIdOper() == null ? 0 : this.getIdOper().hashCode());
		result = 37 * result + (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo().hashCode());
		result = 37 * result + (getIdAccesorio() == null ? 0 : this.getIdAccesorio().hashCode());
		return result;
	}	
}
