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
import finanmadrid.persistencia.pojo.CatPantallas;

@SuppressWarnings("unchecked")
public class CatPantallasExtDAO extends BaseHibernateDAO 
{
	
	private static final Log log = LogFactory.getLog(CatPantallasExtDAO.class);
	
	public static List<Pattern> mkCriteria(CatPantallas find)
	{
		List<Pattern> exp = new ArrayList<Pattern>();
		if(find == null)
			return exp;
		if(find.getId() != null){
			if(find.getId().getCatModulos() != null){
				Pattern.setPrex(CatModulosExtDAO.mkCriteria(find.getId().getCatModulos()), exp, "id.catModulos.");
			}
			if(find.getId().getCvePantalla() != null){
				Pattern pat = new Pattern();
				pat.setName("id.cvePantalla");
				pat.setAtt(find.getId().getCvePantalla());
				exp.add(pat);
			}
		}
		if(find.getDescripcion() != null){
			Pattern pat = new Pattern();
			pat.setName("descripcion");
			pat.setAtt(find.getDescripcion());
			exp.add(pat);
		}
		if(find.getNombre() != null){
			Pattern pat = new Pattern();
			pat.setName("nombre");
			pat.setAtt(find.getNombre());
			exp.add(pat);
		}
		if(find.getLink() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("link");
			pat.setAtt(find.getLink());
			exp.add(pat);
		}
		if(find.getCvePantallaAnt() != null)
		{
			Pattern pat = new Pattern();
			pat.setName("cvePantallaAnt");
			pat.setAtt(find.getCvePantallaAnt());
			exp.add(pat);
		}
		return exp;
	}
		
	/**
	 * Codigo: memoria rota
	 * @return
	 */
	public List<CatPantallas> findBy(CatPantallas find) {
		
		Session session = getSession();
		try {
			Criteria cite = session.createCriteria(CatPantallas.class);
			List<Pattern> exp = mkCriteria(find);
			for(int i=0; i<exp.size(); i++){
				Pattern pat = (Pattern) exp.get(i);
				cite.add(Expression.eq(pat.getName(),pat.getAtt()));
			}
			return cite.list();
		} finally {
			session.close();
		}
	}

	/**
	 * Codigo: memoria rota
	 * @return
	 */
	public List<CatPantallas> findByPantallaWithOutAnt(){
		Session session = getSession();
		try {
			Criteria cite = session.createCriteria(CatPantallas.class);
			cite.add(Expression.isNull("cvePantallaAnt"));
			return (List<CatPantallas>) cite.list();
		} finally {
			session.close();
		}
	}
	
	public List<CatPantallas> findAll() {
		log.debug("finding all CatPantallas instances");
		try {
			Session session = getSession();
			try {
				
				String queryString = "from CatPantallas";
				Query queryObject = getSession().createQuery(queryString);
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
}
