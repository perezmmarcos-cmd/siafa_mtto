package finanmadrid.persistencia.pojo;

/**
 * FmatfTCatTipoComisionista entity. @author MyEclipse Persistence Tools
 */

public class FmatfTEstatusComisionista implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -1072446722963222558L;
	
	private Long idEstatusComisionista;
	private String descripcion;
	
	// Constructors

	/** default constructor */
	public FmatfTEstatusComisionista() {
	}

	/** minimal constructor */
	public FmatfTEstatusComisionista(Long idEstatusComisionista) {
		super();
		this.idEstatusComisionista = idEstatusComisionista;
	}
	
	/** full constructor */
	public FmatfTEstatusComisionista(Long idEstatusComisionista, String descripcion) {
		this.idEstatusComisionista = idEstatusComisionista;
		this.descripcion = descripcion;
	}


	// Property accessors
	
	public Long getIdEstatusComisionista() {
		return idEstatusComisionista;
	}

	public void setIdEstatusComisionista(Long idEstatusComisionista) {
		this.idEstatusComisionista = idEstatusComisionista;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}