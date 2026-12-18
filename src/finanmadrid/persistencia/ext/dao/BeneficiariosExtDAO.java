package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.Beneficiarios;

public class BeneficiariosExtDAO extends BaseHibernateDAO 
{
	private static final Log log = LogFactory.getLog(BeneficiariosExtDAO.class);

	/***
	 * Usada en SeguroVidaManejador dentro de una transaccion que cierra sesion
	 * 
	 * @return
	 */
	public Long maxIdAccesorio() {
        try {
            String queryString = "select nvl(max(idBeneficiario),0) + 1 from Beneficiarios";
            Query queryObject = getSession().createQuery(queryString);
            return (Long) queryObject.uniqueResult();
         } catch (RuntimeException re) {
            log.error("find by property name failed", re);
            throw re;
         }
	}
	
	public Beneficiarios findById(java.lang.Long id) {
		log.debug("getting Beneficiarios instance with id: " + id);
		try {
			Beneficiarios instance = (Beneficiarios) getSession().get(
					"finanmadrid.persistencia.pojo.Beneficiarios", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public void attachDirty(Beneficiarios instance) {
		log.debug("attaching dirty Beneficiarios instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

}
