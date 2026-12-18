package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.SqlAmortizaciones;

@SuppressWarnings("unchecked")
public class BasePagosExtDAO extends BaseHibernateDAO {

	/**
	 * Codigo: memoria rota
	 * 
	 * @param oper
	 * @return
	 */
	public List<SqlAmortizaciones> mkAmortizaOper(Object oper) {
		Session session = getSession();
		try {
			return session.createSQLQuery(SourceSqlParameters.basePagosRDAO.getMessage("amortiza") + " order by a.numero_recibo ").addEntity(SqlAmortizaciones.class).setParameter("oper", oper)
					.list();	
		} finally {
			session.close();
		}
	}
}
