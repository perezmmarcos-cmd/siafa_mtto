package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class SqlConsultaDeudaComisionInteresId implements java.io.Serializable {
	private Long idOper;
	private Long recibo;
	
	public SqlConsultaDeudaComisionInteresId(Long idOper, Long recibo) {
		super();
		this.idOper = idOper;
		this.recibo = recibo;
	}

	public SqlConsultaDeudaComisionInteresId() {
	
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getRecibo() {
		return recibo;
	}

	public void setRecibo(Long recibo) {
		this.recibo = recibo;
	}
	

}