package finanmadrid.beans.activacion;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.ProspectoOperaciones;
import finanmadrid.persistencia.pojo.Vehiculos;

public class SeriesBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private Vehiculos vehi = null;
	private ProspectoOperaciones prosOper = null;
	
	public Vehiculos getVehi() {
		return vehi;
	}

	public void setVehi(Vehiculos vehiculos) {
		this.vehi = vehiculos;
	}

	public ProspectoOperaciones getProsOper() {
		return prosOper;
	}

	public void setProsOper(ProspectoOperaciones prosOper) {
		this.prosOper = prosOper;
	}
}
