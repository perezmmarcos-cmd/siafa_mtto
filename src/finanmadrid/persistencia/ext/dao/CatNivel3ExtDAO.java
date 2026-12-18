package finanmadrid.persistencia.ext.dao;

import java.util.Collection;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.CatNivel3;

@SuppressWarnings("unchecked")
public class CatNivel3ExtDAO extends BaseHibernateDAO {
	
	public List<CatNivel3> findBy(CatNivel3 find)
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
	public List<CatNivel3> findBy(CatNivel3 find, String visible)
	{
		
		Session session = getSession();
		try {
			Criteria cite = session.createCriteria(CatNivel3.class);
			if(find.getId()!= null)
			{
				if(find.getId().getIdNivel3() != null)
				{
					cite.add(Expression.eq("id.idNivel3",find.getId().getIdNivel3()));
				}
				if(find.getId().getCatNivel2()!= null)
				{
					if(find.getId().getCatNivel2().getId()!= null)
					{
						if(find.getId().getCatNivel2().getId().getIdNivel2()!= null)
						{
							cite.add(Expression.eq("id.catNivel2.id.idNivel2",find.getId().getCatNivel2().getId().getIdNivel2()));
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
	public List<CatNivel3> findCollectionIn(String propertyName, Collection restricciones) 
	{
		Session session = getSession();
		try {
			Criteria cite = session.createCriteria(CatNivel3.class);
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
	 * 
	 * @return
	 */
	public Long maxIdNivel3(){
		try {
	         String queryString = "select nvl(max(id.idNivel3),0) + 1 from CatNivel3";
	         Query queryObject = getSession().createQuery(queryString);			 
			 return (Long) queryObject.uniqueResult();
	      } catch (RuntimeException re) {
	         re.printStackTrace();
	         return null;
	      }
	}

}
