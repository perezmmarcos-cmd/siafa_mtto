package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.DAO.CatNivel1DAO;
import finanmadrid.persistencia.pojo.CatNivel1;

@SuppressWarnings("unchecked")
public class CatNivel1ExtDAO extends CatNivel1DAO 
{
	
	
	public List<CatNivel1> findBy(CatNivel1 find)
	{
		return findBy(find,"S");
	}
	
	public List<CatNivel1> findBy(CatNivel1 find, String visible)
	{
		Session session = getSession();
		try {
			if(find == null)
				return findAll();
			Criteria cite = getSession().createCriteria(CatNivel1.class);
			if(find.getId() != null)
			{
				if(find.getId().getIdNivel1() != null)
				{
					cite.add(Expression.eq("id.idNivel1",find.getId().getIdNivel1()));
				}	
				if(find.getId().getCatCompanias() != null)
				{
					cite.add(Expression.eq("id.catCompanias",find.getId().getCatCompanias()));
				}
			}
			
			if(Parser.isCad(visible))
				cite.add(Expression.eq("visible", visible));
			return cite.list();
		} finally {
			session.close();
		}
	}
	
	/**
	 * 
	 * @return
	 */
	public Long maxIdNivel1(){
		try {
	         String queryString = "select nvl(max(id.idNivel1),0) + 1 from CatNivel1";
	         Query queryObject = getSession().createQuery(queryString);			 
			 return (Long) queryObject.uniqueResult();
	      } catch (RuntimeException re) {
	         re.printStackTrace();
	         return null;
	      }
	}

}
