package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatControlExpediente implements Serializable{
	 private Long   idControlExpedientes;
	 private String descripcion;

	public FmatfTCatControlExpediente() {
	}
 	 
	public FmatfTCatControlExpediente(Long idControlExpedientes) {
			this.idControlExpedientes = idControlExpedientes;
	}
	 
	public FmatfTCatControlExpediente(Long idControlExpedientes,
			String descripcion) {
		this.idControlExpedientes = idControlExpedientes;
		this.descripcion = descripcion;
	}

	public Long getIdControlExpedientes() {
		return idControlExpedientes;
	}
	public void setIdControlExpedientes(Long idControlExpedientes) {
		this.idControlExpedientes = idControlExpedientes;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	 
}
