package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfCatTipoPlanSubprime implements java.io.Serializable {

	private Long idTipoPlanSubprime;
	private String descripcion;
	
	public FmatfCatTipoPlanSubprime() {
		
	}

	public FmatfCatTipoPlanSubprime(Long idTipoPlanSubprime) {
		this.idTipoPlanSubprime = idTipoPlanSubprime;
	}

	public FmatfCatTipoPlanSubprime(Long idTipoPlanSubprime, String descripcion) {
		super();
		this.idTipoPlanSubprime = idTipoPlanSubprime;
		this.descripcion = descripcion;
	}

	public Long getIdTipoPlanSubprime() {
		return idTipoPlanSubprime;
	}

	public void setIdTipoPlanSubprime(Long idTipoPlanSubprime) {
		this.idTipoPlanSubprime = idTipoPlanSubprime;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	

}