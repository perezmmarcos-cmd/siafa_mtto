package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Pattern;
import finanmadrid.persistencia.pojo.VwMenuAperAvalFisica;

@SuppressWarnings("unchecked")
public class VwMenuAperAvalFisicaExtDAO extends BaseHibernateDAO {
	
	public static List<Pattern> mkCriteria(VwMenuAperAvalFisica find) {
		List<Pattern> exp = new ArrayList<Pattern>();
		if (find == null)
			return exp;
		if (find.getId() != null) {
			if (find.getId().getIdProsOper() != null) {
				Pattern pat = new Pattern();
				pat.setName("id.idProsOper");
				pat.setAtt(find.getId().getIdProsOper());
				exp.add(pat);
			}
			if (find.getId().getIdPersona() != null) {
				Pattern pat = new Pattern();
				pat.setName("id.idPersona");
				pat.setAtt(find.getId().getIdPersona());
				exp.add(pat);
			}
			if (find.getId().getEmp() != null) {
				Pattern pat = new Pattern();
				pat.setName("id.emp");
				pat.setAtt(find.getId().getEmp());
				exp.add(pat);
			}
			if (find.getId().getIfeco() != null) {
				Pattern pat = new Pattern();
				pat.setName("id.ifeco");
				pat.setAtt(find.getId().getIfeco());
				exp.add(pat);
			}
			if (find.getId().getRburo() != null) {
				Pattern pat = new Pattern();
				pat.setName("id.rburo");
				pat.setAtt(find.getId().getRburo());
				exp.add(pat);
			}
		}
		return exp;
	}

	public List<VwMenuAperAvalFisica> findBy(VwMenuAperAvalFisica find) {
		Criteria cite = getSession().createCriteria(VwMenuAperAvalFisica.class);
		List<Pattern> exp = mkCriteria(find);
		for (int i = 0; i < exp.size(); i++) {
			Pattern pat = (Pattern) exp.get(i);
			cite.add(Expression.eq(pat.getName(), pat.getAtt()));
		}
		return cite.list();
	}

}
