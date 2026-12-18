package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlControlDesbloqueoUsuarios implements Serializable{

	private Long   idBitacoraLogeo;
	private String usuario;
	private Long   controlConteo;
	private Long   idUsuario;
	private Long   idAccesoLogeo;
	private String nombreCompleto;
	private String descripcionBloqueo;
	
	public SqlControlDesbloqueoUsuarios() {
	}

	public SqlControlDesbloqueoUsuarios(Long idBitacoraLogeo) {
		super();
		this.idBitacoraLogeo = idBitacoraLogeo;
	}

	public SqlControlDesbloqueoUsuarios(Long idBitacoraLogeo, String usuario,
			Long controlConteo, Long idUsuario, Long idAccesoLogeo,
			String nombreCompleto) {
		super();
		this.idBitacoraLogeo = idBitacoraLogeo;
		this.usuario = usuario;
		this.controlConteo = controlConteo;
		this.idUsuario = idUsuario;
		this.idAccesoLogeo = idAccesoLogeo;
		this.nombreCompleto = nombreCompleto;
	}
	
	public String getDescripcionBloqueo() {
		return descripcionBloqueo;
	}

	public void setDescripcionBloqueo(String descripcionBloqueo) {
		this.descripcionBloqueo = descripcionBloqueo;
	}

	public Long getIdAccesoLogeo() {
		return idAccesoLogeo;
	}
	public void setIdAccesoLogeo(Long idAccesoLogeo) {
		this.idAccesoLogeo = idAccesoLogeo;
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
	public Long getControlConteo() {
		return controlConteo;
	}
	public void setControlConteo(Long controlConteo) {
		this.controlConteo = controlConteo;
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
