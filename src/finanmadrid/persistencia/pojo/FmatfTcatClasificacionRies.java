package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTcatClasificacionRies implements java.io.Serializable {
	private Long   idClasificacion;
	private String descripcion;
	
	public FmatfTcatClasificacionRies(){
	}
	
	public FmatfTcatClasificacionRies(Long idClasificacion){
		this.idClasificacion = idClasificacion;
	}
	
	public FmatfTcatClasificacionRies(Long idClasificacion, String descripcion) {
		super();
		this.idClasificacion = idClasificacion;
		this.descripcion = descripcion;
	}

	public Long getIdClasificacion() {
		return idClasificacion;
	}
	public void setIdClasificacion(Long idClasificacion) {
		this.idClasificacion = idClasificacion;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	

}
