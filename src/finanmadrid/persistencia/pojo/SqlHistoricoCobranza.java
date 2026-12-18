package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlHistoricoCobranza implements Serializable {

	private	Long	idOper;
	private String  cartera;
	private Long    numeroImpagados;
	private String  contrato;
	private Double  montoEntrada;
	private Long    periodoCobranza;
	
	public SqlHistoricoCobranza() {
		super();
	}

	public SqlHistoricoCobranza(Long idOper, String cartera,
			Long numeroImpagados, String contrato, Double montoEntrada, Long periodoCobranza) {
		super();
		this.idOper = idOper;
		this.cartera = cartera;
		this.numeroImpagados = numeroImpagados;
		this.contrato = contrato;
		this.montoEntrada = montoEntrada;
		this.periodoCobranza = periodoCobranza;
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public String getCartera() {
		return cartera;
	}

	public void setCartera(String cartera) {
		this.cartera = cartera;
	}

	public Long getNumeroImpagados() {
		return numeroImpagados;
	}

	public void setNumeroImpagados(Long numeroImpagados) {
		this.numeroImpagados = numeroImpagados;
	}

	public Double getMontoEntrada() {
		return montoEntrada;
	}

	public void setMontoEntrada(Double montoEntrada) {
		this.montoEntrada = montoEntrada;
	}

	public Long getPeriodoCobranza() {
		return periodoCobranza;
	}

	public void setPeriodoCobranza(Long periodoCobranza) {
		this.periodoCobranza = periodoCobranza;
	}

	public String getContrato() {
		return contrato;
	}

	public void setContrato(String contrato) {
		this.contrato = contrato;
	}
	
}
