package finanmadrid.beans.procesos.pagos;

import java.util.List;

import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.VwRecibosPendientes;

public class TraspasoBean 
{	
	private List<Amortizaciones> toVigE;
	private List<Amortizaciones> toVigNE;
	private Amortizaciones last;
	//private VwRecibosPendientes last;
	private List<VwRecibosPendientes> recs;
	
	public Amortizaciones getLast() {
		return last;
	}
	public void setLast(Amortizaciones last) {
		this.last = last;
	}
	public List<VwRecibosPendientes> getRecs() {
		return recs;
	}
	public void setRecs(List<VwRecibosPendientes> recs) {
		this.recs = recs;
	}
	public List<Amortizaciones> getToVigE() {
		return toVigE;
	}
	public void setToVigE(List<Amortizaciones> toVigE) {
		this.toVigE = toVigE;
	}
	public List<Amortizaciones> getToVigNE() {
		return toVigNE;
	}
	public void setToVigNE(List<Amortizaciones> toVigNE) {
		this.toVigNE = toVigNE;
	}
}
