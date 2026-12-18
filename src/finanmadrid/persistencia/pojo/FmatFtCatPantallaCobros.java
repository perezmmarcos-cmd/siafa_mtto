package finanmadrid.persistencia.pojo;

public class FmatFtCatPantallaCobros implements java.io.Serializable {
	private static final long serialVersionUID = 1644847364018901892L;
	private Long   idPantallaCobros;
	private String descripcion;
	
	public FmatFtCatPantallaCobros(Long idPantallaCobros, String descripcion) {
		super();
		this.idPantallaCobros = idPantallaCobros;
		this.descripcion = descripcion;
	}

	public FmatFtCatPantallaCobros(Long idPantallaCobros) {
		this.idPantallaCobros = idPantallaCobros;
	}
	
	public FmatFtCatPantallaCobros() {
		
	}

	public Long getIdPantallaCobros() {
		return idPantallaCobros;
	}

	public void setIdPantallaCobros(Long idPantallaCobros) {
		this.idPantallaCobros = idPantallaCobros;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	

}