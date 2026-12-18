package finanmadrid.persistencia.pojo;

import java.util.Date;



@SuppressWarnings("serial")
public class BitacoraTarifas implements java.io.Serializable {

	private Long idEvento;
	private Date fechaEvento;
	private String usuario;
	private Long cveTarifa;
	private Date fechaInicioVigencia;
	private Date fechaFinVigencia;
	private Long idTipoPersonaTarifa;
	private Long idTipoAutoTarifa;
	private Long idVariante;
	private Long antiguedad;
	private String status;
	public Long getIdEvento() {
		return idEvento;
	}
	public void setIdEvento(Long idEvento) {
		this.idEvento = idEvento;
	}
	public Date getFechaEvento() {
		return fechaEvento;
	}
	public void setFechaEvento(Date fechaEvento) {
		this.fechaEvento = fechaEvento;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public Long getCveTarifa() {
		return cveTarifa;
	}
	public void setCveTarifa(Long cveTarifa) {
		this.cveTarifa = cveTarifa;
	}
	public Date getFechaInicioVigencia() {
		return fechaInicioVigencia;
	}
	public void setFechaInicioVigencia(Date fechaInicioVigencia) {
		this.fechaInicioVigencia = fechaInicioVigencia;
	}
	public Date getFechaFinVigencia() {
		return fechaFinVigencia;
	}
	public void setFechaFinVigencia(Date fechaFinVigencia) {
		this.fechaFinVigencia = fechaFinVigencia;
	}
	public Long getIdTipoPersonaTarifa() {
		return idTipoPersonaTarifa;
	}
	public void setIdTipoPersonaTarifa(Long idTipoPersonaTarifa) {
		this.idTipoPersonaTarifa = idTipoPersonaTarifa;
	}
	public Long getIdTipoAutoTarifa() {
		return idTipoAutoTarifa;
	}
	public void setIdTipoAutoTarifa(Long idTipoAutoTarifa) {
		this.idTipoAutoTarifa = idTipoAutoTarifa;
	}
	public Long getIdVariante() {
		return idVariante;
	}
	public void setIdVariante(Long idVariante) {
		this.idVariante = idVariante;
	}
	public Long getAntiguedad() {
		return antiguedad;
	}
	public void setAntiguedad(Long antiguedad) {
		this.antiguedad = antiguedad;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}


}