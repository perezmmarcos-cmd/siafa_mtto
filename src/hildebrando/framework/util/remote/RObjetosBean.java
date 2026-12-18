package hildebrando.framework.util.remote;

import java.util.List;

import finanmadrid.comun.dominio.CatalogosManejador;
import finanmadrid.comun.dominio.NombreValor;
import finanmadrid.persistencia.pojo.CatModulos;
import finanmadrid.persistencia.pojo.CatModulosId;
import finanmadrid.persistencia.pojo.CatSistemas;

public class RObjetosBean {
	
	private CatalogosManejador cat = new CatalogosManejador();
	
	public List<NombreValor> getModulos(int id)
	{
		return cat.lstModulo(new CatModulos(new CatModulosId(null, new CatSistemas(new Long(id),null)),null));		
	}
	
	public List<NombreValor> getPantallas(int id)
	{
		return cat.lstPantbyPropertyIn(new Long(id));	
	}
	
	public List<NombreValor> getObjetos(int id)
	{
		return cat.lstObjbyPropertyIn(new Long(id));
	}	

}
