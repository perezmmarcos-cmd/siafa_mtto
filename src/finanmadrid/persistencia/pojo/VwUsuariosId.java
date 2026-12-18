package finanmadrid.persistencia.pojo;

/**
 * VwUsuariosId entity.
 * 
 * @author MyEclipse Persistence Tools
 */

@SuppressWarnings("serial")
public class VwUsuariosId implements java.io.Serializable {

	// Fields

	private Long idUsuario;
	private Long idDatosPerNivel;
	

	// Constructors

	/** default constructor */
	public VwUsuariosId() {
	}

	/** full constructor */
	

	// Property accessors

	public Long getIdUsuario() {
		return this.idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}

	public Long getIdDatosPerNivel() {
		return this.idDatosPerNivel;
	}

	public void setIdDatosPerNivel(Long idDatosPerNivel) {
		this.idDatosPerNivel = idDatosPerNivel;
	}

	public VwUsuariosId(Long idUsuario, Long idDatosPerNivel) {
		super();
		this.idUsuario = idUsuario;
		this.idDatosPerNivel = idDatosPerNivel;
	}	

}