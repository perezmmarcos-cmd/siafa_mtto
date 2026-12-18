package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class ReporteValorFactura implements Serializable{
	
	private Long idOper;
	private String 	numeroContrato;			//	(1) - numero_contrato
	private String 	nombreCliente;			//	(2) - nombre_cliente
	private Double 	valorFactura;			// 	(3)	- valor_fact_vehiculo
	private String	estatus;				// 	(4)	- estatus
	private	String	propietario;			// 	(5)	- propietario 
	private	String	cartera;				// 	(6)	- cartera
	
	
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getNombreCliente() {
		return nombreCliente;
	}
	public void setNombreCliente(String nombreCliente) {
		this.nombreCliente = nombreCliente;
	}
	public Double getValorFactura() {
		return valorFactura;
	}
	public void setValorFactura(Double valorFactura) {
		this.valorFactura = valorFactura;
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
}
