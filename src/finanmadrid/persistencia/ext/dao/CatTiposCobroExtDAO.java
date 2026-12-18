package finanmadrid.persistencia.ext.dao;

import java.util.Collection;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatTiposCobro;


@SuppressWarnings("unchecked")
public class CatTiposCobroExtDAO extends BaseHibernateDAO
{	
	public List<CatTiposCobro> findCollectionIn(String propertyName, Collection restricciones) {
		Session session = getSession();
		try {
			Criteria cite = getSession().createCriteria(CatTiposCobro.class);
			if(restricciones != null && propertyName != null ){
				cite.add(Expression.in(propertyName, restricciones));
			}
			return cite.list();
		} finally {
			session.close();
		}
	}

}
