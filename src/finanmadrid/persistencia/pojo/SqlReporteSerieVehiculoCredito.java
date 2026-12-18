package finanmadrid.persistencia.pojo;

import java.io.Serializable;

@SuppressWarnings("serial")
public class SqlReporteSerieVehiculoCredito implements Serializable {
	
	private Long   idProsOper;
	private String numeroContrato;
	private String serie;
	private String fechaInicioContrato;
	private String fechaFinContrato;
	
	public SqlReporteSerieVehiculoCredito() {
		super();
	}
	
	public SqlReporteSerieVehiculoCredito(Long idProsOper,
			String numeroContrato, String serie, String fechaInicioContrato,
			String fechaFinContrato) {
		super();
		this.idProsOper = idProsOper;
		this.numeroContrato = numeroContrato;
		this.serie = serie;
		this.fechaInicioContrato = fechaInicioContrato;
		this.fechaFinContrato = fechaFinContrato;
	}
	
	
	public Long getIdProsOper() {
		return idProsOper;
	}
	public void setIdProsOper(Long idProsOper) {
		this.idProsOper = idProsOper;
	}
	public String getNumeroContrato() {
		return numeroContrato;
	}
	public void setNumeroContrato(String numeroContrato) {
		this.numeroContrato = numeroContrato;
	}
	public String getSerie() {
		return serie;
	}
	public void setSerie(String serie) {
		this.serie = serie;
	}
	public String getFechaInicioContrato() {
		return fechaInicioContrato;
	}
	public void setFechaInicioContrato(String fechaInicioContrato) {
		this.fechaInicioContrato = fechaInicioContrato;
	}
	public String getFechaFinContrato() {
		return fechaFinContrato;
	}
	public void setFechaFinContrato(String fechaFinContrato) {
		this.fechaFinContrato = fechaFinContrato;
	}
	
	
	
	
	
	
}
