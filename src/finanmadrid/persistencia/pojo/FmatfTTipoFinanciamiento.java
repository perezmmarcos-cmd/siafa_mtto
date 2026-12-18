package finanmadrid.persistencia.pojo;

/**
 * FmatfTRefPolizas entity. @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class FmatfTTipoFinanciamiento implements java.io.Serializable {

	// Fields

	private Long   idTipoFinanciamiento;
	private String descripcion;

	// Constructors

	/** default constructor */
	public FmatfTTipoFinanciamiento() {
	}

	public FmatfTTipoFinanciamiento(Long idTipoFinanciamiento) {
		this.idTipoFinanciamiento = idTipoFinanciamiento;
	}

	
	public FmatfTTipoFinanciamiento(Long idTipoFinanciamiento,
			String descripcion) {
		super();
		this.idTipoFinanciamiento = idTipoFinanciamiento;
		this.descripcion = descripcion;
	}

	/** full constructor */

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Long getIdTipoFinanciamiento() {
		return idTipoFinanciamiento;
	}

	public void setIdTipoFinanciamiento(Long idTipoFinanciamiento) {
		this.idTipoFinanciamiento = idTipoFinanciamiento;
	}

	
}