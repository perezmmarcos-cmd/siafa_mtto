package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlConsultaValorMontoPagarId implements Serializable {
	private Long   idProsOper;
	private String mopActual;
	private Double montoPagar;
	
	public SqlConsultaValorMontoPagarId() {
		super();
	}

	public SqlConsultaValorMontoPagarId(Long idProsOper, String mopActual,
			Double montoPagar) {
		super();
		this.idProsOper = idProsOper;
		this.mopActual = mopActual;
		this.montoPagar = montoPagar;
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

	public Double getMontoPagar() {
		return montoPagar;
	}

	public void setMontoPagar(Double montoPagar) {
		this.montoPagar = montoPagar;
	}
	
	
}
