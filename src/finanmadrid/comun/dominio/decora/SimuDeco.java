package finanmadrid.comun.dominio.decora;

import finanmadrid.beans.consulta.SimuladorPagosBean;
import finanmadrid.persistencia.ext.dao.CatTipoAplicacionCobroExtDAO;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;

public class SimuDeco 
{
	public static String getTipo(SimuladorPagosBean vo)
	{
		if(vo.getTipo() == null)
			return "";
		CatTipoAplicacionCobroExtDAO tdao = new CatTipoAplicacionCobroExtDAO();
		CatTipoAplicacionCobro t = tdao.findById(vo.getTipo().getTipo());
		return t.getDescripcion();
	}
	
}
