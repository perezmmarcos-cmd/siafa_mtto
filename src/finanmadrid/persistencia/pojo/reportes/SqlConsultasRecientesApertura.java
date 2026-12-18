package finanmadrid.persistencia.pojo.reportes;

import java.io.Serializable;
import java.util.Date;

@SuppressWarnings("serial")
public class SqlConsultasRecientesApertura implements Serializable {

	private Long   identificador;
	private Long   idProsOper;
	private Double limiteCredito;
	private String fechaApertura;
	private Date   fechaAperturaDate;

	public SqlConsultasRecientesApertura(Long identificador, Long idProsOper,
			Double limiteCredito, String fechaApertura, Date fechaAperturaDate) {
		super();
		this.identificador = identificador;
		this.idProsOper = idProsOper;
		this.limiteCredito = limiteCredito;
		this.fechaApertura = fechaApertura;
		this.fechaAperturaDate = fechaAperturaDate;
	}

	public SqlConsultasRecientesApertura() {
		super();
		// TODO Auto-generated constructor stub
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

	public Double getLimiteCredito() {
		return limiteCredito;
	}

	public void setLimiteCredito(Double limiteCredito) {
		this.limiteCredito = limiteCredito;
	}

	public String getFechaApertura() {
		return fechaApertura;
	}

	public void setFechaApertura(String fechaApertura) {
		this.fechaApertura = fechaApertura;
	}

	public Date getFechaAperturaDate() {
		return fechaAperturaDate;
	}

	public void setFechaAperturaDate(Date fechaAperturaDate) {
		this.fechaAperturaDate = fechaAperturaDate;
	}
	
	
	
	
	
	
	
}
