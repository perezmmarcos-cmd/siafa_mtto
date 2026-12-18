package finanmadrid.forms.apertura.cotizador;

import hildebrando.framework.util.Fechas;

import java.util.Date;

public class Pago 
{
	private double mensual = 0.0;
	private double amor = 0.0;
	private double inter = 0.0;
	private double iva = 0.0;
	private double extra = 0.0;
	
	private Date init = null;
	private Date fin = null;
	public double getAmor() {
		return amor;
	}
	public void setAmor(double amor) {
		this.amor = amor;
	}
	public double getExtra() {
		return extra;
	}
	public void setExtra(double extra) {
		this.extra = extra;
	}
	public Date getFin() {
		return fin;
	}
	public void setFin(Date fin) {
		this.fin = fin;
	}
	public Date getInit() {
		return init;
	}
	public void setInit(Date init) {
		this.init = init;
	}
	public double getInter() {
		return inter;
	}
	public void setInter(double inter) {
		this.inter = inter;
	}
	public double getIva() {
		return iva;
	}
	public void setIva(double iva) {
		this.iva = iva;
	}
	public double getMensual() {
		return mensual;
	}
	public void setMensual(double mensual) {
		this.mensual = mensual;
	}
	
	public String getStrFin() {
		return Fechas.strFormateaFecha(fin, "dd/mm/yyyy", false);
	}
	public String getStrInit() {
		return Fechas.strFormateaFecha(init, "dd/mm/yyyy", false);
	}
}
