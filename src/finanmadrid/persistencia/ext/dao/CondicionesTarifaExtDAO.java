package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;

@SuppressWarnings("unchecked")
public class CondicionesTarifaExtDAO extends BaseHibernateDAO  {
	private static final Log log = LogFactory.getLog(CondicionesTarifaExtDAO.class);

	public List<Object[]> findRange(Long value) {
		log.debug("finding CondicionesTarifa instance with: " + value);
		try {
			Query hql = getSession().createQuery("select max(plazoFinal), min(plazoInicial) from CondicionesTarifa where catTarifas.cveTarifa=:tar");
			hql.setParameter("tar", value);
			return hql.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public CondicionesTarifa findMonth(Long value, Long idTar) {
		log.debug("finding CondicionesTarifa instance with: " + value + " and tarifa: " + idTar);
		try {
			Query hql = getSession().createQuery("from CondicionesTarifa where catTarifas.cveTarifa=:tar and :pla between plazoInicial and plazoFinal");
			hql.setParameter("tar", idTar);
			hql.setParameter("pla", value);
			return (CondicionesTarifa) hql.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<CondicionesTarifa> findByCveTar(CondicionesTarifa instance) {
		log.debug("finding CondicionesTarifa instance with " + instance);
		try {
			Query hql = getSession().createQuery("from CondicionesTarifa where catTarifas.cveTarifa=:idTar");
			hql.setParameter("idTar", instance.getCatTarifas().getCveTarifa());
			return hql.list();
		} catch (RuntimeException re) {
			log.error("find by CondicionesTarifa failed", re);
			throw re;
		}
	}

	/**
	 * Código: memoria rota
	 * 
	 */
	public Long maxTarifa() {
		Session session = HibernateSessionFactory.getSession();
		try {
			session.clear();
			return (Long) session.createQuery("select nvl(max(idCondicion),0) + 1 from CondicionesTarifa").uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}		
		finally {
			session.close();
		}
	}
}
