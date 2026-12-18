package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlConsultaDatosPoliza implements Serializable {
	
	private Long   indicadorPoliza;
	private Long   idOper;
	private Long   idProsOper;
	private Long   idTipoSeguro;
	private Double primaTotal;
	private Double primaNeta;
	private Double iva;
	private Double derechoPoliza;
	private String poliza;
	private String aseguradora;
	
	public SqlConsultaDatosPoliza() {
		super();
	}

	public SqlConsultaDatosPoliza(Long indicadorPoliza, Long idOper, Long idProsOper, Long idTipoSeguro,
			Double primaTotal, Double primaNeta, Double iva, Double derechoPoliza, String poliza, String aseguradora) {
		super();
		this.indicadorPoliza = indicadorPoliza;
		this.idOper = idOper;
		this.idProsOper = idProsOper;
		this.idTipoSeguro = idTipoSeguro;
		this.primaTotal = primaTotal;
		this.primaNeta = primaNeta;
		this.iva = iva;
		this.derechoPoliza = derechoPoliza;
		this.poliza = poliza;
		this.aseguradora = aseguradora;
	}




	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}

	public Long getIdProsOper() {
		return idProsOper;
	}

	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	public Long getIdTipoSeguro() {
		return idTipoSeguro;
	}

	public void setIdTipoSeguro(Long idTipoSeguro) {
		this.idTipoSeguro = idTipoSeguro;
	}

	public Double getPrimaTotal() {
		return primaTotal;
	}

	public void setPrimaTotal(Double primaTotal) {
		this.primaTotal = primaTotal;
	}

	public Double getPrimaNeta() {
		return primaNeta;
	}

	public void setPrimaNeta(Double primaNeta) {
		this.primaNeta = primaNeta;
	}

	public Double getIva() {
		return iva;
	}

	public void setIva(Double iva) {
		this.iva = iva;
	}

	public Double getDerechoPoliza() {
		return derechoPoliza;
	}

	public void setDerechoPoliza(Double derechoPoliza) {
		this.derechoPoliza = derechoPoliza;
	}

	public String getPoliza() {
		return poliza;
	}

	public void setPoliza(String poliza) {
		this.poliza = poliza;
	}

	public String getAseguradora() {
		return aseguradora;
	}

	public void setAseguradora(String aseguradora) {
		this.aseguradora = aseguradora;
	}

	public Long getIndicadorPoliza() {
		return indicadorPoliza;
	}

	public void setIndicadorPoliza(Long indicadorPoliza) {
		this.indicadorPoliza = indicadorPoliza;
	}


	
	
}