package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.EmpresaCarteraSubzona;

@SuppressWarnings("unchecked")
public class EmpresaCarteraSubzonaExtDAO extends BaseHibernateDAO {
	
	private static final Log log = LogFactory.getLog(EmpresaCarteraSubzonaExtDAO.class);
	
	public List<EmpresaCarteraSubzona> findByCarteEdoCd(Object carte, Object edo, Object cd)
	{
		SQLQuery sql = getSession().createSQLQuery(
			"select * from EMPRESA_CARTERA_SUBZONA where id_Cartera=:carte and cve_estado=:edo and cve_ciudad=:cd");
		sql.setParameter("carte", carte);
		sql.setParameter("edo", edo);
		sql.setParameter("cd", cd);
		return sql.addEntity(EmpresaCarteraSubzona.class).list();
	}
	
	
	public List<EmpresaCarteraSubzona> findByProperty(String propertyName, Object value) {
		log.debug("finding EmpresaCarteraSubzona instance with property: " + propertyName + ", value: " + value);
		try {
			String queryString = "from EmpresaCarteraSubzona as model where model." + propertyName + "=:val";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("val", value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
}
