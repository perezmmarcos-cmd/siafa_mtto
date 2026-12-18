package finanmadrid.persistencia.pojo;


@SuppressWarnings("serial")
public class SqlCalculadoContraAsignado implements java.io.Serializable {

	private Long indicador;
	private Long idOper;
	private Double montoAsignado;
	private Double montoCalculado;
	private Long audUsuario;
	private Long idPenalizacion;
	
	public SqlCalculadoContraAsignado(Long indicador, Long idOper,
			Double montoAsignado, Double montoCalculado, Long audUsuario,
			Long idPenalizacion) {
		super();
		this.indicador = indicador;
		this.idOper = idOper;
		this.montoAsignado = montoAsignado;
		this.montoCalculado = montoCalculado;
		this.audUsuario = audUsuario;
		this.idPenalizacion = idPenalizacion;
	}



	public SqlCalculadoContraAsignado() {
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



	public Double getMontoAsignado() {
		return montoAsignado;
	}



	public void setMontoAsignado(Double montoAsignado) {
		this.montoAsignado = montoAsignado;
	}



	public Double getMontoCalculado() {
		return montoCalculado;
	}



	public void setMontoCalculado(Double montoCalculado) {
		this.montoCalculado = montoCalculado;
	}



	public Long getAudUsuario() {
		return audUsuario;
	}



	public void setAudUsuario(Long audUsuario) {
		this.audUsuario = audUsuario;
	}



	public Long getIdPenalizacion() {
		return idPenalizacion;
	}



	public void setIdPenalizacion(Long idPenalizacion) {
		this.idPenalizacion = idPenalizacion;
	}

	
}