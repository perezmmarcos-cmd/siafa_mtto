package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class SqlConsultaBitacoraIvaXOperId implements java.io.Serializable {
	
	private Long idOper;
	private Long numeroRecibo;
	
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

}
