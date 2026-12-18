package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class FmatfCatOrigenSeguroExterno implements java.io.Serializable {

	private Long   idOrigenSeguroExterno;
	private String descripcion;
	
	public FmatfCatOrigenSeguroExterno(Long idOrigenSeguroExterno,
			String descripcion) {
		super();
		this.idOrigenSeguroExterno = idOrigenSeguroExterno;
		this.descripcion = descripcion;
	}

	public FmatfCatOrigenSeguroExterno(Long idOrigenSeguroExterno) {
		super();
		this.idOrigenSeguroExterno = idOrigenSeguroExterno;
	}
	
	public FmatfCatOrigenSeguroExterno() {
		super();
	}

	public Long getIdOrigenSeguroExterno() {
		return idOrigenSeguroExterno;
	}

	public void setIdOrigenSeguroExterno(Long idOrigenSeguroExterno) {
		this.idOrigenSeguroExterno = idOrigenSeguroExterno;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	


	

}