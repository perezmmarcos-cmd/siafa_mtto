package finanmadrid.persistencia.pojo;

import java.io.Serializable;

public class SqlVencidoOpera implements Serializable
{
	private static final long serialVersionUID = 1L;
	
	private Long idOper;
	private double vencidoAmortiza;
	private double vencidoInteres;
	private double vencidoIva;
	
	public double getVencidoAmortiza() {
		return vencidoAmortiza;
	}
	public void setVencidoAmortiza(double vencidoAmortiza) {
		this.vencidoAmortiza = vencidoAmortiza;
	}
	public double getVencidoInteres() {
		return vencidoInteres;
	}
	public void setVencidoInteres(double vencidoInteres) {
		this.vencidoInteres = vencidoInteres;
	}
	public double getVencidoIva() {
		return vencidoIva;
	}
	public void setVencidoIva(double vencidoIva) {
		this.vencidoIva = vencidoIva;
	}
	public Long getIdOper() {
		return idOper;
	}
	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
}
