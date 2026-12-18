package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class CatRetirados implements java.io.Serializable  {
	private Long   idStatusRetirado;
	private String descripcion;
	
	public CatRetirados() {
	}

	public CatRetirados(Long idStatusDefinitivo, String descripcion) {
		this.idStatusRetirado = idStatusDefinitivo;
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
