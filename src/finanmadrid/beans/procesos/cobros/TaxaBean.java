package finanmadrid.beans.procesos.cobros;

import finanmadrid.beans.procesos.pagos.RestructuraBean;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.Operaciones;

public class TaxaBean extends RestructuraBean 
{
	private Double mensualNow;
	private Amortizaciones amortiza;
	private Operaciones oper;
	
	public Amortizaciones getAmortiza() {
		return amortiza;
	}
	public void setAmortiza(Amortizaciones amortiza) {
		this.amortiza = amortiza;
	}
	public Operaciones getOper() {
		return oper;
	}
	public void setOper(Operaciones oper) {
		this.oper = oper;
	}
	
	public Double getMensualNow() {
		return mensualNow;
	}
	public void setMensualNow(Double mensualNow) {
		this.mensualNow = mensualNow;
	}
}
