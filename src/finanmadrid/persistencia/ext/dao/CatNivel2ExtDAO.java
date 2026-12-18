package finanmadrid.persistencia.ext.dao;

import java.util.Collection;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.CatNivel2;

@SuppressWarnings("unchecked")
public class CatNivel2ExtDAO extends BaseHibernateDAO 
{	
	public List<CatNivel2> findBy(CatNivel2 find)
	{		
		return findBy(find, "S");
	}
	
	/**
	 * Codigo: memoria rota
	 * 
	 * @param find
	 * @param visible
	 * @return
	 */
	public List<CatNivel2> findBy(CatNivel2 find, String visible)
	{
		Session session = getSession();
		try {
			Criteria cite = session.createCriteria(CatNivel2.class);
			if(find.getId()!= null)
			{
				if(find.getId().getIdNivel2() != null)
				{
					cite.add(Expression.eq("id.idNivel2",find.getId().getIdNivel2()));
				}
				if(find.getId().getCatNivel1()!= null)
				{
					if(find.getId().getCatNivel1().getId()!= null)
					{
						if(find.getId().getCatNivel1().getId().getIdNivel1()!= null)
						{
							cite.add(Expression.eq("id.catNivel1.id.idNivel1",find.getId().getCatNivel1().getId().getIdNivel1()));
						}
					}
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
	 * Codigo: memoria rota
	 * 
	 * @param propertyName
	 * @param restricciones
	 * @return
	 */
	public List<CatNivel2> findCollectionIn(String propertyName, Collection restricciones) {
		Session session = getSession();
		try {
			Criteria cite = session.createCriteria(CatNivel2.class);
			if(restricciones != null && propertyName != null ){
				cite.add(Expression.in(propertyName, restricciones));
			}
			return cite.list();
		} finally {
			session.close();
		}
	}
	
	public Long maxIdNivel2(){
		try {
	         String queryString = "select nvl(max(id.idNivel2),0) + 1 from CatNivel2";
	         Query queryObject = getSession().createQuery(queryString);			 
			 return (Long) queryObject.uniqueResult();
	      } catch (RuntimeException re) {
	         re.printStackTrace();
	         return null;
	      }
	}

}
