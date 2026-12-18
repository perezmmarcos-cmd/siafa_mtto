package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.persistencia.DAO.ProspectosMoralesDAO;
import finanmadrid.persistencia.pojo.ProspectosMorales;

public class ProspectosMoralesExtDAO extends ProspectosMoralesDAO 
{
	private static final Log log = LogFactory.getLog(ProspectosMoralesDAO.class);
	/**
	 * Regresa el ultimo id +1 de la entidad ProspectosMorales
	 * 
	 * @return
	 */
    public int maxIdProspectoMorales()
    {
    	try {
    		String queryString = "select nvl(max(idProsMoral),0) + 1 from ProspectosMorales";
	        Query queryObject = getSession().createQuery(queryString);			 
			return ((Long) queryObject.uniqueResult()).intValue();
	    } catch (RuntimeException re) {
	        log.error("find by property name failed", re);
	        throw re;
	    }
    } 
    
    /**
     * 
     * @param session
     * @return
     */
    public int maxIdProspectoMorales(Session session)
    {
    	try {
    		String queryString = "select nvl(max(idProsMoral),0) + 1 from ProspectosMorales";
	        Query queryObject = session.createQuery(queryString);			 
			return ((Long) queryObject.uniqueResult()).intValue();
	    } catch (RuntimeException re) {
	        log.error("find by property name failed", re);
	        throw re;
	    }
    }
    
    /**
     * Guarba o Actualiza un ProspectosMorales
     */
    public void attachDirty(ProspectosMorales prospectoMoral){
    	if (prospectoMoral.getIdProsMoral() == null){
    		prospectoMoral.setIdProsMoral(new Long(maxIdProspectoMorales()));
    	}
    	try{
    		super.attachDirty(prospectoMoral);
    	} catch (RuntimeException e){
    		throw e;
    	}
    }
    
    /**
     * Inserta o Actualiza un ProspectosMorales
     * 
     * @param prospectoMoral
     * @param session
     */
    public void attachDirty(ProspectosMorales prospectoMoral, Session session){
    	if (prospectoMoral.getIdProsMoral() == null){
    		prospectoMoral.setIdProsMoral(new Long(maxIdProspectoMorales()));
    	}
    	log.debug("attaching dirty ProspectosMorales instance");
		try {
			session.saveOrUpdate(prospectoMoral);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
    }
}
