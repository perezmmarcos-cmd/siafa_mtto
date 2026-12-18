package finanmadrid.persistencia.pojo;


public class FmatfCatSubEstatus implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private Long idSubEstatus;
	private String descripcion;
	
	public FmatfCatSubEstatus() {
		super();
	}
	
	public FmatfCatSubEstatus(Long idSubEstatus) {
		super();
		this.idSubEstatus = idSubEstatus;
	}
	
	public FmatfCatSubEstatus(Long idSubEstatus, String descripcion) {
		super();
		this.idSubEstatus = idSubEstatus;
		this.descripcion = descripcion;
	}

	public Long getIdSubEstatus() {
		return idSubEstatus;
	}
	public void setIdSubEstatus(Long idSubEstatus) {
		this.idSubEstatus = idSubEstatus;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}