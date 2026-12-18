package finanmadrid.beans.catalogos;

import java.util.Date;

public class ControlDesbloqueoSesionesBean {

	private Long   idBitacoraLogeoBean;
	private String usuarioBean;
	private Long   idUsuarioBean;
	private String nombreCompletoBean;

	private String descripcionBean;
	private Long idTipoSesion;
	private Long controlSesiones;
	private Date fechaUltimaSesion;

	
	public Long getIdBitacoraLogeoBean() {
		return idBitacoraLogeoBean;
	}
	public void setIdBitacoraLogeoBean(Long idBitacoraLogeoBean) {
		this.idBitacoraLogeoBean = idBitacoraLogeoBean;
	}
	public String getUsuarioBean() {
		return usuarioBean;
	}
	public void setUsuarioBean(String usuarioBean) {
		this.usuarioBean = usuarioBean;
	}
	public Long getIdUsuarioBean() {
		return idUsuarioBean;
	}
	public void setIdUsuarioBean(Long idUsuarioBean) {
		this.idUsuarioBean = idUsuarioBean;
	}
	public String getNombreCompletoBean() {
		return nombreCompletoBean;
	}
	public void setNombreCompletoBean(String nombreCompletoBean) {
		this.nombreCompletoBean = nombreCompletoBean;
	}
	public String getDescripcionBean() {
		return descripcionBean;
	}
	public void setDescripcionBean(String descripcionBean) {
		this.descripcionBean = descripcionBean;
	}
	public Long getIdTipoSesion() {
		return idTipoSesion;
	}
	public void setIdTipoSesion(Long idTipoSesion) {
		this.idTipoSesion = idTipoSesion;
	}
	public Long getControlSesiones() {
		return controlSesiones;
	}
	public void setControlSesiones(Long controlSesiones) {
		this.controlSesiones = controlSesiones;
	}
	public Date getFechaUltimaSesion() {
		return fechaUltimaSesion;
	}
	public void setFechaUltimaSesion(Date fechaUltimaSesion) {
		this.fechaUltimaSesion = fechaUltimaSesion;
	}
	
	
}
