package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

public class SqlDatosCancelaPropietario extends SqlDatosInscripcion implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private String idGarantia;
	private Date fechaInicio,
				 vencimientoActual,
				 vencimientoOriginacion;
	private Integer cveStatus,
					plazoRestante,
					plazoActual;
	public String getIdGarantia() {
		return idGarantia;
	}
	public void setIdGarantia(String idGarantia) {
		this.idGarantia = idGarantia;
	}
	public Date getFechaInicio() {
		return fechaInicio;
	}
	public void setFechaInicio(Date fechaInicio) {
		this.fechaInicio = fechaInicio;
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
	public Integer getPlazoRestante() {
		return plazoRestante;
	}
	public void setPlazoRestante(Integer plazoRestante) {
		this.plazoRestante = plazoRestante;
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
	
	
}
