package finanmadrid.persistencia.pojo;

import java.util.Date;

@SuppressWarnings("serial")
public class FmatfTBitacoraEstatus implements java.io.Serializable{
	private Long    idBitacoraEstatus;
	private Date    fechaUltimaModificacion;
	private String  usuarioUltimaModificacion;
	private CatStatusUsuario catStatusUsuario;
	private CatUsuarios  catUsuarios;
	
	
	public FmatfTBitacoraEstatus() {

	}
	
	public FmatfTBitacoraEstatus(Long idBitacoraEstatus,
			Date fechaUltimaModificacion, String usuarioUltimaModificacion,
			CatStatusUsuario catStatusUsuario, CatUsuarios catUsuarios) {
		super();
		this.idBitacoraEstatus = idBitacoraEstatus;
		this.fechaUltimaModificacion = fechaUltimaModificacion;
		this.usuarioUltimaModificacion = usuarioUltimaModificacion;
		this.catStatusUsuario = catStatusUsuario;
		this.catUsuarios = catUsuarios;
	}

	public String getUsuarioUltimaModificacion() {
		return usuarioUltimaModificacion;
	}

	public void setUsuarioUltimaModificacion(String usuarioUltimaModificacion) {
		this.usuarioUltimaModificacion = usuarioUltimaModificacion;
	}

	public Date getFechaUltimaModificacion() {
		return fechaUltimaModificacion;
	}

	public void setFechaUltimaModificacion(Date fechaUltimaModificacion) {
		this.fechaUltimaModificacion = fechaUltimaModificacion;
	}

	public Long getIdBitacoraEstatus() {
		return idBitacoraEstatus;
	}
	public void setIdBitacoraEstatus(Long idBitacoraEstatus) {
		this.idBitacoraEstatus = idBitacoraEstatus;
	}
	public CatStatusUsuario getCatStatusUsuario() {
		return catStatusUsuario;
	}
	public void setCatStatusUsuario(CatStatusUsuario catStatusUsuario) {
		this.catStatusUsuario = catStatusUsuario;
	}
	public CatUsuarios getCatUsuarios() {
		return catUsuarios;
	}
	public void setCatUsuarios(CatUsuarios catUsuarios) {
		this.catUsuarios = catUsuarios;
	}
	
	

		
}
