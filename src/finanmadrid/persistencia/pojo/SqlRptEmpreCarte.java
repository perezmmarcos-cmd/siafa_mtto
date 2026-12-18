package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlRptEmpreCarte implements Serializable {
	private static final long serialVersionUID = 1L;
	private String cartera;
	private Double importe;
	private Double cobrado;
	private Double demoras;
	private Double diferencia;
	private Double porcentaje;
	
	public String getCartera() {
		if(cartera== null){
			return "";
		}
		return cartera;
	}
	public void setCartera(String cartera) {
		this.cartera = cartera;
	}
	public Double getImporte() {
		return importe;
	}
	public void setImporte(Double importe) {
		this.importe = importe;
	}
	public Double getCobrado() {
		return cobrado;
	}
	public void setCobrado(Double cobrado) {
		this.cobrado = cobrado;
	}
	public Double getDemoras() {
		return demoras;
	}
	public void setDemoras(Double demoras) {
		this.demoras = demoras;
	}
	public Double getDiferencia() {
		return diferencia;
	}
	public void setDiferencia(Double diferencia) {
		this.diferencia = diferencia;
	}
	public Double getPorcentaje() {
		return porcentaje;
	}
	public void setPorcentaje(Double porcentaje) {
		this.porcentaje = porcentaje;
	}
	
}
