package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlControlDesbloqueoSesiones implements Serializable{

	private Long   idBitacoraLogeo;
	private String usuario;
	private Long   idUsuario;
	private String nombreCompleto;
	
	private Long   idTipoSesion;
	private Long   controlSesiones;
	private String descripcion;
	private Date   fechaUltimaSesion;

	public SqlControlDesbloqueoSesiones() {
	}

	public SqlControlDesbloqueoSesiones(Long idBitacoraLogeo) {
		super();
		this.idBitacoraLogeo = idBitacoraLogeo;
	}
	
	public SqlControlDesbloqueoSesiones(Long idBitacoraLogeo, String usuario,
			Long idUsuario, String nombreCompleto, Long idTipoSesion,
			Long controlSesiones, String descripcion, Date fechaUltimaSesion) {
		super();
		this.idBitacoraLogeo = idBitacoraLogeo;
		this.usuario = usuario;
		this.idUsuario = idUsuario;
		this.nombreCompleto = nombreCompleto;
		this.idTipoSesion = idTipoSesion;
		this.controlSesiones = controlSesiones;
		this.descripcion = descripcion;
		this.fechaUltimaSesion = fechaUltimaSesion;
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

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getFechaUltimaSesion() {
		return fechaUltimaSesion;
	}

	public void setFechaUltimaSesion(Date fechaUltimaSesion) {
		this.fechaUltimaSesion = fechaUltimaSesion;
	}

	public Long getIdBitacoraLogeo() {
		return idBitacoraLogeo;
	}
	public void setIdBitacoraLogeo(Long idBitacoraLogeo) {
		this.idBitacoraLogeo = idBitacoraLogeo;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public Long getIdUsuario() {
		return idUsuario;
	}
	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}
	public String getNombreCompleto() {
		return nombreCompleto;
	}
	public void setNombreCompleto(String nombreCompleto) {
		this.nombreCompleto = nombreCompleto;
	}
	
}
