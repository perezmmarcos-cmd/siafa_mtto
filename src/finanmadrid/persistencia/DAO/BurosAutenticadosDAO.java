package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.BurosAutenticados;

/**
 * Data access object (DAO) for domain model class BurosAutenticados.
 * 
 * @see finanmadrid.persistencia.pojo.BurosAutenticados
 * @author MyEclipse Persistence Tools
 */
public class BurosAutenticadosDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(BurosAutenticadosDAO.class);
	// property constants
	public static final String AUD_USUARIO = "audUsuario";

	public void save(BurosAutenticados transientInstance) {
		log.debug("saving BurosAutenticados instance");
		try {
			getSession().save(transientInstance);
			log.debug("save successful");
		} catch (RuntimeException re) {
			log.error("save failed", re);
			throw re;
		}
	}
	
	public BurosAutenticados findById(java.lang.Long id) {
		log.debug("getting BurosAutenticados instance with id: " + id);
		try {
			BurosAutenticados instance = (BurosAutenticados) getSession().get(
					"finanmadrid.persistencia.pojo.BurosAutenticados", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
}