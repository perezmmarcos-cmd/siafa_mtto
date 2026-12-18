package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatAccesoLogeo implements Serializable{

	private Long   idAccesoLogeo;
	private String descripcion;
	
	public FmatfTCatAccesoLogeo() {
	}
	
	public FmatfTCatAccesoLogeo(Long idAccesoLogeo) {
		super();
		this.idAccesoLogeo = idAccesoLogeo;
	}
	
	public FmatfTCatAccesoLogeo(Long idAccesoLogeo, String descripcion) {
		super();
		this.idAccesoLogeo = idAccesoLogeo;
		this.descripcion = descripcion;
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
	
}
