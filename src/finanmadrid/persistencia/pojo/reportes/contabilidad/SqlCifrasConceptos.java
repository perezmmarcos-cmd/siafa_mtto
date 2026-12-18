package finanmadrid.persistencia.pojo.reportes.contabilidad;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;


@SuppressWarnings("serial")
@Entity
@Immutable
public class SqlCifrasConceptos implements Serializable{
	
	private Long 	numeroContrato;		//(1) - contrato
	private Date 	fechaActivacion;	//(2) - fecha activacion
	private String 	descripcion;		//(3) - descripcion
	private 	Double	provInteres;			//	(4) - provision de interes
	private 	Double	capital;				//	(5) - capital
	private 	Double 	interes;				// 	(6) - interes
	private 	Double	iva;					// 	(7) - iva
	private		Double	c24030806;				// 	(8) - c_24030806
	private		Double 	c51420000;				// 	(9)- c_51420000

	@Id
	@Column(name="contrato")
	public Long getNumeroContrato() {
		return numeroContrato;
	}
	
	public void setNumeroContrato(Long numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	
	@Column(name="fecha_activacion")
	public Date getFechaActivacion() {
		return fechaActivacion;
	}
	
	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	
	@Column(name="estatus")
	public String getDescripcion() {
		return descripcion;
	}
	
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	} 
	
	@Column(name="prov_interes")
	public Double getProvInteres() {
		return provInteres;
	}

	public void setProvInteres(Double provInteres) {
		this.provInteres = provInteres;
	}

	@Column(name="capital")
	public Double getCapital() {
		return capital;
	}

	public void setCapital(Double capital) {
		this.capital = capital;
	}

	@Column(name="interes")
	public Double getInteres() {
		return interes;
	}

	public void setInteres(Double interes) {
		this.interes = interes;
	}

	@Column(name="IVA")
	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	@Column(name="c_24030806")
	public Double getC24030806() {
		return c24030806;
	}

	public void setC24030806(Double c24030806) {
		this.c24030806 = c24030806;
	}

	@Column(name="c_51420000")
	public Double getC51420000() {
		return c51420000;
	}

	public void setC51420000(Double c51420000) {
		this.c51420000 = c51420000;
	}
}
