package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Pattern;
import finanmadrid.persistencia.pojo.CatObjetos;

@SuppressWarnings("unchecked")
public class CatObjetosExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatObjetosExtDAO.class);
	
	/**
	 * Codigo: memoria rota
	 * @param cve
	 * @return
	 */
	public List<CatObjetos> findSMAO(Object cve)
	{
		Session session = getSession();
		try {
			return session.createSQLQuery(" select * from cat_objetos where cve_pantalla =:cve order by cve_objeto").
				addEntity(CatObjetos.class).
				setParameter("cve", cve).
				list();
		} finally {
			session.close();
		}
	}
	
	private static List<Pattern> mkCriteria(CatObjetos find)
	{
		List<Pattern> exp = new ArrayList<Pattern>();
		if(find == null)
			return exp;
		if(find.getId() != null)
		{
			if(find.getId().getCatPantallas() != null)
			{
				Pattern.setPrex(CatPantallasExtDAO.mkCriteria(find.getId().getCatPantallas()), exp, "id.catPantallas.");
			}
			if(find.getId().getCveObjeto() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.cveObjeto");
				pat.setAtt(find.getId().getCveObjeto());
				exp.add(pat);
			}
		}
		if(find.getDescripcion() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("descripcion");
			pat.setAtt(find.getDescripcion());
			exp.add(pat);
		}

		if(find.getNombre() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("nombre");
			pat.setAtt(find.getNombre());
			exp.add(pat);
		}
		return exp;
	}
	
	/**
	 * Codigo: memoria rota
	 * 
	 * @param find
	 * @return
	 */
	public List<CatObjetos> findBy(CatObjetos find)
	{
		Session session = getSession();
		try {
			Criteria cite = getSession().createCriteria(CatObjetos.class);
			List<Pattern> exp = mkCriteria(find);
			for(int i=0; i<exp.size(); i++)
			{
				Pattern pat = (Pattern) exp.get(i);
				cite.add(Expression.eq(pat.getName(),pat.getAtt()));
			}
			return cite.list();
		} finally {
			session.close();
		}
	}
	
	public CatObjetos findById(finanmadrid.persistencia.pojo.CatObjetosId id) {
		log.debug("getting CatObjetos instance with id: " + id);
		try {
			CatObjetos instance = (CatObjetos) getSession().get(
					"finanmadrid.persistencia.pojo.CatObjetos", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public List<CatObjetos> findAll() {
		log.debug("finding all CatObjetos instances");
		try {
			Session session = getSession();
			try {
				String queryString = "from CatObjetos";
				Query queryObject = session.createQuery(queryString);
				return queryObject.list();
			} finally {
				if (session != null && session.isOpen()) { 
					session.close();
				}
			}
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	public List<CatObjetos> findByEntidad(Object  entidad) {
		
		try {
			Session session = getSession();
			try {
				return session.createQuery("from CatObjetos obj" +					
						" where obj.id.catPantallas = :pantalla")	
						.setEntity("pantalla", entidad)					
						.list();
			} finally {
				if (session != null && session.isOpen()) { 
					session.close();
				}
			}
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		
		}
	
	}
}
