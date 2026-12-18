package finanmadrid.persistencia.pojo;


public class FmatfTCatEstudio implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idEstudio;
	private String descripcion;
	
	public FmatfTCatEstudio(Long idEstudio, String descripcion) {
		super();
		this.idEstudio = idEstudio;
		this.descripcion = descripcion;
	}
	
	public FmatfTCatEstudio(Long idEstudio) {
		super();
		this.idEstudio = idEstudio;
	}
	
	public FmatfTCatEstudio() {
	}
	public Long getIdEstudio() {
		return idEstudio;
	}
	public void setIdEstudio(Long idEstudio) {
		this.idEstudio = idEstudio;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
