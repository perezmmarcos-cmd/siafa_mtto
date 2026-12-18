package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Pattern;
import finanmadrid.persistencia.pojo.VwMenuAperFisica;
@SuppressWarnings("unchecked")
public class VwMenuAperFisicaExtDAO extends BaseHibernateDAO 
{		
	public static List<Pattern> mkCriteria(VwMenuAperFisica find)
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
			if(find.getId().getEmp() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.emp");
				pat.setAtt(find.getId().getEmp());
				exp.add(pat);
			}
			if(find.getId().getIfeco() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.ifeco");
				pat.setAtt(find.getId().getIfeco());
				exp.add(pat);
			}
			if(find.getId().getRburo() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.rburo");
				pat.setAtt(find.getId().getRburo());
				exp.add(pat);
			}
			if(find.getId().getRper() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.rper");
				pat.setAtt(find.getId().getRper());
				exp.add(pat);
			}
			if(find.getId().getCony() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.cony");
				pat.setAtt(find.getId().getCony());
				exp.add(pat);
			}
			if(find.getId().getBene() != null)
			{
				Pattern pat = new Pattern();
				pat.setName("id.bene");
				pat.setAtt(find.getId().getBene());
				exp.add(pat);
			}
		}
		return exp;
	}
	
	public List<VwMenuAperFisica> findBy2(final VwMenuAperFisica find) {
		
		List<VwMenuAperFisica> lista = new ArrayList<VwMenuAperFisica>();
		
		org.hibernate.Session ses = getSession();
		ses.beginTransaction();
		
		Criteria cite; 
		
		cite = ses.createCriteria(VwMenuAperFisica.class);
		try {
			List<Pattern> exp = mkCriteria(find);
			for(int i=0; i<exp.size(); i++) {
				Pattern pat = (Pattern) exp.get(i);
				cite.add(Expression.eq(pat.getName(),pat.getAtt()));
			}
			lista = (List<VwMenuAperFisica>) cite.list();
		} catch (HibernateException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally{
//			ses.getTransaction().commit();
			ses.close();	
		}
		
		if(lista.isEmpty())
			lista = null;
		
		return lista;
	}
	public List<VwMenuAperFisica> findBy(final VwMenuAperFisica find) {
		Criteria cite = getSession().createCriteria(VwMenuAperFisica.class);
		List<Pattern> exp = mkCriteria(find);
		for(int i=0; i<exp.size(); i++) {
			Pattern pat = (Pattern) exp.get(i);
			cite.add(Expression.eq(pat.getName(),pat.getAtt()));
		}
		return (List<VwMenuAperFisica>) cite.list();
	}
	
	public VwMenuAperFisica findUniqueBy(final Long idProsOper) {
		Criteria cite = getSession().createCriteria(VwMenuAperFisica.class);
		List<Pattern> exp = mkCriteria(new VwMenuAperFisica(idProsOper));
		for(int i=0; i<exp.size(); i++) {
			Pattern pat = (Pattern) exp.get(i);
			cite.add(Expression.eq(pat.getName(),pat.getAtt()));
		}
		return (VwMenuAperFisica)cite.uniqueResult();
	}
}
