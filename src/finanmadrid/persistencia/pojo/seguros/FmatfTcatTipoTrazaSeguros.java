package finanmadrid.persistencia.pojo.seguros;

public class FmatfTcatTipoTrazaSeguros implements java.io.Serializable {

	private Long idTipoTraza;
	private String descripcion;
	
	public FmatfTcatTipoTrazaSeguros() {

	}

	public FmatfTcatTipoTrazaSeguros(Long idTipoTraza) {
		this.idTipoTraza = idTipoTraza;
	}
	
	public FmatfTcatTipoTrazaSeguros(Long idTipoTraza, String descripcion) {
		this.idTipoTraza = idTipoTraza;
		this.descripcion = descripcion;
	}

	public Long getIdTipoTraza() {
		return idTipoTraza;
	}

	public void setIdTipoTraza(Long idTipoTraza) {
		this.idTipoTraza = idTipoTraza;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	


}