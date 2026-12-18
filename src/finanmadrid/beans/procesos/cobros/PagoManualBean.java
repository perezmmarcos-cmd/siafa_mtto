package finanmadrid.beans.procesos.cobros;

import finanmadrid.persistencia.pojo.Cobros;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.VwCobros;

public class PagoManualBean 
{
	private DetCobros detCobro;
	private Cobros cobro;
	private VwCobros vc;
	
	public DetCobros getDetCobro() {
		return detCobro;
	}
	public void setDetCobro(DetCobros detCobro) {
		this.detCobro = detCobro;
	}
	public Cobros getCobro() {
		return cobro;
	}
	public void setCobro(Cobros cobro) {
		this.cobro = cobro;
	}
	public VwCobros getVc() {
		return vc;
	}
	public void setVc(VwCobros vc) {
		this.vc = vc;
	}
}
