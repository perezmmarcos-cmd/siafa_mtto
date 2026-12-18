package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Pattern;
import finanmadrid.persistencia.pojo.VwConsultaAvales;

@SuppressWarnings("unchecked")
public class VwConsultaAvalesExtDAO extends BaseHibernateDAO {
	
	public static List<Pattern> mkCriteria(VwConsultaAvales find) {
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
			if (find.getId().getNombre() != null) {
				Pattern pat = new Pattern();
				pat.setName("id.nombre");
				pat.setAtt(find.getId().getNombre());
				exp.add(pat);
			}
			if (find.getId().getTipoPersona() != null) {
				Pattern pat = new Pattern();
				pat.setName("id.tipoPersona");
				pat.setAtt(find.getId().getTipoPersona());
				exp.add(pat);
			}
			if (find.getId().getTipo() != null) {
				Pattern pat = new Pattern();
				pat.setName("id.tipo");
				pat.setAtt(find.getId().getTipo());
				exp.add(pat);
			}
			if (find.getId().getStatusActivo() != null) {
				Pattern pat = new Pattern();
				pat.setName("id.statusActivo");
				pat.setAtt(find.getId().getStatusActivo());
				exp.add(pat);
			}
		}
		return exp;
	}

	public List<VwConsultaAvales> findBy(VwConsultaAvales find) {
		Criteria cite = getSession().createCriteria(VwConsultaAvales.class);
		List<Pattern> exp = mkCriteria(find);
		for (int i = 0; i < exp.size(); i++) {
			Pattern pat = (Pattern) exp.get(i);
			cite.add(Expression.eq(pat.getName(), pat.getAtt()));
		}
		return cite.list();
	}
}
