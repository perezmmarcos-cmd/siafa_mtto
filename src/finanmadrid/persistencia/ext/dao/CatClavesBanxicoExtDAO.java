package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatClavesBanxico;

public class CatClavesBanxicoExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatClavesBanxicoExtDAO.class);

	/**
	 * Codigo: memoria rota
	 * 
	 * @param cvetipo
	 * @return
	 */
    @SuppressWarnings("unchecked")
	public List<CatClavesBanxico> findByCveTipo(Long cvetipo)
    {
     log.debug("finding CveCd by CatClavesBanxico instance with property: " + cvetipo);
     Session session = getSession();
        try {
           String queryString = "from CatClavesBanxico as model " +
           "where model.catTiposBanxico.cveTipoBanxico=:cvetipo";
           Query queryObject = session.createQuery(queryString);
           queryObject.setParameter("cvetipo", cvetipo);
     
           return (List<CatClavesBanxico>) queryObject.list();
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;
        } finally {
			session.close();
		}
    }

}
