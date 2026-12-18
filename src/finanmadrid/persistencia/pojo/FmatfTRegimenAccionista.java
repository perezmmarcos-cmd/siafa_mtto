package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTRegimenAccionista implements java.io.Serializable {

	private Long idRegimenAccionista;
	private String descripcion;
	
	public FmatfTRegimenAccionista() {
	
	}
	
	public FmatfTRegimenAccionista(Long idRegimenAccionista) {
		super();
		this.idRegimenAccionista = idRegimenAccionista;
	}
	
	public FmatfTRegimenAccionista(Long idRegimenAccionista, String descripcion) {
		super();
		this.idRegimenAccionista = idRegimenAccionista;
		this.descripcion = descripcion;
	}

	public Long getIdRegimenAccionista() {
		return idRegimenAccionista;
	}

	public void setIdRegimenAccionista(Long idRegimenAccionista) {
		this.idRegimenAccionista = idRegimenAccionista;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
	
	
	
	
	

}