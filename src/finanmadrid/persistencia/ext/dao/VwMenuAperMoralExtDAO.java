package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Pattern;
import finanmadrid.persistencia.pojo.VwMenuAperMoral;
@SuppressWarnings("unchecked")
public class VwMenuAperMoralExtDAO extends BaseHibernateDAO 
{
	public static List<Pattern> mkCriteria(VwMenuAperMoral find)
	{
		List<Pattern> exp = new ArrayList<Pattern>();
		if(find == null)
			return exp;
		if(find.getId() != null)
		{
			if(find.getId().getIdProsOper() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.idProsOper");
				pat.setAtt(find.getId().getIdProsOper());
				exp.add(pat);
			}
			if(find.getId().getImeco()!= null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.imeco");
				pat.setAtt(find.getId().getImeco());
				exp.add(pat);
			}
			if(find.getId().getRcom() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.rcom");
				pat.setAtt(find.getId().getRcom());
				exp.add(pat);
			}

		}
		return exp;
	}
	
	public List<VwMenuAperMoral> findBy(VwMenuAperMoral find)
	{
		Criteria cite = getSession().createCriteria(VwMenuAperMoral.class);
		List<Pattern> exp = mkCriteria(find);
		for(int i=0; i<exp.size(); i++)
		{
			Pattern pat = (Pattern) exp.get(i);
			cite.add(Expression.eq(pat.getName(),pat.getAtt()));
		}
		return cite.list();
	}

}
