package finanmadrid.persistencia.ext.dao;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.criterion.Expression;

import finanmadrid.persistencia.DAO.ProspectosFisicosDAO;
import finanmadrid.persistencia.pojo.ProspectosFisicos;

public class ProspectosFisicosExtDAO extends ProspectosFisicosDAO 
{
    private static final Log log = LogFactory.getLog(ProspectosFisicosDAO.class);
    
    public Long maxIdAccesorio()
    {
    	log.debug("finding maxId ProspectosFisicos");
		try {
			String queryString = "Select nvl(max(model.id),0) + 1 from ProspectosFisicos as model";
			Query queryObject = getSession().createQuery(queryString);
			return (Long)queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
    }
       
    public int maxIdProspectoFisico()
    {
    	log.debug("finding maxId ProspectosFisicos");
		try {
			String queryString = "Select nvl(max(model.id),0) + 1 from ProspectosFisicos as model";
			Query queryObject = getSession().createQuery(queryString);
			return ((Long)queryObject.uniqueResult()).intValue();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
     }

	
	public ProspectosFisicos findById(ProspectosFisicos persistentInstance) {
		log.debug("finding ProspectosFisicos instance by Id");
		if (persistentInstance != null && persistentInstance.getIdProsFisico() != null) {
			try {
				Criteria crit = getSession().createCriteria(ProspectosFisicos.class);
				crit.add(Expression.eq("idProsFisico", persistentInstance.getIdProsFisico()));
				return (ProspectosFisicos) crit.uniqueResult();
			} catch (RuntimeException re) {
				log.error("find by example failed", re);
				throw re;
			}
		}
		return null;
	}
	
	
	public void attachDirty(ProspectosFisicos instance) {
		try {
//			if (instance.getIdProsFisico() == null){
//				instance.setIdProsFisico(maxIdAccesorio());
//			}
			super.attachDirty(instance);
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	
	
	
	
	
}
