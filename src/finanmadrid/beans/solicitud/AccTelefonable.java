package finanmadrid.beans.solicitud;

import finanmadrid.persistencia.pojo.Prospecto;
import finanmadrid.persistencia.pojo.Telefonos;

public interface AccTelefonable {
	public boolean isPersiste();
	public void setPersiste(boolean persiste);
	public Telefonos getTelefono();
	public void setTelefono(Telefonos telefono);
	public Prospecto getMap();
	public void setMap(Prospecto map);

}
