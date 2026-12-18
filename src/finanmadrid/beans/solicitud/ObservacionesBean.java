package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.ObservacionOperaciones;
import finanmadrid.persistencia.pojo.Prospecto;

public class ObservacionesBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private Prospecto access;
	private ObservacionOperaciones observa;
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
	public ObservacionOperaciones getObserva() {
		return observa;
	}
	public void setObserva(ObservacionOperaciones observa) {
		this.observa = observa;
	}
}
