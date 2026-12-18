package finanmadrid.persistencia.pojo;

@SuppressWarnings("serial")
public class puenteMops implements java.io.Serializable {

	private Long   indicador;
	private String mops;
	private Long   idPersona;
	private Long   idProsOper;
	private String tipoCredito;
	private Long   calificadorMop;

	
	public puenteMops() {
		super();
	}


	public puenteMops(Long indicador, String mops, Long idPersona,
			Long idProsOper, String tipoCredito, Long calificadorMop) {
		super();
		this.indicador = indicador;
		this.mops = mops;
		this.idPersona = idPersona;
		this.idProsOper = idProsOper;
		this.tipoCredito = tipoCredito;
		this.calificadorMop = calificadorMop;
	}

	public Long getIndicador() {
		return indicador;
	}
	public void setIndicador(Long indicador) {
		this.indicador = indicador;
	}
	public String getMops() {
		return mops;
	}
	public void setMops(String mops) {
		this.mops = mops;
	}
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getTipoCredito() {
		return tipoCredito;
	}
	public void setTipoCredito(String tipoCredito) {
		this.tipoCredito = tipoCredito;
	}
	public Long getCalificadorMop() {
		return calificadorMop;
	}
	public void setCalificadorMop(Long calificadorMop) {
		this.calificadorMop = calificadorMop;
	}
	public Long getIdPersona() {
		return idPersona;
	}
	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}
	

}