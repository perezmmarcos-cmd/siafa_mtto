package finanmadrid.beans.procesos.cobros;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Operaciones;

public class CalculaLiquidacionBean implements ValueObject 
{	
	private static final long serialVersionUID = 1L;
	private Operaciones operaciones;

	public Operaciones getOperaciones() {
		return operaciones;
	}

	public void setOperaciones(Operaciones operaciones) {
		this.operaciones = operaciones;
	}

}
