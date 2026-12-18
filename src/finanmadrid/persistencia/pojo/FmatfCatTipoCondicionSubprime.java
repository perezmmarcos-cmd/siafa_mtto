package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class FmatfCatTipoCondicionSubprime implements java.io.Serializable {
	private Long   idTipoCondicionSubprime;
	private String descripcion;

	public FmatfCatTipoCondicionSubprime() {
	
	}
	
	public FmatfCatTipoCondicionSubprime(Long idTipoCondicionSubprime) {
		this.idTipoCondicionSubprime = idTipoCondicionSubprime;
	}

	public FmatfCatTipoCondicionSubprime(Long idTipoCondicionSubprime,
			String descripcion) {
		this.idTipoCondicionSubprime = idTipoCondicionSubprime;
		this.descripcion = descripcion;
	}

	public Long getIdTipoCondicionSubprime() {
		return idTipoCondicionSubprime;
	}

	public void setIdTipoCondicionSubprime(Long idTipoCondicionSubprime) {
		this.idTipoCondicionSubprime = idTipoCondicionSubprime;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	

}