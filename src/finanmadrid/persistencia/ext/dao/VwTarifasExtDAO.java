package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.MatchMode;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.tarifas.VwTarifas;

@SuppressWarnings("unchecked")
public class VwTarifasExtDAO extends BaseHibernateDAO {

	public List<VwTarifas> find(VwTarifas find) {
		Criteria crite = getSession().createCriteria(VwTarifas.class);

		if (find.getCveTarifa() != null)
			crite.add(Expression.eq("cveTarifa", find.getCveTarifa()));
		if (Parser.isCad(find.getNombre()))
			crite.add(Expression.like("nombre", find.getNombre(), MatchMode.ANYWHERE));
		if (find.getFechaInicioVigencia() != null)
			crite.add(Expression.eq("fechaInicioVigencia", find.getFechaInicioVigencia()));
		if (find.getFechaFinVigencia() != null)
			crite.add(Expression.eq("fechaFinVigencia", find.getFechaFinVigencia()));
		if (find.getIdTipoAutoTarifa() != null)
			crite.add(Expression.eq("idTipoAutoTarifa", find.getIdTipoAutoTarifa()));
		if (find.getIdTipoPersonaTarifa() != null)
			crite.add(Expression.eq("idTipoPersonaTarifa", find.getIdTipoPersonaTarifa()));
		if (find.getIdVariante() != null)
			crite.add(Expression.eq("idVariante", find.getIdVariante()));

		return crite.list();
	}

}
