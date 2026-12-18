package finanmadrid.persistencia.ext.dao;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.VwProsDeposDom;

public class VwProsDeposDomExtDAO extends BaseHibernateDAO //VwProsDeposDomDAO 
{
	public VwProsDeposDom findById(Object idProsOper)
	{
		return (VwProsDeposDom) getSession().createSQLQuery(SourceSqlParameters.depositarioRDAO.getMessage("deposDom")).
			addEntity(VwProsDeposDom.class).
			setParameter("ipo", idProsOper).uniqueResult();
	}
}
