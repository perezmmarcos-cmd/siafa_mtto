package finanmadrid.persistencia.ext.dao;

import java.util.Collection;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.CatNivel4;

@SuppressWarnings("unchecked")
public class CatNivel4ExtDAO extends BaseHibernateDAO 
{
	public List<CatNivel4> findBy(CatNivel4 find)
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
	public List<CatNivel4> findBy(CatNivel4 find, String visible)
	{
		
		Session session = getSession();
		try {
			Criteria cite = session.createCriteria(CatNivel4.class);
			if(find.getId()!= null)
			{
				if(find.getId().getIdNivel4() != null)
				{
					cite.add(Expression.eq("id.idNivel4",find.getId().getIdNivel4()));
				}
				if(find.getId().getCatNivel3()!= null)
				{
					if(find.getId().getCatNivel3().getId()!= null)
					{
						if(find.getId().getCatNivel3().getId().getIdNivel3()!= null)
						{
							cite.add(Expression.eq("id.catNivel3.id.idNivel3",find.getId().getCatNivel3().getId().getIdNivel3()));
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
	public List<CatNivel4> findCollectionIn(String propertyName, Collection restricciones) {
		Session session = getSession();
		try {
			Criteria cite = session.createCriteria(CatNivel4.class);
			if(restricciones != null && propertyName != null ){
				cite.add(Expression.in(propertyName, restricciones));
			}
			return cite.list();
		} finally {
			session.close();
		}
	}
	
	/**+
	 * 
	 * Se usa en transaccion con cierre de sesion explicito
	 * 
	 * @return
	 */
	public Long maxIdNivel4(){
		try {
	         String queryString = "select nvl(max(id.idNivel4),0) + 1 from CatNivel4";
	         Query queryObject = getSession().createQuery(queryString);			 
			 return (Long) queryObject.uniqueResult();
	      } catch (RuntimeException re) {
	         re.printStackTrace();
	         return null;
	      }
	}

}
