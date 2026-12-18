package finanmadrid.persistencia.ext.dao;

import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.PlazosMaximos;

public class PlazosMaximosExtDAO extends BaseHibernateDAO {

	public PlazosMaximos findByCveTarifa(PlazosMaximos instance) {
		try {
			Query hql = getSession().createQuery("from PlazosMaximos where cveTarifa=:cveTar and modelo=:vModelo");
			hql.setParameter("cveTar", instance.getCveTarifa());
			hql.setParameter("vModelo", instance.getModelo());
			return (PlazosMaximos) hql.uniqueResult();
		} catch (RuntimeException re) {
			throw re;
		}
	}
}
