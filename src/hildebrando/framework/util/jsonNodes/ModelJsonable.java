package hildebrando.framework.util.jsonNodes;

import finanmadrid.persistencia.pojo.CatModeloIdable;
import finanmadrid.persistencia.pojo.CatTipoVehiculo;

public interface ModelJsonable 
{
	public CatModeloIdable getId();
	public CatTipoVehiculo getCatTipoVehiculo();
}
