package finanmadrid.persistencia.pojo;


public class FmatfTCatCausaAval implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private Long idCausaAval;
	private String descripcion;
	
	public FmatfTCatCausaAval(Long idCausaAval, String descripcion) {
		super();
		this.idCausaAval = idCausaAval;
		this.descripcion = descripcion;
	}
	
	public FmatfTCatCausaAval(Long idCausaAval) {
		super();
		this.idCausaAval = idCausaAval;
	}
	
	public FmatfTCatCausaAval() {
	}

	public Long getIdCausaAval() {
		return idCausaAval;
	}

	public void setIdCausaAval(Long idCausaAval) {
		this.idCausaAval = idCausaAval;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
	
}