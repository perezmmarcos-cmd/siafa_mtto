package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class CatMinimo implements java.io.Serializable{
	private Long    idMinimo;
	private String  claveCiBanco;
	private String descripcion;

	public CatMinimo() {
	}

	public CatMinimo(Long idMinimo) {
		super();
		this.idMinimo = idMinimo;
	}
	
	public CatMinimo(Long idMinimo, String claveCiBanco) {
		super();
		this.idMinimo = idMinimo;
		this.claveCiBanco = claveCiBanco;
	}

	public CatMinimo(Long idMinimo, String claveCiBanco, String descripcion) {
		super();
		this.idMinimo = idMinimo;
		this.claveCiBanco = claveCiBanco;
		this.descripcion = descripcion;
	}

	public Long getIdMinimo() {
		return idMinimo;
	}

	public void setIdMinimo(Long idMinimo) {
		this.idMinimo = idMinimo;
	}

	public String getClaveCiBanco() {
		return claveCiBanco;
	}
	

	public void setClaveCiBanco(String claveCiBanco) {
		this.claveCiBanco = claveCiBanco;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
		
}
