package finanmadrid.persistencia.pojo;

public class FmatfTCatQuienRecomienda implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idQuienRecomienda;
	private String descripcion;
	
	public FmatfTCatQuienRecomienda() {
	}
	
	public FmatfTCatQuienRecomienda(Long idQuienRecomienda, String descripcion) {
		super();
		this.idQuienRecomienda = idQuienRecomienda;
		this.descripcion = descripcion;
	}
	
	public FmatfTCatQuienRecomienda(Long idQuienRecomienda) {
		super();
		this.idQuienRecomienda = idQuienRecomienda;
	}
	
	public Long getIdQuienRecomienda() {
		return idQuienRecomienda;
	}
	public void setIdQuienRecomienda(Long idQuienRecomienda) {
		this.idQuienRecomienda = idQuienRecomienda;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
}
