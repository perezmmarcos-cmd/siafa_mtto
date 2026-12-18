package hildebrando.framework.util.remote;
import java.util.List;

import finanmadrid.persistencia.ext.dao.CondicionesTarifaExtDAO;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;

public class RUtilsTarifasBean 
{
	public int getNumCondiciones(String tarifa)
	{
		int numCondiciones=0;
		CondicionesTarifaExtDAO handler = new CondicionesTarifaExtDAO();
		CondicionesTarifa  condTarifa = new CondicionesTarifa();
		condTarifa.setCatTarifas(new CatTarifas());
		condTarifa.getCatTarifas().setCveTarifa(new Long(tarifa));
		List<CondicionesTarifa> lstCondiciones = handler.findByCveTar(condTarifa);
		if (lstCondiciones != null)
			numCondiciones=lstCondiciones.size(); 
		return numCondiciones;
	}
}
