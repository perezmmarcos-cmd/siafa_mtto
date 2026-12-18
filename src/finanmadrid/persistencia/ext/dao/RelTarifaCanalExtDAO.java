package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaCanal;

@SuppressWarnings("unchecked")
public class RelTarifaCanalExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(RelTarifaCanalExtDAO.class);

	public List<RelTarifaCanal> findCanalesDisp(CatTarifas find) {
		log.debug("finding CatCanales instance with: ");
		try {
			String queryString = "from RelTarifaCanal RT where RT.id.catTarifas=:catTar) " + "order by model.nombre";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("catTar", find);
			return (List<RelTarifaCanal>) queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<RelTarifaCanal> findTarifaCanalById(Long idCanal) {
		log.debug("finding TarifaCanal instance with: ");
		try {
			getSession().flush();
			getSession().clear();
			String queryString = "from RelTarifaCanal RT where RT.id.catCanales.cveCanal=" + idCanal;
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<RelTarifaCanal> findTarifaNoAsigCanalById(Long idCanal) {
		log.debug("finding TarifaCanal instance with: ");
		try {
			String queryString = "from RelTarifaCanal RT where RT.id.catTarifas.cveTarifa not in (select distinct(TU.id.catTarifas.cveTarifa) from RelTarifaCanal TU where TU.id.catCanales.cveCanal=" + idCanal + ")";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<RelTarifaCanal> findAllTarifaCanal() {
		log.debug("finding TarifaCanal instance with: ");
		try {
			String queryString = "from RelTarifaCanal";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

}
