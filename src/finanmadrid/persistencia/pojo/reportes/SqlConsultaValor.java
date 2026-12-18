package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlConsultaValor implements Serializable {

	private Long identificador;
	private Long idProsOper;
	private String mopActual;
	private String tipoCredito;

	private String otorgante;
	private Double udi;
	
	private Long idPersona;
	
	

	public String getOtorgante() {
		return otorgante;
	}

	public void setOtorgante(String otorgante) {
		this.otorgante = otorgante;
	}

	public Double getUdi() {
		return udi;
	}

	public void setUdi(Double udi) {
		this.udi = udi;
	}

	public SqlConsultaValor(Long identificador, Long idProsOper,
			String mopActual, String tipoCredito, String otorgante, Double udi,
			Long idPersona) {
		super();
		this.identificador = identificador;
		this.idProsOper = idProsOper;
		this.mopActual = mopActual;
		this.tipoCredito = tipoCredito;
		this.otorgante = otorgante;
		this.udi = udi;
		this.idPersona = idPersona;
	}

	public SqlConsultaValor() {
		super();
	}
	
	public String getTipoCredito() {
		return tipoCredito;
	}

	public void setTipoCredito(String tipoCredito) {
		this.tipoCredito = tipoCredito;
	}

	public Long getIdentificador() {
		return identificador;
	}

	public void setIdentificador(Long identificador) {
		this.identificador = identificador;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public String getMopActual() {
		return mopActual;
	}

	public void setMopActual(String mopActual) {
		this.mopActual = mopActual;
	}

	public Long getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Long idPersona) {
		this.idPersona = idPersona;
	}


	
	
	
}
