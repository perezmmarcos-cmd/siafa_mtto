package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class FmatfCatDictamenTripartito implements java.io.Serializable {

	private Long idDictamenTripartito;
	private String descripcion;
	
	public FmatfCatDictamenTripartito(Long idDictamenTripartito) {
		super();
		this.idDictamenTripartito = idDictamenTripartito;
	}
	
	public FmatfCatDictamenTripartito(Long idDictamenTripartito,
			String descripcion) {
		super();
		this.idDictamenTripartito = idDictamenTripartito;
		this.descripcion = descripcion;
	}
	
	public FmatfCatDictamenTripartito() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Long getIdDictamenTripartito() {
		return idDictamenTripartito;
	}
	public void setIdDictamenTripartito(Long idDictamenTripartito) {
		this.idDictamenTripartito = idDictamenTripartito;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	

}