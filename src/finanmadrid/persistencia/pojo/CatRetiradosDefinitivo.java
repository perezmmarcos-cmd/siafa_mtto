package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class CatRetiradosDefinitivo implements java.io.Serializable  {
	private Long   idStatusDefinitivo;
	private String descripcion;
	private Long   idStatusRetirado;

	public CatRetiradosDefinitivo() {
	}

	public CatRetiradosDefinitivo(Long idStatusDefinitivo, String descripcion,
			Long idStatusRetirado) {
		this.idStatusDefinitivo = idStatusDefinitivo;
		this.descripcion = descripcion;
		this.idStatusRetirado = idStatusRetirado;
	}

	public Long getIdStatusDefinitivo() {
		return idStatusDefinitivo;
	}

	public void setIdStatusDefinitivo(Long idStatusDefinitivo) {
		this.idStatusDefinitivo = idStatusDefinitivo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Long getIdStatusRetirado() {
		return idStatusRetirado;
	}

	public void setIdStatusRetirado(Long idStatusRetirado) {
		this.idStatusRetirado = idStatusRetirado;
	}
	
	

	
	
	
}
