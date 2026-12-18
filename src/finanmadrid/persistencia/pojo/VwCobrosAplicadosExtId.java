package finanmadrid.persistencia.pojo;


/**
 * VwCobrosAplicadosExtId entity.
 * 
 * @author MyEclipse Persistence Tools
 */
@SuppressWarnings("serial")
public class VwCobrosAplicadosExtId implements java.io.Serializable {

	// Fields

	public VwCobrosAplicadosExtId() {
		super();
		// TODO Auto-generated constructor stub
	}
	private Long idOper;
	private Long numeroRecibo;
	private Long idDetCobro;
	
	public VwCobrosAplicadosExtId(Long idOper, Long numeroRecibo,
			Long idDetCobro) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.idDetCobro = idDetCobro;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getNumeroRecibo() {
		return numeroRecibo;
	}
	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	public Long getIdDetCobro() {
		return idDetCobro;
	}
	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}
	
		

}