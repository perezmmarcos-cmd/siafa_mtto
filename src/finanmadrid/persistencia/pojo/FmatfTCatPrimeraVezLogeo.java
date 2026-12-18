package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatPrimeraVezLogeo implements Serializable{

	private Long   idPrimeraVezLogeo;
	private String descripcion;
	
	public FmatfTCatPrimeraVezLogeo() {
	}
	
	public FmatfTCatPrimeraVezLogeo(Long idPrimeraVezLogeo) {
		super();
		this.idPrimeraVezLogeo = idPrimeraVezLogeo;
	}
	
	public FmatfTCatPrimeraVezLogeo(Long idPrimeraVezLogeo, String descripcion) {
		super();
		this.idPrimeraVezLogeo = idPrimeraVezLogeo;
		this.descripcion = descripcion;
	}
	public Long getIdPrimeraVezLogeo() {
		return idPrimeraVezLogeo;
	}
	public void setIdPrimeraVezLogeo(Long idPrimeraVezLogeo) {
		this.idPrimeraVezLogeo = idPrimeraVezLogeo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
