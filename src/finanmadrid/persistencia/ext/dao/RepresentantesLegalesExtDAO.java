package finanmadrid.persistencia.ext.dao;

import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.RepresentantesLegales;

public class RepresentantesLegalesExtDAO extends BaseHibernateDAO {
	
	
	/**
	 * Criteria se encarga de cerrar las sesiones.
	 * @param repLegal
	 * @return
	 */
	public RepresentantesLegales findBy(RepresentantesLegales repLegal) {
		Criteria cite = getSession().createCriteria(RepresentantesLegales.class);
		if (Parser.isCad(repLegal.getActivo()))
			cite.add(Expression.eq("activo", repLegal.getActivo()));
		return (RepresentantesLegales) cite.uniqueResult();
	}
}
