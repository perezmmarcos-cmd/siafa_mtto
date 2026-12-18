package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Pattern;
import finanmadrid.persistencia.pojo.CatSistemas;
@SuppressWarnings("unchecked")
public class CatSistemasExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatSistemasExtDAO.class);
	
	public static List<Pattern> mkCriteria(CatSistemas find)
	{
		List<Pattern> exp = new ArrayList<Pattern>();
		if(find == null)
			return exp;
		if(find.getCveSistema() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("cveSistema");
			pat.setAtt(find.getCveSistema());
			exp.add(pat);
		}
		if(find.getDescripcion() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("descripcion");
			pat.setAtt(find.getDescripcion());
			exp.add(pat);
		}
		if(find.getRuta() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("ruta");
			pat.setAtt(find.getRuta());
			exp.add(pat);
		}
		return exp;
	}
		
	public List<CatSistemas> findAll() {
		log.debug("finding all CatSistemas instances");
		Session session = getSession();
		try {
			String queryString = "from CatSistemas";
			Query queryObject = session.createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		} finally {
			session.close();
		}
	}

}
