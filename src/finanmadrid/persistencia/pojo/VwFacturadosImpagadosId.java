package finanmadrid.persistencia.pojo;


/**
 * VwFacturadosImpagadosId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwFacturadosImpagadosId implements java.io.Serializable {

	// Fields

	private Long idOper;
	private Long numeroRecibo;
	

	// Constructors

	/** default constructor */
	public VwFacturadosImpagadosId() {
	}

	/** minimal constructor */
	public VwFacturadosImpagadosId(Long idOper, Long numeroRecibo) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	// Property accessors

	public Long getIdOper() {
		return this.idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getNumeroRecibo() {
		return this.numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
}