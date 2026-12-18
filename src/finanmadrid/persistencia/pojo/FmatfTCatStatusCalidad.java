package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTCatStatusCalidad implements java.io.Serializable {

	private Long idCatStatusCalidad;
	private String descripcion;
	
	public FmatfTCatStatusCalidad(Long idCatStatusCalidad, String descripcion) {
		super();
		this.idCatStatusCalidad = idCatStatusCalidad;
		this.descripcion = descripcion;
	}
	
	public FmatfTCatStatusCalidad(Long idCatStatusCalidad) {
		this.idCatStatusCalidad = idCatStatusCalidad;
	}
	
	public FmatfTCatStatusCalidad() {
	}
	
	public Long getIdCatStatusCalidad() {
		return idCatStatusCalidad;
	}
	public void setIdCatStatusCalidad(Long idCatStatusCalidad) {
		this.idCatStatusCalidad = idCatStatusCalidad;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	
	
	
	

}