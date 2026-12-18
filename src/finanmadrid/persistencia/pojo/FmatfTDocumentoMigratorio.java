package finanmadrid.persistencia.pojo;



public class FmatfTDocumentoMigratorio implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	private Long idDocumentoMigratorio;
	private String descripcion;
	
	public FmatfTDocumentoMigratorio() {
	
	}
	
	public FmatfTDocumentoMigratorio(Long idDocumentoMigratorio) {

		this.idDocumentoMigratorio = idDocumentoMigratorio;
	}
	
	public FmatfTDocumentoMigratorio(Long idDocumentoMigratorio, String descripcion) {
		super();
		this.idDocumentoMigratorio = idDocumentoMigratorio;
		this.descripcion = descripcion;
	}
	
	
	public Long getIdDocumentoMigratorio() {
		return idDocumentoMigratorio;
	}

	public void setIdDocumentoMigratorio(Long idDocumentoMigratorio) {
		this.idDocumentoMigratorio = idDocumentoMigratorio;
	}

	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	
	
	

}