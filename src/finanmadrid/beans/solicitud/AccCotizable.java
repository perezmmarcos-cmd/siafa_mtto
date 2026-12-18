package finanmadrid.beans.solicitud;

import finanmadrid.persistencia.pojo.Cotizaciones;
import finanmadrid.persistencia.pojo.Prospecto;

public interface AccCotizable 
{
	public boolean isPersiste();
	public void setPersiste(boolean persiste);
	public Cotizaciones getCotizacion();
	public void setCotizacion(Cotizaciones cotizacion);
	public Prospecto getMap();
	public void setMap(Prospecto map);

}
