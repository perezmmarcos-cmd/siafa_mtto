package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class FmatfCatTipoSocioeconomico implements java.io.Serializable {

	private Long idTipoSocioeconomico;
	private String descripcion;

	public FmatfCatTipoSocioeconomico(Long idTipoSocioeconomico) {
		super();
		this.idTipoSocioeconomico = idTipoSocioeconomico;
	}
	
	public FmatfCatTipoSocioeconomico(Long idTipoSocioeconomico,
			String descripcion) {
		super();
		this.idTipoSocioeconomico = idTipoSocioeconomico;
		this.descripcion = descripcion;
	}
	public FmatfCatTipoSocioeconomico() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Long getIdTipoSocioeconomico() {
		return idTipoSocioeconomico;
	}
	public void setIdTipoSocioeconomico(Long idTipoSocioeconomico) {
		this.idTipoSocioeconomico = idTipoSocioeconomico;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	

	
	

}