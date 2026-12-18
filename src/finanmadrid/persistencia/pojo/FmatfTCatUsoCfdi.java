package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class FmatfTCatUsoCfdi implements java.io.Serializable {

	private Long idUsoCfdi;
	private String codigo;
	private String descripcion;

	public FmatfTCatUsoCfdi() {
	}

	
	
	
	public FmatfTCatUsoCfdi(Long idUsoCfdi) {
		super();
		this.idUsoCfdi = idUsoCfdi;
	}




	public FmatfTCatUsoCfdi(Long idUsoCfdi, String codigo, String descripcion) {
		super();
		this.idUsoCfdi = idUsoCfdi;
		this.codigo = codigo;
		this.descripcion = descripcion;
	}

	public Long getIdUsoCfdi() {
		return idUsoCfdi;
	}

	public void setIdUsoCfdi(Long idUsoCfdi) {
		this.idUsoCfdi = idUsoCfdi;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}


	
	
	
}