package finanmadrid.persistencia.pojo;



public class FmatfTTipoResidenciaExtran implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	private Long   idTipoResidencia;
	private String descripcion;
	
	public FmatfTTipoResidenciaExtran() {
	
	}

	public FmatfTTipoResidenciaExtran(Long idTipoResidencia,
			String descripcion) {
		super();
		this.idTipoResidencia = idTipoResidencia;
		this.descripcion = descripcion;
	}

	public Long getIdTipoResidencia() {
		return idTipoResidencia;
	}

	public void setIdTipoResidencia(Long idTipoResidencia) {
		this.idTipoResidencia = idTipoResidencia;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
	
	
	
	

}