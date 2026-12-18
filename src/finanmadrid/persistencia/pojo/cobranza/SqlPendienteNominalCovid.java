package finanmadrid.persistencia.pojo.cobranza;


public class SqlPendienteNominalCovid implements java.io.Serializable {
	private static final long serialVersionUID = 1L;
	
	private Long idOper;
	private Long numeroRecibo;
	private Double pendienteTotal;
	private Double pagadoTotalConMoratorio;
	

	public SqlPendienteNominalCovid(Long idOper, Long numeroRecibo,
			Double pendienteTotal, Double pagadoTotalConMoratorio) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.pendienteTotal = pendienteTotal;
		this.pagadoTotalConMoratorio = pagadoTotalConMoratorio;
	}


	public SqlPendienteNominalCovid() {
		super();
	}

	public Double getPagadoTotalConMoratorio() {
		return pagadoTotalConMoratorio;
	}


	public void setPagadoTotalConMoratorio(Double pagadoTotalConMoratorio) {
		this.pagadoTotalConMoratorio = pagadoTotalConMoratorio;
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

	public Double getPendienteTotal() {
		return pendienteTotal;
	}

	public void setPendienteTotal(Double pendienteTotal) {
		this.pendienteTotal = pendienteTotal;
	}
	
	
}