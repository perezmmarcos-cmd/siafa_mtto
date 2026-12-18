package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlDetalle implements Serializable 
{
	private static final long serialVersionUID = 1L;
	private Long idOper;
	private Double amortizado;
	private Double insoluto;
	private Double vencido;
	
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	public Double getAmortizado() {
		return amortizado;
	}
	public void setAmortizado(Double amortizado) {
		this.amortizado = amortizado;
	}
	public Double getInsoluto() {
		return insoluto;
	}
	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}
	public Double getVencido() {
		return vencido;
	}
	public void setVencido(Double vencido) {
		this.vencido = vencido;
	}
}
