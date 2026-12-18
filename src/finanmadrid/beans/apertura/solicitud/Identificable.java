package finanmadrid.beans.apertura.solicitud;

import java.util.List;

import finanmadrid.persistencia.ext.pojo.DomiciliosExt;
import finanmadrid.persistencia.ext.pojo.TelefonosExt;

public interface Identificable {
	public List<DomiciliosExt> getCatDom();
	public List<TelefonosExt> getCatTele();
	public DomiciliosExt getDomStatus(String st);
}
