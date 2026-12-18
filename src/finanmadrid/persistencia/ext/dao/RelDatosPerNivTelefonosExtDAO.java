package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.RelDatosPerNivTelefonos;

@SuppressWarnings("unchecked")
public class RelDatosPerNivTelefonosExtDAO extends BaseHibernateDAO {

	public List<RelDatosPerNivTelefonos> findBy(RelDatosPerNivTelefonos find) {
		Criteria cite = getSession().createCriteria(RelDatosPerNivTelefonos.class);
		if (find != null) {
			if (find.getId().getDatosPerNiveles() != null)
				cite.add(Expression.eq("id.datosPerNiveles", find.getId().getDatosPerNiveles()));
		}

		return cite.list();
	}

}
