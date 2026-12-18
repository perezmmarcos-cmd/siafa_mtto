package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlConsultaMontoPorFechas implements Serializable {
	
	private Long   idOper;
	private Double montoDeuda;
	
	
	public SqlConsultaMontoPorFechas() {
		super();
	}


	public SqlConsultaMontoPorFechas(Long idOper, Double montoDeuda) {
		super();
		this.idOper = idOper;
		this.montoDeuda = montoDeuda;
	}


	public Long getIdOper() {
		return idOper;
	}


	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}


	public Double getMontoDeuda() {
		return montoDeuda;
	}


	public void setMontoDeuda(Double montoDeuda) {
		this.montoDeuda = montoDeuda;
	}
	
	
}