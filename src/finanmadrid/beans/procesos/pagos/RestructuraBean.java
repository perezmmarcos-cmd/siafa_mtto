package finanmadrid.beans.procesos.pagos;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import finanmadrid.beans.amortizador.AmortizadorBean;
import finanmadrid.persistencia.pojo.Amortizaciones;

public class RestructuraBean 
{
	private boolean end;
	private Date vence;
	private Double insoluto;
	private Amortizaciones amor;
	private Double mensual;
	private List<Amortizaciones> pagosDB;
	private Long pagosDel;
	private Long reciboPay;
	private AmortizadorBean bamor;
	
	public boolean isEnd() {
		return end;
	}
	public void setEnd(boolean end) {
		this.end = end;
	}
	public RestructuraBean()
	{
		end = false;
		insoluto = 0.0;
		mensual= 0.0;
		vence = null;
		amor = null;
		pagosDel = null;
		reciboPay = null;
		bamor = null;
		pagosDB= new ArrayList<Amortizaciones>();
	}
	public Long getReciboPay() {
		return reciboPay;
	}
	public void setReciboPay(Long reciboPay) {
		this.reciboPay = reciboPay;
	}
	public Amortizaciones getAmor() {
		return amor;
	}
	public void setAmor(Amortizaciones amor) {
		this.amor = amor;
	}
	public Double getInsoluto() {
		return insoluto;
	}
	public void setInsoluto(Double insoluto) {
		this.insoluto = insoluto;
	}
	public Double getMensual() {
		return mensual;
	}
	public void setMensual(Double mensual) {
		this.mensual = mensual;
	}
	public List<Amortizaciones> getPagosDB() {
		return pagosDB;
	}
	public void setPagosDB(List<Amortizaciones> pagosDB) {
		this.pagosDB = pagosDB;
	}
	public Long getPagosDel() {
		return pagosDel;
	}
	public void setPagosDel(Long pagosDel) {
		this.pagosDel = pagosDel;
	}
	public Date getVence() {
		return vence;
	}
	public void setVence(Date vence) {
		this.vence = vence;
	}
	public AmortizadorBean getBamor() {
		return bamor;
	}
	public void setBamor(AmortizadorBean bamor) {
		this.bamor = bamor;
	}
}
