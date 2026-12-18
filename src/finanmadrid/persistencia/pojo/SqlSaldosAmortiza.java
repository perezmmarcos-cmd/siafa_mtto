package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlSaldosAmortiza implements Serializable 
{
	private static final long serialVersionUID = 1L;
	
	private Long idOper;
	private Double saldoInsoluto;
	private Double vencido;
	private Double noDevengado;
	private Double pendiente;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Double getSaldoInsoluto() {
		return saldoInsoluto;
	}
	public void setSaldoInsoluto(Double saldoInsoluto) {
		this.saldoInsoluto = saldoInsoluto;
	}
	public Double getVencido() {
		return vencido;
	}
	public void setVencido(Double vencido) {
		this.vencido = vencido;
	}
	public Double getNoDevengado() {
		return noDevengado;
	}
	public void setNoDevengado(Double noDevengado) {
		this.noDevengado = noDevengado;
	}
	public Double getPendiente() {
		return pendiente;
	}
	public void setPendiente(Double pendiente) {
		this.pendiente = pendiente;
	}
}
