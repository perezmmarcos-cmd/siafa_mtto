package finanmadrid.persistencia.ext.dao;

import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;

public class CobrosAmortizacionExtDAO extends BaseHibernateDAO 
{
	
	public Long findNextRec(Object oper)
	{
		
		Session session = getSession();
		try {
			Query hql = getSession().createQuery("select max(id.amortizaciones.id.numeroRecibo)+1 from CobrosAmortizacion where " +
				"id.amortizaciones.id.operaciones=:oper");
			hql.setParameter("oper", oper);
			return (Long)hql.uniqueResult();
		} finally {
			session.close();
		}
	}
	
	
	
	

}
