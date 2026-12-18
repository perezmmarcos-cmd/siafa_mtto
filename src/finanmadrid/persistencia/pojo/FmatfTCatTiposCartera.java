package finanmadrid.persistencia.pojo;


/**
 * FmatfTCatTiposCartera entity. @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class FmatfTCatTiposCartera implements java.io.Serializable {

	// Fields

	private Long idTipoCartera;
	private String descripcion;


	// Constructors

	/** default constructor */
	public FmatfTCatTiposCartera() {
	}

	/** minimal constructor */
	public FmatfTCatTiposCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	/** full constructor */
	public FmatfTCatTiposCartera(Long idTipoCartera, String descripcion) {
		this.idTipoCartera = idTipoCartera;
		this.descripcion = descripcion;
	}

	// Property accessors

	public Long getIdTipoCartera() {
		return this.idTipoCartera;
	}

	public void setIdTipoCartera(Long idTipoCartera) {
		this.idTipoCartera = idTipoCartera;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}