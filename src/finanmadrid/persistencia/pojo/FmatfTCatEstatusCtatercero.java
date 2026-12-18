package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTCatEstatusCtatercero implements java.io.Serializable{
	private Long    idEstatusCtatercero;
	private String  descripcion;

	public FmatfTCatEstatusCtatercero() {

	}
	
	public FmatfTCatEstatusCtatercero(Long idEstatusCtatercero) {
		super();
		this.idEstatusCtatercero = idEstatusCtatercero;
	}

	public FmatfTCatEstatusCtatercero(Long idEstatusCtatercero,
			String descripcion) {
		super();
		this.idEstatusCtatercero = idEstatusCtatercero;
		this.descripcion = descripcion;
	}

	public Long getIdEstatusCtatercero() {
		return idEstatusCtatercero;
	}

	public void setIdEstatusCtatercero(Long idEstatusCtatercero) {
		this.idEstatusCtatercero = idEstatusCtatercero;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}
