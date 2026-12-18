package finanmadrid.persistencia.pojo;


public class FmatfTTipoProveeRecursos implements java.io.Serializable {

	private static final long serialVersionUID = 1L;
	private Long idTipoProveeRecu;
	private Operaciones descripcion;
	
	public FmatfTTipoProveeRecursos(Long idTipoProveeRecu) {
		this.idTipoProveeRecu = idTipoProveeRecu;
	}
	
	
	
	public FmatfTTipoProveeRecursos(Long idTipoProveeRecu,
			Operaciones descripcion) {
		super();
		this.idTipoProveeRecu = idTipoProveeRecu;
		this.descripcion = descripcion;
	}

	public FmatfTTipoProveeRecursos() {
	}
	
	
	public Long getIdTipoProveeRecu() {
		return idTipoProveeRecu;
	}

	public void setIdTipoProveeRecu(Long idTipoProveeRecu) {
		this.idTipoProveeRecu = idTipoProveeRecu;
	}

	public Operaciones getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(Operaciones descripcion) {
		this.descripcion = descripcion;
	} 
	
	
	
	
	

}