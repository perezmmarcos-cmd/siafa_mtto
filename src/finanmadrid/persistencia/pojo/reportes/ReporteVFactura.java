package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class ReporteVFactura implements Serializable{
	
	private Long idOper;
	private String numeroContrato;			
	private Date fechaActivacion;
	private String nombreCliente;					
	private	String estatus;				
	private	String propietario;			
	private	String cartera;				
	private Double valorFactVehiculo;
	private Double localizador;
	private Double garantiaExtendida;
	private Double accesorios;
	
	
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public void setLocalizador(Double localizador) {
		this.localizador = localizador;
	}
	public void setGarantiaExtendida(Double garantiaExtendida) {
		this.garantiaExtendida = garantiaExtendida;
	}
	public void setAccesorios(Double accesorios) {
		this.accesorios = accesorios;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Date getFechaActivacion() {
		return fechaActivacion;
	}
	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public Double getValorFactVehiculo() {
		return valorFactVehiculo;
	}
	public void setValorFactVehiculo(Double valorFactVehiculo) {
		this.valorFactVehiculo = valorFactVehiculo;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public String getPropietario() {
		return propietario;
	}
	public void setPropietario(String propietario) {
		this.propietario = propietario;
	}
	public String getCartera() {
		return cartera;
	}
	public void setCartera(String cartera) {
		this.cartera = cartera;
	}
	public Long getIdOper() {
		return idOper;
	}
	public Double getLocalizador() {
		return localizador;
	}
	public Double getGarantiaExtendida() {
		return garantiaExtendida;
	}
	public Double getAccesorios() {
		return accesorios;
	}
	
}
