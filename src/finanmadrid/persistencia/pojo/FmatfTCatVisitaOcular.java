package finanmadrid.persistencia.pojo;


public class FmatfTCatVisitaOcular implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idVisitaOcular;
	private String descripcion;
	
	public FmatfTCatVisitaOcular() {
	}

	public FmatfTCatVisitaOcular(Long idVisitaOcular, String descripcion) {
		super();
		this.idVisitaOcular = idVisitaOcular;
		this.descripcion = descripcion;
	}
	
	public FmatfTCatVisitaOcular(Long idVisitaOcular) {
		super();
		this.idVisitaOcular = idVisitaOcular;
	}
	
	public Long getIdVisitaOcular() {
		return idVisitaOcular;
	}
	public void setIdVisitaOcular(Long idVisitaOcular) {
		this.idVisitaOcular = idVisitaOcular;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
	
}
