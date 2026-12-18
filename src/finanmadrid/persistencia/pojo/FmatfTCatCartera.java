package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class FmatfTCatCartera implements Serializable 
{
	private static final long serialVersionUID = 1L;
	private Long idTipoCartera;
	private String descripcion;
	
	public Long getIdTipoCartera() {
		return idTipoCartera;
	}
	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	public FmatfTCatCartera(Long idTipoCartera, String descripcion) {
		super();
		this.idTipoCartera = idTipoCartera;
		this.descripcion = descripcion;
	}
	public FmatfTCatCartera() {
		super();
	}
}
