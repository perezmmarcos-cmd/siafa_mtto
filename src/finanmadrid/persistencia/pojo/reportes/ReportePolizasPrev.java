package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@SuppressWarnings("serial")
@Entity
@Immutable
public class ReportePolizasPrev implements Serializable{
	
	private String id;
	private String 	periodo;
	private String 	proceso;
	private String 	cuenta;
	private String 	descripcion;
	private String 	cargo;
	private String 	abono;
	private String 	cartera;
	private String 	etapa;
	
	
	@Id
	@Column(name="ID")
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	@Column(name="PERIODO")
	public String getPeriodo() {
		return periodo;
	}
	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}
	
	@Column(name="proceso")
	public String getProceso() {
		return proceso;
	}
	public void setProceso(String proceso) {
		this.proceso = proceso;
	}
	
	@Column(name="cuenta")
	public String getCuenta() {
		return cuenta;
	}
	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}
	
	@Column(name="descripcion")
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	@Column(name="cargo")
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	
	@Column(name="abono")
	public String getAbono() {
		return abono;
	}
	public void setAbono(String abono) {
		this.abono = abono;
	}
		
	@Column(name="cartera")
	public String getCartera() {
		return cartera;
	}
	public void setCartera(String cartera) {
		this.cartera = cartera;
	}
	
	@Column(name="etapa")
	public String getEtapa() {
		return etapa;
	}
	public void setEtapa(String etapa) {
		this.etapa = etapa;
	}
	@Override
	public String toString() {
		return cuenta + "," + descripcion + "," + cargo + "," + abono + "," + this.proceso+ "," + this.cartera+ "," + this.etapa;
	}
	
		
}
