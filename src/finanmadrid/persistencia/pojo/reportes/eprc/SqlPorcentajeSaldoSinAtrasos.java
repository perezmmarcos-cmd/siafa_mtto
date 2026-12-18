package finanmadrid.persistencia.pojo.reportes.eprc;


/**
 * EeffAuditados entity. @author MyEclipse Persistence Tools
 */


public class SqlPorcentajeSaldoSinAtrasos implements java.io.Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -56580183955526300L;
	
	private Long idOper;
	private Double saldoCartera;
	private Long recibosImpagados;

	
	// Constructors

	/** default constructor */
	public SqlPorcentajeSaldoSinAtrasos() {
	}

	/** minimal constructor */
	public SqlPorcentajeSaldoSinAtrasos(Long idOper) {
		this.idOper = idOper;
	}
	
	public SqlPorcentajeSaldoSinAtrasos(Long idOper, Double saldoCartera, Long recibosImpagados) {
		this.idOper = idOper;
		this.saldoCartera = saldoCartera;
		this.recibosImpagados = recibosImpagados;
	}
	
	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Double getSaldoCartera() {
		return saldoCartera;
	}

	public void setSaldoCartera(Double saldoCartera) {
		this.saldoCartera = saldoCartera;
	}

	public Long getRecibosImpagados() {
		return recibosImpagados;
	}

	public void setRecibosImpagados(Long recibosImpagados) {
		this.recibosImpagados = recibosImpagados;
	}

}