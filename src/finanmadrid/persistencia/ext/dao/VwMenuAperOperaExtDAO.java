package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Pattern;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.VwMenuAperOpera;
@SuppressWarnings("unchecked")
public class VwMenuAperOperaExtDAO extends BaseHibernateDAO{
	public static List<Pattern> mkCriteria(VwMenuAperOpera find)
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
			if(find.getId().getDocu() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.docu");
				pat.setAtt(find.getId().getDocu());
				exp.add(pat);
			}
			if(find.getId().getCoti() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.coti");
				pat.setAtt(find.getId().getCoti());
				exp.add(pat);
			}
			if(find.getId().getVehi() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.vehi");
				pat.setAtt(find.getId().getVehi());
				exp.add(pat);
			}
		}
		return exp;
	}
	public List<VwMenuAperOpera> findById(Object id)
	{
		Session session = HibernateSessionFactory.getSession();

		try {
			return session.createSQLQuery(SourceSqlParameters.menusAperturaRDAO.getMessage("menuOperacion")).
				addEntity(VwMenuAperOpera.class).
				setParameter("id", id).
				list();	
		} catch (Exception e) {
			// TODO: handle exception
		}finally {
			session.flush();
			session.close();
		}
		return null;
		
	}
	
}
