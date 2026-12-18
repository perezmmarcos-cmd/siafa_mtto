package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTBitacoraLlamadasSix implements Serializable{

	private String 		numeroContrato;
	private Long 		idUsuario;
	private Long 		idLlamada;
	private Date 		fechaRegistro;
	private Integer 	idEstatusSeguimiento;
	private Date 		fechaEnvioSixbell;
	private Integer		errorSixbell;
	private String 		descripcionErrorSixbell;
	private Integer		idActividadCobranza;
	private String 		campania;
	
	
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public Long getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}
	public Long getIdLlamada() {
		return idLlamada;
	}
	public void setIdLlamada(Long idLlamada) {
		this.idLlamada = idLlamada;
	}
	public Date getFechaRegistro() {
		return fechaRegistro;
	}
	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
	public Integer getIdEstatusSeguimiento() {
		return idEstatusSeguimiento;
	}
	public void setIdEstatusSeguimiento(Integer idEstatusSeguimiento) {
		this.idEstatusSeguimiento = idEstatusSeguimiento;
	}
	public Date getFechaEnvioSixbell() {
		return fechaEnvioSixbell;
	}
	public void setFechaEnvioSixbell(Date fechaEnvioSixbell) {
		this.fechaEnvioSixbell = fechaEnvioSixbell;
	}
	public Integer getErrorSixbell() {
		return errorSixbell;
	}
	public void setErrorSixbell(Integer errorSixbell) {
		this.errorSixbell = errorSixbell;
	}
	public String getDescripcionErrorSixbell() {
		return descripcionErrorSixbell;
	}
	public void setDescripcionErrorSixbell(String descripcionErrorSixbell) {
		this.descripcionErrorSixbell = descripcionErrorSixbell;
	}
	public Integer getIdActividadCobranza() {
		return idActividadCobranza;
	}
	public void setIdActividadCobranza(Integer idActividadCobranza) {
		this.idActividadCobranza = idActividadCobranza;
	}
	public String getCampania() {
		return campania;
	}
	public void setCampania(String campania) {
		this.campania = campania;
	}
	@Override
	public String toString() {
		return "FmatfTBitacoraLlamadasSix [numeroContrato=" + numeroContrato
				+ ", idUsuario=" + idUsuario + ", idLlamada=" + idLlamada
				+ ", fechaRegistro=" + fechaRegistro
				+ ", idEstatusSeguimiento=" + idEstatusSeguimiento
				+ ", fechaEnvioSixbell=" + fechaEnvioSixbell
				+ ", errorSixbell=" + errorSixbell
				+ ", descripcionErrorSixbell=" + descripcionErrorSixbell
				+ ", idActividadCobranza=" + idActividadCobranza
				+ ", campania=" + campania + "]";
	}
	
	
	
}
