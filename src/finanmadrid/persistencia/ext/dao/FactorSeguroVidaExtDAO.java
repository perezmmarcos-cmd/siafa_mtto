package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FactorSeguroVida;

@SuppressWarnings("unchecked")
public class FactorSeguroVidaExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(FactorSeguroVidaExtDAO.class);

	public List<FactorSeguroVida> findByPA(Long age, Long plazo) {
		log.info("finding FactorSeguroVida instance with: " + age + " & " + plazo);
		try {
			String queryString = "from FactorSeguroVida as model where model.id.edad=:ag and model.id.plazo=:pl";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("ag", age);
			queryObject.setParameter("pl", plazo);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
}
