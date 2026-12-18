package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTcatValidacionIdentif implements java.io.Serializable{
	private Long   idValidacion;
	private String descripcion;
	
	public FmatfTcatValidacionIdentif(){
	}
	
	public FmatfTcatValidacionIdentif(Long idValidacion){
		this.idValidacion = idValidacion;
	}
	
	public FmatfTcatValidacionIdentif(Long idValidacion, String descripcion) {
		super();
		this.idValidacion = idValidacion;
		this.descripcion = descripcion;
	}

	public Long getIdValidacion() {
		return idValidacion;
	}
	public void setIdValidacion(Long idValidacion) {
		this.idValidacion = idValidacion;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	
	
	
	
	
}
