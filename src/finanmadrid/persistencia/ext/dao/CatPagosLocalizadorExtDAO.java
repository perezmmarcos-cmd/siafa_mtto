package finanmadrid.persistencia.ext.dao;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.DetachedCriteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Property;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatPagosLocalizador;

public class CatPagosLocalizadorExtDAO extends BaseHibernateDAO {
	
	/**
	 * Codigo: memoria rota
	 * 
	 * @param find
	 * @return
	 */
	public CatPagosLocalizador mkBetter(CatPagosLocalizador find) {
		Session session = getSession();
		try {
			DetachedCriteria deci = DetachedCriteria.forClass(CatPagosLocalizador.class).setProjection(Projections.min("plazoMax"));
			deci.add(Expression.ge("plazoMax", find.getPlazoMax()));
			deci.add(Expression.eq("catProveedores", find.getCatProveedores()));
			Criteria cite = getSession().createCriteria(CatPagosLocalizador.class);
			cite.add(Property.forName("plazoMax").eq(deci));
			cite.add(Expression.eq("catProveedores", find.getCatProveedores()));
			return (CatPagosLocalizador) cite.uniqueResult();
		} finally {
			session.close();
		}
	}
}
