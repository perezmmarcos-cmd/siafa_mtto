package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class FmatfCatBrokerSeguroExterno implements java.io.Serializable {

	private Long   idBrokerSeguroExterno;
	private String descripcion;
	
	public FmatfCatBrokerSeguroExterno(Long idBrokerSeguroExterno,
			String descripcion) {
		super();
		this.idBrokerSeguroExterno = idBrokerSeguroExterno;
		this.descripcion = descripcion;
	}
	
	public FmatfCatBrokerSeguroExterno(Long idBrokerSeguroExterno) {
		super();
		this.idBrokerSeguroExterno = idBrokerSeguroExterno;
	}
	
	public FmatfCatBrokerSeguroExterno() {
		super();
	}
	
	public Long getIdBrokerSeguroExterno() {
		return idBrokerSeguroExterno;
	}
	public void setIdBrokerSeguroExterno(Long idBrokerSeguroExterno) {
		this.idBrokerSeguroExterno = idBrokerSeguroExterno;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

    
	


	

}