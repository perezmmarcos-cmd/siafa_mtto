package finanmadrid.beans.cobranza;

import finanmadrid.persistencia.pojo.AccionesCobranza;
import finanmadrid.persistencia.pojo.RelDetalleCartera;

public class NextReverBean 
{
	private AccionesCobranza nextRever;
	private RelDetalleCartera cartera;
	
	public RelDetalleCartera getCartera() {
		return cartera;
	}
	public void setCartera(RelDetalleCartera cartera) {
		this.cartera = cartera;
	}
	public AccionesCobranza getNextRever() {
		return nextRever;
	}
	public void setNextRever(AccionesCobranza nextRever) {
		this.nextRever = nextRever;
	}
}
