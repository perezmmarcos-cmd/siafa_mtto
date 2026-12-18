package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlPersona implements Serializable {
	private SqlPersonaId id;
	private Long   idAccesoLogeo;
	private String descripcion;
	
	private Date   fechaUltimaModificacion;
	private String usuarioUltimaModificacion;
	
	public SqlPersonaId getId() {
		return id;
	}
	public void setId(SqlPersonaId id) {
		this.id = id;
	}
	public Long getIdAccesoLogeo() {
		return idAccesoLogeo;
	}
	public void setIdAccesoLogeo(Long idAccesoLogeo) {
		this.idAccesoLogeo = idAccesoLogeo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public Date getFechaUltimaModificacion() {
		return fechaUltimaModificacion;
	}
	public void setFechaUltimaModificacion(Date fechaUltimaModificacion) {
		this.fechaUltimaModificacion = fechaUltimaModificacion;
	}
	public String getUsuarioUltimaModificacion() {
		return usuarioUltimaModificacion;
	}
	public void setUsuarioUltimaModificacion(String usuarioUltimaModificacion) {
		this.usuarioUltimaModificacion = usuarioUltimaModificacion;
	}

	
}
