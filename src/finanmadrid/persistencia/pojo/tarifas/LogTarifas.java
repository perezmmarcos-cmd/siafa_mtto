package finanmadrid.persistencia.pojo.tarifas;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;


public class LogTarifas implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	private String idEvento;
	private Long cveTarifa;
	private String Descripcion;
	private Date fechaFinAut;
	private Date fechaInicioAut;
	private String tipoPersona;
	private String tipoAuto;
	private String plazo;
	private String antiguedad;
	private String status;
	
	
	private List<CondicionesTarifa> lstCondicionesLog = new ArrayList<CondicionesTarifa>();
	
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
	public String getDescripcion() {
		return Descripcion;
	}
	public void setDescripcion(String descripcion) {
		Descripcion = descripcion;
	}
	public String getTipoPersona() {
		return tipoPersona;
	}
	public void setTipoPersona(String tipoPersona) {
		this.tipoPersona = tipoPersona;
	}
	public String getTipoAuto() {
		return tipoAuto;
	}
	public void setTipoAuto(String tipoAuto) {
		this.tipoAuto = tipoAuto;
	}
	public String getPlazo() {
		return plazo;
	}
	public void setPlazo(String plazo) {
		this.plazo = plazo;
	}
	public String getAntiguedad() {
		return antiguedad;
	}
	public void setAntiguedad(String antiguedad) {
		this.antiguedad = antiguedad;
	}
	public List<CondicionesTarifa> getLstCondicionesLog() {
		return lstCondicionesLog;
	}
	public void setLstCondicionesLog(List<CondicionesTarifa> lstCondicionesLog) {
		this.lstCondicionesLog = lstCondicionesLog;
	}
	public String getIdEvento() {
		return idEvento;
	}
	public void setIdEvento(String idEvento) {
		this.idEvento = idEvento;
	}


}