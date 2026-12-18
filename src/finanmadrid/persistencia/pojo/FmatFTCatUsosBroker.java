package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class FmatFTCatUsosBroker implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private FmatFTCatUsosBrokerId id;
	private String descripcion;
	
	public FmatFTCatUsosBrokerId getId() {
		return id;
	}
	public void setId(FmatFTCatUsosBrokerId id) {
		this.id = id;
	}

	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
}
