package finanmadrid.beans.operaciones;

import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.SaldosImpagados;
import finanmadrid.persistencia.pojo.SeguimientosVehiculo;

public class ChangeStatusBean 
{
	private ProspectoOperaciones prospectoOperaciones;
	private SeguimientosVehiculo sigue;
	private SaldosImpagados saldosOut;
	//private CatStatusOperacion status;

	public ProspectoOperaciones getProspectoOperaciones() {
		return prospectoOperaciones;
	}

	public void setProspectoOperaciones(ProspectoOperaciones prospectoOperaciones) {
		this.prospectoOperaciones = prospectoOperaciones;
	}

	public SeguimientosVehiculo getSigue() {
		return sigue;
	}

	public void setSigue(SeguimientosVehiculo sigue) {
		this.sigue = sigue;
	}

	public SaldosImpagados getSaldosOut() {
		return saldosOut;
	}

	public void setSaldosOut(SaldosImpagados saldosOut) {
		this.saldosOut = saldosOut;
	}
}
