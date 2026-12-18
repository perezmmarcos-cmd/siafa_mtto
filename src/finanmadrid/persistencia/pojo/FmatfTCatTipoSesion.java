package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatTipoSesion implements Serializable{

	private Long   idTipoSesion;
	private String descripcion;
	
	public FmatfTCatTipoSesion(Long idTipoSesion, String descripcion) {
		super();
		this.idTipoSesion = idTipoSesion;
		this.descripcion = descripcion;
	}

	public FmatfTCatTipoSesion(Long idTipoSesion) {
		super();
		this.idTipoSesion = idTipoSesion;
	}
	
	public FmatfTCatTipoSesion() {
	}
	
	public Long getIdTipoSesion() {
		return idTipoSesion;
	}

	public void setIdTipoSesion(Long idTipoSesion) {
		this.idTipoSesion = idTipoSesion;
	}

	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
