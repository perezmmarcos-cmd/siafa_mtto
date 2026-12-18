package finanmadrid.persistencia.pojo.amortizacion;

import java.io.Serializable;
import java.util.Date;

import finanmadrid.persistencia.pojo.AmortizacionesId;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlRecibo implements Serializable, Comparable<SqlRecibo> {

	private static final long serialVersionUID = -6637220175158695999L;
	
	private Long idOper;
	private Long numeroRecibo;

	private Date fechaInicio;
	private Date fechaFin;	
		
	private Double insoluto;
	
	private Double capital;
	private Double extraordinario;
	private Double interes;
	private Double iva;
	
	private Double mensualidad;
	
	public SqlRecibo() {
		super();
	}

	public SqlRecibo(Long idOper, Long numeroRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	public SqlRecibo(Long idOper, Long numeroRecibo, Date fechaInicio, Date fechaFin, Double insoluto, Double capital, Double interes, Double iva, Double mensualidad) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.insoluto = insoluto;
		this.capital = capital;
		this.interes = interes;
		this.iva = iva;
		this.mensualidad = mensualidad;
	}
	
	public SqlRecibo(Long idOper, Long numeroRecibo, Date fechaInicio, Date fechaFin, Double insoluto, Double capital, Double extraordinario, Double interes, Double iva, Double mensualidad) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.insoluto = insoluto;
		this.capital = capital;
		this.extraordinario = extraordinario;
		this.interes = interes;
		this.iva = iva;
		this.mensualidad = mensualidad;
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Comparable#compareTo(java.lang.Object)
	 */
	@Override
	public int compareTo(SqlRecibo o) {
		int result;
		
		if (this.getIdOper() > o.getIdOper()) {
			result = 1;	
		} else if (this.getIdOper() < o.getIdOper()){
			result = -1;	
		} else { 
			if (this.getNumeroRecibo() > o.getNumeroRecibo()) {
				result = 1;		
			} else if (this.getNumeroRecibo() < o.getNumeroRecibo()){
				result = -1;	
			} else {
				result = 0;
			}
		}
			
		return result;
	}	
	
	
	public static long getSerialversionuid() {
		return serialVersionUID;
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

	public Double getExtraordinario() {
		return extraordinario;
	}

	public void setExtraordinario(Double extraordinario) {
		this.extraordinario = extraordinario;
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
		if (!(other instanceof AmortizacionesId))
			return false;
		SqlRecibo castOther = (SqlRecibo) other;

		return ((this.getNumeroRecibo() == castOther.getNumeroRecibo()) || (this
				.getNumeroRecibo() != null
				&& castOther.getNumeroRecibo() != null && this
				.getNumeroRecibo().equals(castOther.getNumeroRecibo())))
				&& ((this.getIdOper() == castOther.getIdOper()) || (this
						.getIdOper() != null
						&& castOther.getIdOper() != null && this
						.getIdOper().equals(castOther.getIdOper())));
	}

	public int hashCode() {
		int result = 17;

		result = 37
				* result
				+ (getNumeroRecibo() == null ? 0 : this.getNumeroRecibo()
						.hashCode())
				+ (getIdOper() == null ? 0 : this.getIdOper()
						.hashCode());
		return result;
	}

	
}
