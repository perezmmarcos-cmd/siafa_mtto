package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class FmatfCatClasificaSocioeconomico implements java.io.Serializable {

	private Long idClasificaSocioeconomico;
	private String descripcion;
	
	public FmatfCatClasificaSocioeconomico(Long idClasificaSocioeconomico) {
		super();
		this.idClasificaSocioeconomico = idClasificaSocioeconomico;
	}
	
	public FmatfCatClasificaSocioeconomico(Long idClasificaSocioeconomico,
			String descripcion) {
		super();
		this.idClasificaSocioeconomico = idClasificaSocioeconomico;
		this.descripcion = descripcion;
	}
	public FmatfCatClasificaSocioeconomico() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Long getIdClasificaSocioeconomico() {
		return idClasificaSocioeconomico;
	}
	public void setIdClasificaSocioeconomico(Long idClasificaSocioeconomico) {
		this.idClasificaSocioeconomico = idClasificaSocioeconomico;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	


	

}