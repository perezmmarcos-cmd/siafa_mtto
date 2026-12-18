package finanmadrid.persistencia.ext.dao;

import java.util.Collection;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.CatNivel5;

@SuppressWarnings("unchecked")
public class CatNivel5ExtDAO extends BaseHibernateDAO 
{
	public List<CatNivel5> findBy(CatNivel5 find)
	{
		return findBy(find, "S");
	}
	
	/***
	 * Codigo: memoria rota
	 * @param find
	 * @param visible
	 * @return
	 */
	public List<CatNivel5> findBy(CatNivel5 find, String visible)
	{
		
		Session session = getSession();
		try {
			Criteria cite = session.createCriteria(CatNivel5.class);
			if(find.getId() != null)
			{
				if(find.getId().getIdNivel5() != null)
				{
					cite.add(Expression.eq("id.idNivel5",find.getId().getIdNivel5()));
				}
				if(find.getId().getCatNivel4()!= null)
				{
					if(find.getId().getCatNivel4().getId()!= null)
					{
						if(find.getId().getCatNivel4().getId().getIdNivel4()!= null)
						{
							cite.add(Expression.eq("id.catNivel4.id.idNivel4",find.getId().getCatNivel4().getId().getIdNivel4()));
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
	 * @param propertyName
	 * @param restricciones
	 * @return
	 */
	public List<CatNivel5> findCollectionIn(String propertyName, Collection restricciones) {
		Session session = getSession();
		try {
			Criteria cite = session.createCriteria(CatNivel5.class);
			if(restricciones != null && propertyName != null ){
				cite.add(Expression.in(propertyName, restricciones));
			}
			return cite.list();
		} finally {
			session.close();
		}
	}
	
	/**
	 * Se usa en transaccion con cierre de sesion explicito
	 * @return
	 */
	public Long maxIdNivel5(){
		try {
	         String queryString = "select nvl(max(id.idNivel5),0) + 1 from CatNivel5";
	         Query queryObject = getSession().createQuery(queryString);			 
			 return (Long) queryObject.uniqueResult();
	      } catch (RuntimeException re) {
	         re.printStackTrace();
	    	  return null;
	         
	         
	      }
	}

}
