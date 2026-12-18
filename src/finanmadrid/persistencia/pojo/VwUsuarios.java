package finanmadrid.persistencia.pojo;

/**
 * VwUsuarios entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwUsuarios implements java.io.Serializable {

	// Fields

	private VwUsuariosId id;
	
	private String usuario;
	private String nombre;
	private String paterno;
	private String materno;
	private Long cvePerfil;
	private String descripcionPerfil;
	private Long cveStatusUsuario;
	private String descripcionStatus;

	
	/** default constructor */
	public VwUsuarios() {
	}
	
	// Constructors

	public VwUsuarios(VwUsuariosId id, String usuario, String nombre,
			String paterno, String materno, Long cvePerfil,
			String descripcionPerfil, Long cveStatusUsuario,
			String descripcionStatus) {
		super();
		this.id = id;
		this.usuario = usuario;
		this.nombre = nombre;
		this.paterno = paterno;
		this.materno = materno;
		this.cvePerfil = cvePerfil;
		this.descripcionPerfil = descripcionPerfil;
		this.cveStatusUsuario = cveStatusUsuario;
		this.descripcionStatus = descripcionStatus;
	}
	
	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getPaterno() {
		return paterno;
	}

	public void setPaterno(String paterno) {
		this.paterno = paterno;
	}

	public String getMaterno() {
		return materno;
	}

	public void setMaterno(String materno) {
		this.materno = materno;
	}

	public Long getCvePerfil() {
		return cvePerfil;
	}

	public void setCvePerfil(Long cvePerfil) {
		this.cvePerfil = cvePerfil;
	}

	public String getDescripcionPerfil() {
		return descripcionPerfil;
	}

	public void setDescripcionPerfil(String descripcionPerfil) {
		this.descripcionPerfil = descripcionPerfil;
	}

	public Long getCveStatusUsuario() {
		return cveStatusUsuario;
	}

	public void setCveStatusUsuario(Long cveStatusUsuario) {
		this.cveStatusUsuario = cveStatusUsuario;
	}

	public String getDescripcionStatus() {
		return descripcionStatus;
	}

	public void setDescripcionStatus(String descripcionStatus) {
		this.descripcionStatus = descripcionStatus;
	}	

	public VwUsuariosId getId() {
		return this.id;
	}

	public void setId(VwUsuariosId id) {
		this.id = id;
	}

}