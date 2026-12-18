package finanmadrid.persistencia.pojo.catalogos;

import java.util.Date;

import javax.validation.constraints.NotNull;

import finanmadrid.persistencia.pojo.CatStatusUsuario;
import finanmadrid.persistencia.pojo.CatUsuarios;

/**
 * FmatfTRechazadosHacienda entity. @author MyEclipse Persistence Tools
 */

public class RechazadosHacienda implements java.io.Serializable {

	private static final long serialVersionUID = 5810602961434591106L;

	// Fields
	private Long idRechazados;
	
	@NotNull(message="Es requerido")
	private String rfc;
	private String nombre;
	private Date fechaCreacion;
	private CatUsuarios catUsuarios;
	private CatStatusUsuario catStatusUsuario;

	// Constructors

	/** default constructor */
	public RechazadosHacienda() {
	}

	/** full constructor */
	public RechazadosHacienda(String rfc, String nombre, Date fechaCreacion, CatUsuarios catUsuarios, CatStatusUsuario catStatusUsuario) {
		this.rfc = rfc;
		this.nombre = nombre;
		this.fechaCreacion = fechaCreacion;
		this.catUsuarios = catUsuarios;
		this.catStatusUsuario = catStatusUsuario;
	}

	// Property accessors

	public Long getIdRechazados() {
		return this.idRechazados;
	}

	public void setIdRechazados(Long idRechazados) {
		this.idRechazados = idRechazados;
	}

	public String getRfc() {
		return this.rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Date getFechaCreacion() {
		return this.fechaCreacion;
	}

	public void setFechaCreacion(Date fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}

	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}

	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}

	public CatStatusUsuario getCatStatusUsuario() {
		return catStatusUsuario;
	}

	public void setCatStatusUsuario(CatStatusUsuario catStatusUsuario) {
		this.catStatusUsuario = catStatusUsuario;
	}

}