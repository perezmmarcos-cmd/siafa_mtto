package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaVariante;

@SuppressWarnings("unchecked")
public class RelTarifaVarianteExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(RelTarifaVarianteExtDAO.class);

	public List<RelTarifaVariante> findByIdTar(RelTarifaVariante value) {
		log.debug("finding RelTarifaVariante instance with: " + value);
		try {
			String queryString = "from RelTarifaVariante as model where model.id.cveTarifa =:tar";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("tar", value.getId().getCveTarifa());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<RelTarifaVariante> findVarCond(RelTarifaVariante value) {
		log.debug("finding RelTarifaVariante instance with: " + value);
		try {
			String queryString = "from RelTarifaVariante as model where model.id.cveTarifa =:tar";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("tar", value.getId().getCveTarifa());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public boolean findByIdTarVar(RelTarifaVariante value) {
		log.debug("finding RelTarifaVariante instance with: " + value);
		try {
			String queryString = "from RelTarifaVariante as model where model.id.cveTarifa =:tar and " + " model.id.catVariantes.idVariante =:var";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("tar", value.getId().getCveTarifa());
			queryObject.setParameter("var", value.getId().getCatVariantes().getIdVariante());
			if (queryObject.list() != null && queryObject.list().size() > 0)
				return true;
			return false;
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
}
