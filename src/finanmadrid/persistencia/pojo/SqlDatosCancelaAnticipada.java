package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlDatosCancelaAnticipada implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String idGarantia; 
	private String claveRastreo;
	private Integer cveStatus;
	private Integer plazoOriginacion;
	private Integer plazoActual;
	
	private Date fechaAplicacion,
				 vencimientoActual,
				 vencimientoOriginacion;
	
	public String getIdGarantia() {
		return idGarantia;
	}
	public void setIdGarantia(String idGarantia) {
		this.idGarantia = idGarantia;
	}
	
	public Date getVencimientoActual() {
		return vencimientoActual;
	}
	public void setVencimientoActual(Date vencimientoActual) {
		this.vencimientoActual = vencimientoActual;
	}
	public Date getVencimientoOriginacion() {
		return vencimientoOriginacion;
	}
	public void setVencimientoOriginacion(Date vencimientoOriginacion) {
		this.vencimientoOriginacion = vencimientoOriginacion;
	}
	public Integer getCveStatus() {
		return cveStatus;
	}
	public void setCveStatus(Integer cveStatus) {
		this.cveStatus = cveStatus;
	}
	public Integer getPlazoActual() {
		return plazoActual;
	}
	public void setPlazoActual(Integer plazoActual) {
		this.plazoActual = plazoActual;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}
	public String getClaveRastreo() {
		return claveRastreo;
	}
	public void setClaveRastreo(String claveRastreo) {
		this.claveRastreo = claveRastreo;
	}
	public Integer getPlazoOriginacion() {
		return plazoOriginacion;
	}
	public void setPlazoOriginacion(Integer plazoOriginacion) {
		this.plazoOriginacion = plazoOriginacion;
	}
	public Date getFechaAplicacion() {
		return fechaAplicacion;
	}
	public void setFechaAplicacion(Date fechaAplicacion) {
		this.fechaAplicacion = fechaAplicacion;
	}
	
	
}
