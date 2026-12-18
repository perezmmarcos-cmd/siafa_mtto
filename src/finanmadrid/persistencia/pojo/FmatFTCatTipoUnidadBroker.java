package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class FmatFTCatTipoUnidadBroker implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private FmatFTCatTipoUnidadBrokerId id;
	private String descripcion;
	
	public FmatFTCatTipoUnidadBrokerId getId() {
		return id;
	}
	public void setId(FmatFTCatTipoUnidadBrokerId id) {
		this.id = id;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
