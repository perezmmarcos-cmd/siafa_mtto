package finanmadrid.persistencia.pojo.reportes;

import java.util.Date;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class RptNuevosSeminuevos {
	
	private Long contrato;
	private Date fechaActivacion;
	private String cartera;
	private String modelo;
	
	public RptNuevosSeminuevos() {
		super();
	}

	public RptNuevosSeminuevos(Long contrato, Date fechaActivacion, String cartera, String modelo) {
		super();
		this.contrato = contrato;
		this.fechaActivacion = fechaActivacion;
		this.cartera = cartera;
		this.modelo = modelo;
	}

	public Long getContrato() {
		return contrato;
	}

	public void setContrato(Long contrato) {
		this.contrato = contrato;
	}

	public Date getFechaActivacion() {
		return fechaActivacion;
	}

	public void setFechaActivacion(Date fechaActivacion) {
		this.fechaActivacion = fechaActivacion;
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

}
