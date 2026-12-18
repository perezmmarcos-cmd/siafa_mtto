package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwAjustePagare;

@SuppressWarnings("unchecked")
public class VwAjustePagareExtDAO extends BaseHibernateDAO {
	
	/**
	 * vive en sesiones anidadas, hacer reingenieria
	 * @param oper
	 * @return
	 */
	public List<VwAjustePagare> findByOper(Object oper) {
		Query hql = getSession().createQuery("from VwAjustePagare where id.operaciones=:oper");
		hql.setParameter("oper", oper);
		return hql.list();
	}
}
