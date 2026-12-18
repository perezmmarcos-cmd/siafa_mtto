package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VariantesConfianza;

@SuppressWarnings("unchecked")
public class VariantesConfianzaExtDAO extends BaseHibernateDAO 
{
	private static final Log log = LogFactory.getLog(VariantesConfianzaExtDAO.class);

	/**
	 * anidado en varias sesiones, hay que hacer reingenieria
	 * @param value
	 * @return
	 */
	public List<VariantesConfianza> findByCot(Object value) {
		log.debug("finding VariantesConfianza instance with: " + value);
		try {
			String queryString = "from VariantesConfianza as model where model.cotizaciones=:cot";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("cot", value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	public VariantesConfianza findById2(java.lang.Long id) {
		log.debug("getting VariantesConfianza instance with id: " + id);
		
		VariantesConfianza instance = new VariantesConfianza(); 
		
		org.hibernate.Session ses = getSession();
		ses.beginTransaction();
		
		try {
			instance = (VariantesConfianza)  ses.get("finanmadrid.persistencia.pojo.VariantesConfianza", id);
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}finally{
			ses.close();	
		}

		return instance;
	}
	public VariantesConfianza findById(java.lang.Long id) {
		log.debug("getting VariantesConfianza instance with id: " + id);
		try {
			VariantesConfianza instance = (VariantesConfianza) getSession()
					.get("finanmadrid.persistencia.pojo.VariantesConfianza", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
}
