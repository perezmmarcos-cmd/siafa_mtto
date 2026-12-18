package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class SqlRecibo implements Serializable {

	private static final long serialVersionUID = -6637220175158695999L;
	
	private Long idOper;
	private Long numeroRecibo;

	private Date fechaInicio;
	private Date fechaFin;	
		
	private Double insoluto;
	
	private Double capital;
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
	
}
