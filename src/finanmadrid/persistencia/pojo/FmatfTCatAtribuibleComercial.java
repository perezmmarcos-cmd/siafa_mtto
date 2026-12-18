package finanmadrid.persistencia.pojo;


public class FmatfTCatAtribuibleComercial implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idAtribuible;
	private String descripcion;
	
	public FmatfTCatAtribuibleComercial() {
	}

	public FmatfTCatAtribuibleComercial(Long idAtribuible) {
		super();
		this.idAtribuible = idAtribuible;
	}	
	
	public FmatfTCatAtribuibleComercial(Long idAtribuible, String descripcion) {
		super();
		this.idAtribuible = idAtribuible;
		this.descripcion = descripcion;
	}


	public Long getIdAtribuible() {
		return idAtribuible;
	}

	public void setIdAtribuible(Long idAtribuible) {
		this.idAtribuible = idAtribuible;
	}

	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
	
}
