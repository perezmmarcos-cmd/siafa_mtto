package finanmadrid.beans.consulta;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.VwClientesProspecto;

public class ConsultaObservBean implements ValueObject
{
	private static final long serialVersionUID = 1L;
	private Operaciones Operaciones;
	
	private VwClientesProspecto vwClientesProspecto;
	
	public Operaciones getOperaciones() {
		return Operaciones;
	}
	public void setOperaciones(Operaciones operaciones) {
		Operaciones = operaciones;
	}
	public VwClientesProspecto getVwClientesProspecto() {
		return vwClientesProspecto;
	}
	public void setVwClientesProspecto(VwClientesProspecto vwClientesProspecto) {
		this.vwClientesProspecto = vwClientesProspecto;
	}

	
	
	
}
