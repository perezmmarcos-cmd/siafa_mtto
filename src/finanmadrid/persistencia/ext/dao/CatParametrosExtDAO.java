package finanmadrid.persistencia.ext.dao;

import finanmadrid.persistencia.DAO.CatParametrosDAO;
import finanmadrid.persistencia.pojo.CatParametros;

public class CatParametrosExtDAO extends CatParametrosDAO{
	
	public CatParametros findParam(String param){
		return (CatParametros) getSession().
			createSQLQuery(" SELECT * from cat_parametros where descripcion = '"+ param +"' ").
			addEntity(CatParametros.class).
			uniqueResult();
	}

}
