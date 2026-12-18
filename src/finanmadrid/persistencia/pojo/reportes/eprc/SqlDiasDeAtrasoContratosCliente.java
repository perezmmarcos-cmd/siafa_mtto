package finanmadrid.persistencia.pojo.reportes.eprc;


/**
 * EeffAuditados entity. @author MyEclipse Persistence Tools
 */


public class SqlDiasDeAtrasoContratosCliente implements java.io.Serializable {

	private static final long serialVersionUID = 8874825251048627621L;
	
	private Long idPersona;
	private Long contratosCliente;
	private Long recibosImpagados;

	
	// Constructors

	/** default constructor */
	public SqlDiasDeAtrasoContratosCliente() {
	}

	/** minimal constructor */
	public SqlDiasDeAtrasoContratosCliente(Long idPersona) {
		this.idPersona = idPersona;
	}
	
	public SqlDiasDeAtrasoContratosCliente(Long idPersona, Long contratosCliente, Long recibosImpagados) {
		this.idPersona = idPersona;
		this.contratosCliente = contratosCliente;
		this.recibosImpagados = recibosImpagados;
	}
	

	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}

	public Long getContratosCliente() {
		return contratosCliente;
	}

	public void setContratosCliente(Long contratosCliente) {
		this.contratosCliente = contratosCliente;
	}

	public Long getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Long recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

}