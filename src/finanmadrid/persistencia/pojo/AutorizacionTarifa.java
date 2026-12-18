package finanmadrid.persistencia.pojo;

import java.util.Date;



@SuppressWarnings("serial")
public class AutorizacionTarifa implements java.io.Serializable {

	
	private Long cveTarifa;
	private Date fechaFinAut;
	private Date fechaInicioAut;
	private String status;
	
	public Long getCveTarifa() {
		return cveTarifa;
	}
	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}
	public Date getFechaFinAut() {
		return fechaFinAut;
	}
	public void setFechaFinAut(Date fechaFinAut) {
		this.fechaFinAut = fechaFinAut;
	}
	public Date getFechaInicioAut() {
		return fechaInicioAut;
	}
	public void setFechaInicioAut(Date fechaInicioAut) {
		this.fechaInicioAut = fechaInicioAut;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}


}