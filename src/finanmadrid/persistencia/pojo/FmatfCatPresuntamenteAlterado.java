package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfCatPresuntamenteAlterado implements java.io.Serializable {

	private Long   idPresuntamente;
	private String descripcion;

	public FmatfCatPresuntamenteAlterado() {
		super();
	}
	
	public FmatfCatPresuntamenteAlterado(Long idPresuntamente) {
		super();
		this.idPresuntamente = idPresuntamente;
	}
	
	public FmatfCatPresuntamenteAlterado(Long idPresuntamente, String descripcion) {
		super();
		this.idPresuntamente = idPresuntamente;
		this.descripcion = descripcion;
	}

	public Long getIdPresuntamente() {
		return idPresuntamente;
	}

	public void setIdPresuntamente(Long idPresuntamente) {
		this.idPresuntamente = idPresuntamente;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}