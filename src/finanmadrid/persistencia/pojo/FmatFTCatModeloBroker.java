package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class FmatFTCatModeloBroker implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private FmatFTCatModeloBrokerId id;
	private Long idTipo;
	private String idDescripcion;
	public FmatFTCatModeloBrokerId getId() {
		return id;
	}
	public void setId(FmatFTCatModeloBrokerId id) {
		this.id = id;
	}
	public Long getIdTipo() {
		return idTipo;
	}
	public void setIdTipo(Long idTipo) {
		this.idTipo = idTipo;
	}
	public String getIdDescripcion() {
		return idDescripcion;
	}
	public void setIdDescripcion(String idDescripcion) {
		this.idDescripcion = idDescripcion;
	}
	
}
