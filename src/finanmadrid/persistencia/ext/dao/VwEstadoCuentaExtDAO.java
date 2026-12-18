package finanmadrid.persistencia.ext.dao;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.SqlVencidoOpera;
import finanmadrid.persistencia.pojo.VwEstadoCuenta;
public class VwEstadoCuentaExtDAO extends BaseHibernateDAO 
{
	/**
	 * sesiones anidadas, hay que hacer reingenieria
	 * @param oper
	 * @return
	 */
	public VwEstadoCuenta findById(Object oper)
	{
		return (VwEstadoCuenta) getSession().createSQLQuery(SourceSqlParameters.basePagosRDAO.getMessage("noVencido")).
			addEntity(VwEstadoCuenta.class).
			setParameter("oper", oper).
			uniqueResult();
	}
	
	public SqlVencidoOpera findSumVencido(Object oper)
	{
		Session session = HibernateSessionFactory.getSession();
		try {
			return (SqlVencidoOpera) session.createSQLQuery(SourceSqlParameters.basePagosRDAO.getMessage("sumVencido")).
			addEntity(SqlVencidoOpera.class).
			setParameter("oper", oper).
			//setParameter("dt", "to_date('" + Parser.shDate() + "','dd/mm/rrrr')").
			uniqueResult();
		} catch (Exception e) {
			// TODO: handle exception
		}finally {
			session.flush();
			session.close();
		}
		return null;
	}
	
}
