package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatTiposDomicilios  implements Serializable{
	private Long   idTiposDomicilios;
	private String descripcion;
	
	public FmatfTCatTiposDomicilios(){
		
	}

	public FmatfTCatTiposDomicilios(Long idTiposDomicilios) {
		this.idTiposDomicilios = idTiposDomicilios;
	}
	
	public FmatfTCatTiposDomicilios(Long idTiposDomicilios,
			String descripcion) {
		this.idTiposDomicilios = idTiposDomicilios;
		this.descripcion = descripcion;
	}

	public Long getIdTiposDomicilios() {
		return idTiposDomicilios;
	}
	public void setIdTiposDomicilios(Long idTiposDomicilios) {
		this.idTiposDomicilios = idTiposDomicilios;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
}
