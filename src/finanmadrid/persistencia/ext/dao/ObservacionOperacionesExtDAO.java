package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.SQLQuery;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;

public class ObservacionOperacionesExtDAO extends BaseHibernateDAO 
{
	private static final Log log = LogFactory.getLog(ObservacionOperacionesExtDAO.class);
	
	public Long maxId() {
        log.debug("finding max idObservacionOperacion ");
        try {
           String queryString = "select nvl(max(model.idObservacionOperacion),0) "+
        	   "from ObservacionOperaciones as model";           
           Long total = (Long)getSession().createQuery(queryString).uniqueResult();   
           int total2 = Integer.parseInt(total.toString()) + 1;
           return new Long(total2);
        } catch (RuntimeException re) {
           log.error("find by property name failed", re);
           throw re;
        }
  	}
		
	public List findObserv(Long idPO){
		
		try {

			SQLQuery hql= getSession().createSQLQuery("   select o.*   "+
								"        from prospecto p "+
								"            inner join observacion_operaciones o on p.id_accesorio = o.id_observacion_operacion   " +
								"   where id_pros_oper = ? and tipo_accesorio = 16  ORDER BY fecha_observacion desc	");
			
			hql.setParameter(0, idPO);
						
			return hql.addEntity("finanmadrid.persistencia.pojo.SQLObserv").list();
			
			
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
}



















