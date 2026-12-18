package finanmadrid.beans.solicitud;
import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.Vehiculos;

public interface AccVehiculable 
{
	public boolean isPersiste();
	public void setPersiste(boolean persiste);
	public Vehiculos getVehiculo();
	public void setVehiculo(Vehiculos vehiculo);
	public Prospecto getMap();
	public void setMap(Prospecto map);
}
