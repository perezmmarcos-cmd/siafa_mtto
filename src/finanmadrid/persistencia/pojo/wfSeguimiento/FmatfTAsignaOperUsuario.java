package finanmadrid.persistencia.pojo.wfSeguimiento;

/**
 * FmatfTAsignaOperUsuario entity. @author MyEclipse Persistence Tools
 */

public class FmatfTAsignaOperUsuario implements java.io.Serializable {

	// Fields

	private Long idBitacoraSeguimiento;
	private String numeroContrato;
	private Long idUsuario;

	// Constructors

	/** default constructor */
	public FmatfTAsignaOperUsuario() {
	}

	/** minimal constructor */
	public FmatfTAsignaOperUsuario(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	/** full constructor */
	public FmatfTAsignaOperUsuario(String numeroContrato, Long idUsuario) {
		this.numeroContrato = numeroContrato;
		this.idUsuario = idUsuario;
	}

	// Property accessors

	public Long getIdBitacoraSeguimiento() {
		return this.idBitacoraSeguimiento;
	}

	public void setIdBitacoraSeguimiento(Long idBitacoraSeguimiento) {
		this.idBitacoraSeguimiento = idBitacoraSeguimiento;
	}

	public String getNumeroContrato() {
		return this.numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public Long getIdUsuario() {
		return idUsuario;
	}

	public void setIdUsuario(Long idUsuario) {
		this.idUsuario = idUsuario;
	}



}