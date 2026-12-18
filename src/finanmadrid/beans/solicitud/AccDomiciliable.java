package finanmadrid.beans.solicitud;

import finanmadrid.persistencia.pojo.Domicilios;
import finanmadrid.persistencia.pojo.Prospecto;

public interface AccDomiciliable {
	public boolean isPersiste();
	public void setPersiste(boolean persiste);
	public Domicilios getDomicilio();
	public void setDomicilio(Domicilios domicilio);
	public Prospecto getMap();
	public void setMap(Prospecto map);
}
