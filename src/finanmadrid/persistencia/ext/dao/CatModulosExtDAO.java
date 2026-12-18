package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Pattern;
import finanmadrid.persistencia.pojo.CatModulos;
@SuppressWarnings("unchecked")
public class CatModulosExtDAO extends BaseHibernateDAO 
{
	public static List<Pattern> mkCriteria(CatModulos find)
	{
		List<Pattern> exp = new ArrayList<Pattern>();
		if(find == null)
			return exp;
		if(find.getId() != null)
		{
			if(find.getId().getCatSistemas() != null)
			{
				Pattern.setPrex(CatSistemasExtDAO.mkCriteria(find.getId().getCatSistemas()), exp, "id.catSistemas.");
			}
			if(find.getId().getCveModulo() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.cveModulo");
				pat.setAtt(find.getId().getCveModulo());
				exp.add(pat);
			}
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
	 * @param find
	 * @return
	 */
	public List<CatModulos> findBy(CatModulos find)
	{
		Session session = getSession();
		try {
			Criteria cite = getSession().createCriteria(CatModulos.class);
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
}
