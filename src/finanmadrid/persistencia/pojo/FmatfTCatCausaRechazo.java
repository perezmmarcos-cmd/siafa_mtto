package finanmadrid.persistencia.pojo;


public class FmatfTCatCausaRechazo implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idCausaRechazo;
	private String descripcion;
	
	
	public FmatfTCatCausaRechazo() {
		
	}
	public FmatfTCatCausaRechazo(Long idCausaRechazo, String descripcion) {
		super();
		this.idCausaRechazo = idCausaRechazo;
		this.descripcion = descripcion;
	}
	
	public FmatfTCatCausaRechazo(Long idCausaRechazo) {
		this.idCausaRechazo = idCausaRechazo;
	}
	
	
	public Long getIdCausaRechazo() {
		return idCausaRechazo;
	}
	public void setIdCausaRechazo(Long idCausaRechazo) {
		this.idCausaRechazo = idCausaRechazo;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
	
}
