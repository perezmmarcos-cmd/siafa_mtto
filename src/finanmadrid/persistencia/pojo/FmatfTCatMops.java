package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTCatMops implements java.io.Serializable {

	private Long idMop;
	private String clave;
	private String descripcion;
	private Long peso;

	public FmatfTCatMops() {
	}

	public FmatfTCatMops(Long idMop, String clave, String descripcion, Long peso) {
		super();
		this.idMop = idMop;
		this.clave = clave;
		this.descripcion = descripcion;
		this.peso = peso;
	}

	public Long getIdMop() {
		return idMop;
	}

	public void setIdMop(Long idMop) {
		this.idMop = idMop;
	}

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Long getPeso() {
		return peso;
	}

	public void setPeso(Long peso) {
		this.peso = peso;
	}
	
	
}