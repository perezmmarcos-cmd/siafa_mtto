package finanmadrid.persistencia.pojo;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;

import org.hibernate.annotations.Immutable;

@Entity
@Immutable
public class SqlDatosUsuarios implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long idUsuario;
	private String usuario;
	private Date fechaUltimaModificacion;
	private String usuarioUltimaModificacion;

	private Long idDatosPerNivel;
	private String nombre;
	private String paterno;
	private String materno;

	private Long cvePerfil;
	private String perfNombre;

	private Long cveStatusUsuario;
	private String statusDescripcion;

	private Long cveStatusBloqueo;
	private String statusBloqueo;
	
	@Id
	@Column(name="id_usuario")
	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	@Column(name="usuario")
	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	@Column(name="Fecha_Ultima_Modificacion")
	public Date getFechaUltimaModificacion() {
		return fechaUltimaModificacion;
	}

	public void setFechaUltimaModificacion(Date fechaUltimaModificacion) {
		this.fechaUltimaModificacion = fechaUltimaModificacion;
	}

	@Column(name="Usuario_Ultima_Modificacion")
	public String getUsuarioUltimaModificacion() {
		return usuarioUltimaModificacion;
	}

	public void setUsuarioUltimaModificacion(String usuarioUltimaModificacion) {
		this.usuarioUltimaModificacion = usuarioUltimaModificacion;
	}

	@Column(name="id_datos_per_nivel")
	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}

	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	@Column(name="nombre")
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Column(name="paterno")
	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	@Column(name="materno")
	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	@Column(name="cve_perfil")
	public Long getCvePerfil() {
		return cvePerfil;
	}

	public void setCvePerfil(Long cvePerfil) {
		this.cvePerfil = cvePerfil;
	}

	@Column(name="perf_nombre")
	public String getPerfNombre() {
		return perfNombre;
	}

	public void setPerfNombre(String perfNombre) {
		this.perfNombre = perfNombre;
	}

	@Column(name="cve_status_usuario")
	public Long getCveStatusUsuario() {
		return cveStatusUsuario;
	}

	public void setCveStatusUsuario(Long cveStatusUsuario) {
		this.cveStatusUsuario = cveStatusUsuario;
	}

	@Column(name="status_descripcion")
	public String getStatusDescripcion() {
		return statusDescripcion;
	}

	public void setStatusDescripcion(String statusDescripcion) {
		this.statusDescripcion = statusDescripcion;
	}

	@Column(name="cve_status_bloqueo")
	public Long getCveStatusBloqueo() {
		return cveStatusBloqueo;
	}

	public void setCveStatusBloqueo(Long cveStatusBloqueo) {
		this.cveStatusBloqueo = cveStatusBloqueo;
	}

	@Column(name="status_bloqueo")
	public String getStatusBloqueo() {
		return statusBloqueo;
	}

	public void setStatusBloqueo(String statusBloqueo) {
		this.statusBloqueo = statusBloqueo;
	}

}
