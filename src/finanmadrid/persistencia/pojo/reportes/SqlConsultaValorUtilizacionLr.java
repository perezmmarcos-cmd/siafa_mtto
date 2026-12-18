package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlConsultaValorUtilizacionLr implements Serializable {

	private Long identificador;
	private Long idProsOper;
	private String contrato;
	private String cuenta;
	private String responsabilidad;
	private Double limiteCredito;
	private Double saldoCredito;
	private String otorgante;
	
	public SqlConsultaValorUtilizacionLr() {
		super();
	}
	
	
	public SqlConsultaValorUtilizacionLr(Long identificador, Long idProsOper,
			String contrato, String cuenta, String responsabilidad,
			Double limiteCredito, Double saldoCredito, String otorgante) {
		super();
		this.identificador = identificador;
		this.idProsOper = idProsOper;
		this.contrato = contrato;
		this.cuenta = cuenta;
		this.responsabilidad = responsabilidad;
		this.limiteCredito = limiteCredito;
		this.saldoCredito = saldoCredito;
		this.otorgante = otorgante;
	}

	public String getOtorgante() {
		return otorgante;
	}
	public void setOtorgante(String otorgante) {
		this.otorgante = otorgante;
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
	public String getContrato() {
		return contrato;
	}
	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	public String getCuenta() {
		return cuenta;
	}
	public void setCuenta(String cuenta) {
		this.cuenta = cuenta;
	}
	public String getResponsabilidad() {
		return responsabilidad;
	}
	public void setResponsabilidad(String responsabilidad) {
		this.responsabilidad = responsabilidad;
	}
	public Double getLimiteCredito() {
		return limiteCredito;
	}
	public void setLimiteCredito(Double limiteCredito) {
		this.limiteCredito = limiteCredito;
	}
	public Double getSaldoCredito() {
		return saldoCredito;
	}
	public void setSaldoCredito(Double saldoCredito) {
		this.saldoCredito = saldoCredito;
	}
	
	
	
	
	
	
	
}
