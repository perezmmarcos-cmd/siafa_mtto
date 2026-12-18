package finanmadrid.persistencia.ext.dao;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.SqlDetalle;

public class SqlCobrosExtDAO extends BaseHibernateDAO 
{
	
	/**
	 * tiene sesiones anidadas hay que hacer reingenieria
	 * @param idOper
	 * @return
	 */
	public SqlDetalle findDetById(Long idOper)
	{
		return (SqlDetalle) getSession().createSQLQuery(SourceSqlParameters.cobrosRDAO.getMessage("cobrosDetalle")).
			addEntity(SqlDetalle.class).
			setParameter("oper", idOper).
			uniqueResult();
	}
}
