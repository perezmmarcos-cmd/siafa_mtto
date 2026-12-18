package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Prospecto;

public class CotizacionBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private Prospecto access;
	private Cotizaciones cotiza;
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
	public Cotizaciones getCotiza() {
		return cotiza;
	}
	public void setCotiza(Cotizaciones cotiza) {
		this.cotiza = cotiza;
	}

}
