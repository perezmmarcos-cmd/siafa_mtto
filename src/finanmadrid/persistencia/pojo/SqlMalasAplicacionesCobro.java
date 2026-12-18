package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class SqlMalasAplicacionesCobro implements java.io.Serializable {

	private Long indicador;
	private Long idOper;
	private Long idTipoAplicacionCobro;
	private Long idDetCobro;
	private Long numeroRecibo;
	
	public SqlMalasAplicacionesCobro(Long indicador, Long idOper,
			Long idTipoAplicacionCobro, Long idDetCobro, Long numeroRecibo) {
		super();
		this.indicador = indicador;
		this.idOper = idOper;
		this.idTipoAplicacionCobro = idTipoAplicacionCobro;
		this.idDetCobro = idDetCobro;
		this.numeroRecibo = numeroRecibo;
	}

	public SqlMalasAplicacionesCobro() {
		super();
	}

	public Long getIndicador() {
		return indicador;
	}

	public void setIndicador(Long indicador) {
		this.indicador = indicador;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdTipoAplicacionCobro() {
		return idTipoAplicacionCobro;
	}

	public void setIdTipoAplicacionCobro(Long idTipoAplicacionCobro) {
		this.idTipoAplicacionCobro = idTipoAplicacionCobro;
	}

	public Long getIdDetCobro() {
		return idDetCobro;
	}

	public void setIdDetCobro(Long idDetCobro) {
		this.idDetCobro = idDetCobro;
	}

	public Long getNumeroRecibo() {
		return numeroRecibo;
	}

	public void setNumeroRecibo(Long numeroRecibo) {
		this.numeroRecibo = numeroRecibo;
	}
	
	
	
}