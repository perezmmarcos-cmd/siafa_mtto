package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTcatCoincidenciasRegi implements java.io.Serializable  {
	private Long   idCoincidencias;
	private String descripcion;

	public FmatfTcatCoincidenciasRegi() {
	}
	
	public FmatfTcatCoincidenciasRegi(Long idCoincidencias) {
		this.idCoincidencias = idCoincidencias;
	}
	
	public FmatfTcatCoincidenciasRegi(Long idCoincidencias, String descripcion) {
		super();
		this.idCoincidencias = idCoincidencias;
		this.descripcion = descripcion;
	}
		
	public Long getIdCoincidencias() {
		return idCoincidencias;
	}
	public void setIdCoincidencias(Long idCoincidencias) {
		this.idCoincidencias = idCoincidencias;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
		
		
}
