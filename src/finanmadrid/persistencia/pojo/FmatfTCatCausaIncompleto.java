package finanmadrid.persistencia.pojo;


public class FmatfTCatCausaIncompleto implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	
	// Fields
	private Long idCausaIncompleto;
	private String descripcion;
	
	public FmatfTCatCausaIncompleto() {
	}

	public FmatfTCatCausaIncompleto(Long idCausaIncompleto) {
		this.idCausaIncompleto = idCausaIncompleto;
	}

	
	public FmatfTCatCausaIncompleto(Long idCausaIncompleto, String descripcion) {
		super();
		this.idCausaIncompleto = idCausaIncompleto;
		this.descripcion = descripcion;
	}


	public Long getIdCausaIncompleto() {
		return idCausaIncompleto;
	}

	public void setIdCausaIncompleto(Long idCausaIncompleto) {
		this.idCausaIncompleto = idCausaIncompleto;
	}

	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
	
}
