package finanmadrid.beans.amortizador;

import java.util.Date;

import finanmadrid.comun.dominio.decora.AmortizaDeco;
import finanmadrid.comun.dominio.parser.Parser;

public class PagoBean {
	
	private int inx = 0;
	private double insol = 0.0;
	private double mensual = 0.0;
	private double amor = 0.0;
	private double inter = 0.0;
	private double iva = 0.0;
	private double extra = 0.0;
	private String strExtra = null;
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
	
	public String getStrFin() 
	{
		return Parser.shDate(fin);
	}
	public String getStrInit() 
	{
		return Parser.shDate(init);		 
	}
	
	public String getStrVence()
	{
		if(fin==null)
			return "";
		return Parser.shDate(AmortizaDeco.getExige(fin));
	}
	public String getStrExtra() {
		return strExtra;
	}
	public void setStrExtra(String strExtra) {
		this.strExtra = strExtra;
	}
	public double getInsol() {
		return insol;
	}
	public void setInsol(double insol) {
		this.insol = insol;
	}
	public int getInx() {
		return inx;
	}
	public void setInx(int inx) {
		this.inx = inx;
	}

}
