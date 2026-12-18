package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTCatCargoPuestoReal implements java.io.Serializable {

	private Long idCargoPuestoReal;
	private String descripcion;
	
	public FmatfTCatCargoPuestoReal() {
	
	}

	public FmatfTCatCargoPuestoReal(Long idCargoPuestoReal) {
		this.idCargoPuestoReal = idCargoPuestoReal;
	}

	public FmatfTCatCargoPuestoReal(Long idCargoPuestoReal, String descripcion) {
		super();
		this.idCargoPuestoReal = idCargoPuestoReal;
		this.descripcion = descripcion;
	}

	public Long getIdCargoPuestoReal() {
		return idCargoPuestoReal;
	}

	public void setIdCargoPuestoReal(Long idCargoPuestoReal) {
		this.idCargoPuestoReal = idCargoPuestoReal;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
	
	
	
	
	
	
	
	
	

}