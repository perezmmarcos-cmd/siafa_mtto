package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTCatExpedientes implements java.io.Serializable {
     private Long   idCatExpedientes;
     private String descripcion;
     private String distincion;
     private String categoria;
     private Double tamanioArchivo;
     
 	public FmatfTCatExpedientes() {
	}

	public FmatfTCatExpedientes(Long idCatExpedientes) {
		this.idCatExpedientes = idCatExpedientes;
	}
 	
	public FmatfTCatExpedientes(Long idCatExpedientes, String descripcion) {
		this.idCatExpedientes = idCatExpedientes;
		this.descripcion = descripcion;
	}
 	
	public FmatfTCatExpedientes(Long idCatExpedientes, String descripcion,
			String distincion, String categoria) {
		super();
		this.idCatExpedientes = idCatExpedientes;
		this.descripcion = descripcion;
		this.distincion = distincion;
		this.categoria = categoria;
	}
	
	public Long getIdCatExpedientes() {
		return idCatExpedientes;
	}
	public void setIdCatExpedientes(Long idCatExpedientes) {
		this.idCatExpedientes = idCatExpedientes;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	public String getDistincion() {
		return distincion;
	}

	public void setDistincion(String distincion) {
		this.distincion = distincion;
	}

	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}

	public Double getTamanioArchivo() {
		return tamanioArchivo;
	}

	public void setTamanioArchivo(Double tamanioArchivo) {
		this.tamanioArchivo = tamanioArchivo;
	}
	
 	
}
