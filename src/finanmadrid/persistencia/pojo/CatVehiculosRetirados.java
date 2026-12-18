package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class CatVehiculosRetirados implements Serializable {
	private static final long serialVersionUID = 1L;

	private Long    idStatusRetirado;
	private String  descripcion;

	/**
	 * Constructors 
	 */
	public CatVehiculosRetirados() {
	}
	
	public CatVehiculosRetirados(Long idStatusRetirado, String descripcion) {
		this.idStatusRetirado = idStatusRetirado;
		this.descripcion = descripcion;
	}
	
	public Long getIdStatusRetirado() {
		return idStatusRetirado;
	}
	public void setIdStatusRetirado(Long idStatusRetirado) {
		this.idStatusRetirado = idStatusRetirado;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	

}
