package finanmadrid.persistencia.ext.dao;

import java.util.Collection;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.persistencia.DAO.CatTipoAplicacionCobroDAO;
import finanmadrid.persistencia.pojo.CatTipoAplicacionCobro;

@SuppressWarnings("unchecked")
public class CatTipoAplicacionCobroExtDAO extends CatTipoAplicacionCobroDAO {
	
	private static final Log log = LogFactory.getLog(CatTipoAplicacionCobroExtDAO.class);
	
	
	public List<CatTipoAplicacionCobro> findCollection(String propertyName, Collection restricciones) {
		
		Session session = getSession();
		try {
			Criteria cite = getSession().createCriteria(CatTipoAplicacionCobro.class);
			if(restricciones != null && propertyName != null ){
				cite.add(Expression.in(propertyName, restricciones));
			}
			return cite.list();
		} finally {
			session.close();
		}
	}
	
	public CatTipoAplicacionCobro findById(Long id) {
		log.debug("getting CatTipoAplicacionCobro instance with id: " + id);
		try {
			CatTipoAplicacionCobro instance = (CatTipoAplicacionCobro) getSession()
					.get(
							"finanmadrid.persistencia.pojo.CatTipoAplicacionCobro",
							id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
}
