package finanmadrid.persistencia.pojo;

public class VwConsultaEstadoCuenta implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 430401012646135775L;

	private VwConsultaEstadoCuentaId id;
	
	private Long idOper;
	private Long idPersona;
	private String nombre;
	private String numeroCelular;
	private String correoElectronico;


	public VwConsultaEstadoCuentaId getId() {
		return id;
	}
	public void setId(VwConsultaEstadoCuentaId id) {
		this.id = id;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getNumeroCelular() {
		return numeroCelular;
	}
	public void setNumeroCelular(String numeroCelular) {
		this.numeroCelular = numeroCelular;
	}
	public String getCorreoElectronico() {
		return correoElectronico;
	}
	public void setCorreoElectronico(String correoElectronico) {
		this.correoElectronico = correoElectronico;
	}

	
}
