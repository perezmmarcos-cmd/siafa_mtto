package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.RelDatosPerNivDomicilios;

@SuppressWarnings("unchecked")
public class RelDatosPerNivDomiciliosExtDAO extends BaseHibernateDAO {

	private static final Log log = LogFactory.getLog(RelDatosPerNivDomiciliosExtDAO.class);
	
	public List<RelDatosPerNivDomicilios> findBy(RelDatosPerNivDomicilios find) {
		Criteria cite = getSession().createCriteria(RelDatosPerNivDomicilios.class);
		if (find != null) {
			if (find.getId().getDatosPerNiveles() != null)
				cite.add(Expression.eq("id.datosPerNiveles", find.getId().getDatosPerNiveles()));
		}

		return cite.list();
	}
	public void attachDirty(RelDatosPerNivDomicilios instance) {
		log.debug("attaching dirty RelDatosPerNivDomicilios instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}
