package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class SqlProspectoOperaciones implements java.io.Serializable {

	private Long idProsOper;
	private String rfc;

	/** default constructor */
	public SqlProspectoOperaciones() {
	}

	/** minimal constructor */
	public SqlProspectoOperaciones(final Long idProsOper) {
		this.idProsOper = idProsOper;	
	}
	
	public Long getIdProsOper() {
		return this.idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getRfc() {
		return this.rfc;
	}

	public void setRfc(String rfc) {
		this.rfc = rfc;
	}

}