package finanmadrid.forms.seguridad;

import java.util.ArrayList;
import java.util.List;

import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.persistencia.pojo.SqlDatosUsuarios;

@SuppressWarnings("serial")
public class ConsultaUsuariosForm extends SeguridadForm {

	private String nombreUsuario;

	private String nombre;
	private String paterno;
	private String materno;

	private Long idDatosPerNivel;
	private Long idUsuario;
	private Long cvePerfil;
	private Long cveStatusUsuario;

	private List<SqlDatosUsuarios> usuariosList = new ArrayList<SqlDatosUsuarios>();
	private List<ClaveDescripcion> estatusUsuarioList = new ArrayList<ClaveDescripcion>();
	private List<ClaveDescripcion> perfilesList = new ArrayList<ClaveDescripcion>();

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public Long getIdDatosPerNivel() {
		return idDatosPerNivel;
	}

	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Long getCvePerfil() {
		return cvePerfil;
	}

	public void setCvePerfil(Long cvePerfil) {
		this.cvePerfil = cvePerfil;
	}

	public Long getCveStatusUsuario() {
		return cveStatusUsuario;
	}

	public void setCveStatusUsuario(Long cveStatusUsuario) {
		this.cveStatusUsuario = cveStatusUsuario;
	}

	public List<SqlDatosUsuarios> getUsuariosList() {
		return usuariosList;
	}

	public void setUsuariosList(List<SqlDatosUsuarios> usuariosList) {
		this.usuariosList = usuariosList;
	}

	public List<ClaveDescripcion> getEstatusUsuarioList() {
		return estatusUsuarioList;
	}

	public void setEstatusUsuarioList(List<ClaveDescripcion> estatusUsuarioList) {
		this.estatusUsuarioList = estatusUsuarioList;
	}

	public List<ClaveDescripcion> getPerfilesList() {
		return perfilesList;
	}

	public void setPerfilesList(List<ClaveDescripcion> perfilesList) {
		this.perfilesList = perfilesList;
	}

}
