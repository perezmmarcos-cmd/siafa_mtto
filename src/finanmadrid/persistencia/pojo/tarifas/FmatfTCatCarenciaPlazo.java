package finanmadrid.persistencia.pojo.tarifas;

@SuppressWarnings("serial")
public class FmatfTCatCarenciaPlazo implements java.io.Serializable {


	private Long idCarenciaPlazo;
	private String descripcion;
	
	public FmatfTCatCarenciaPlazo(Long idCarenciaPlazo, String descripcion) {
		super();
		this.idCarenciaPlazo = idCarenciaPlazo;
		this.descripcion = descripcion;
	}

	public FmatfTCatCarenciaPlazo(Long idCarenciaPlazo) {
		super();
		this.idCarenciaPlazo = idCarenciaPlazo;
	}

	public FmatfTCatCarenciaPlazo() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getIdCarenciaPlazo() {
		return idCarenciaPlazo;
	}

	public void setIdCarenciaPlazo(Long idCarenciaPlazo) {
		this.idCarenciaPlazo = idCarenciaPlazo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	
	
	
	
	
}