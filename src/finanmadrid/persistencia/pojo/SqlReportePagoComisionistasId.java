package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlReportePagoComisionistasId implements Serializable  {
	private Long idPagoComision;
	private Long idOper;
	private Long idComisionista;
	private Long idProsOper;
	private String numeroContrato;
	
	
	public String getNumeroContrato() {
		return numeroContrato;
	}

	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}

	public SqlReportePagoComisionistasId() {
		super();
	}
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public Long getIdComisionista() {
		return idComisionista;
	}
	public void setIdComisionista(Long idComisionista) {
		this.idComisionista = idComisionista;
	}
	public Long getIdPagoComision() {
		return idPagoComision;
	}
	public void setIdPagoComision(Long idPagoComision) {
		this.idPagoComision = idPagoComision;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	
	
}
