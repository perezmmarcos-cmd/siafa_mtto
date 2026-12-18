package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class FmatfTCatParientesConPep implements Serializable{

	private Long   idParientesConPep;
	private String descripcion;
	
	public FmatfTCatParientesConPep() {
	}

	public FmatfTCatParientesConPep(Long idParientesConPep) {
		this.idParientesConPep = idParientesConPep;
	}

	public FmatfTCatParientesConPep(Long idParientesConPep, String descripcion) {
		super();
		this.idParientesConPep = idParientesConPep;
		this.descripcion = descripcion;
	}

	public Long getIdParientesConPep() {
		return idParientesConPep;
	}

	public void setIdParientesConPep(Long idParientesConPep) {
		this.idParientesConPep = idParientesConPep;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	
	
}
