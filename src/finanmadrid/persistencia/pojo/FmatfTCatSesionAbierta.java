package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatSesionAbierta  implements Serializable{
	private Long   idSesionAbierta;
	private String descripcion;
	
	public FmatfTCatSesionAbierta() {
	}
	
	public FmatfTCatSesionAbierta(Long idSesionAbierta) {
		super();
		this.idSesionAbierta = idSesionAbierta;
	}
	
	public FmatfTCatSesionAbierta(Long idSesionAbierta, String descripcion) {
		super();
		this.idSesionAbierta = idSesionAbierta;
		this.descripcion = descripcion;
	}

	public Long getIdSesionAbierta() {
		return idSesionAbierta;
	}

	public void setIdSesionAbierta(Long idSesionAbierta) {
		this.idSesionAbierta = idSesionAbierta;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
