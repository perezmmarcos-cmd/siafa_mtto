package finanmadrid.persistencia.DAO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatUsuarios;
import finanmadrid.persistencia.pojo.FmatfTBitacoraLogeo;

public class FmatfTBitacoraLogeoDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(FmatfTBitacoraLogeoDAO.class);

	
	public FmatfTBitacoraLogeo findbyUser(CatUsuarios user){
		log.debug("getting FmatfTBitacoraLogeo instance with id: " + user.getIdUsuario());
		Session session = HibernateSessionFactory.getSession();
		//Transaction tx = session.beginTransaction();
		try {
			FmatfTBitacoraLogeo instance = (FmatfTBitacoraLogeo) session.createSQLQuery("select bl.* from fmatf_t_bitacora_logeo bl "
																							+ "where bl.id_usuario =:id").
																							addEntity(FmatfTBitacoraLogeo.class).
																							setParameter("id", user.getIdUsuario()).uniqueResult();
			//tx.commit();
			return instance;
		} catch (RuntimeException re) {
			log.error("error al obtener FmatfTBitacoraLogeoDAO", re);
			//tx.rollback();
			throw re;
		}finally{
			session.flush();
			session.close();
		}
	}

	public void attachDirty(FmatfTBitacoraLogeo instance) {
		log.debug("attaching dirty FmatfTBitacoraLogeo instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}

	
}
