package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTCatConceptosFact implements java.io.Serializable{

	private Long idConceptoFact;
	private String descripcion;
	
	
	
	public FmatfTCatConceptosFact() {
		super();
	}

	public FmatfTCatConceptosFact(Long idConceptoFact) {
		super();
		this.idConceptoFact = idConceptoFact;
	}

	public FmatfTCatConceptosFact(Long idConceptoFact, String descripcion) {
		super();
		this.idConceptoFact = idConceptoFact;
		this.descripcion = descripcion;
	}

	public Long getIdConceptoFact() {
		return idConceptoFact;
	}

	public void setIdConceptoFact(Long idConceptoFact) {
		this.idConceptoFact = idConceptoFact;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
		
}
