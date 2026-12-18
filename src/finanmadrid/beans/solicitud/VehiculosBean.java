package finanmadrid.beans.solicitud;

import finanmadrid.bo.VO.ValueObject;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.Vehiculos;

public class VehiculosBean implements ValueObject 
{
	private static final long serialVersionUID = 1L;
	private Prospecto access;
	private Vehiculos vehiculo;
	public Prospecto getAccess() {
		return access;
	}
	public void setAccess(Prospecto access) {
		this.access = access;
	}
	public Vehiculos getVehiculo() {
		return vehiculo;
	}
	public void setVehiculo(Vehiculos vehiculo) {
		this.vehiculo = vehiculo;
	}
}
