package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.persistencia.DAO.EmpleosDAO;

@SuppressWarnings("unchecked")
public class EmpleosExtDAO extends EmpleosDAO {
	private static final Log log = LogFactory.getLog(EmpleosDAO.class);

	public Long maxId() 
	{
        log.debug("finding max idEmpleo ");
        try {
           String queryString = "select nvl(max(model.idEmpleo),0) + 1 as id from Empleos as model ";
           return (Long) getSession().createQuery(queryString).uniqueResult();
  		 
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;
        }
  	}
	
	public List findAll() 
	{
		log.debug("finding all Empleos instances");
		try {
			String queryString = "from Empleos";
			Query queryObject = getSession().createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

}
