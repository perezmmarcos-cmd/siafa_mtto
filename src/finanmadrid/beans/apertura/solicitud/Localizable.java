package finanmadrid.beans.apertura.solicitud;

import java.util.List;

import finanmadrid.beans.solicitud.AccTelefonable;
import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;

public interface Localizable 
{
	public List<DomiciliosExt> getDoms();
	public List<TelefonosExt> getTels();
	public List<AccTelefonable> getAccTeles();
}
