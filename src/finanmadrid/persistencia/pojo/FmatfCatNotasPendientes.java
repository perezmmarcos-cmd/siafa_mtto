package finanmadrid.persistencia.pojo;


public class FmatfCatNotasPendientes implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	private Long idNotasPendientes;
	private String descripcion;
	
	public FmatfCatNotasPendientes() {
		super();
	}

	public FmatfCatNotasPendientes(Long idNotasPendientes, String descripcion) {
		super();
		this.idNotasPendientes = idNotasPendientes;
		this.descripcion = descripcion;
	}

	public Long getIdNotasPendientes() {
		return idNotasPendientes;
	}

	public void setIdNotasPendientes(Long idNotasPendientes) {
		this.idNotasPendientes = idNotasPendientes;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
}