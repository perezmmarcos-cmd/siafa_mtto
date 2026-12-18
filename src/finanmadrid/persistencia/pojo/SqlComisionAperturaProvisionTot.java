package finanmadrid.persistencia.pojo;

import java.util.Date;

/**
 * 
 * @author amarroqu
 *
 */
public class SqlComisionAperturaProvisionTot {
	private Long idOper;
	private Long idPeriodo;
	private Long idTransaccion;
	private Double pendiente;
	private Double ivaPendiente;
	private Date fechaInicial;
	private Date fechaFinal;
	

	public Date getFechaInicial() {
		return fechaInicial;
	}
	public void setFechaInicial(Date fechaInicial) {
		this.fechaInicial = fechaInicial;
	}
	public Date getFechaFinal() {
		return fechaFinal;
	}
	public void setFechaFinal(Date fechaFinal) {
		this.fechaFinal = fechaFinal;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Long getIdPeriodo() {
		return idPeriodo;
	}
	public void setIdPeriodo(Long idPeriodo) {
		this.idPeriodo = idPeriodo;
	}
	public Long getIdTransaccion() {
		return idTransaccion;
	}
	public void setIdTransaccion(Long idTransaccion) {
		this.idTransaccion = idTransaccion;
	}
	public Double getPendiente() {
		return pendiente;
	}
	public void setPendiente(Double pendiente) {
		this.pendiente = pendiente;
	}
	public Double getIvaPendiente() {
		return ivaPendiente;
	}
	public void setIvaPendiente(Double ivaPendiente) {
		this.ivaPendiente = ivaPendiente;
	}
	
	
	
}
