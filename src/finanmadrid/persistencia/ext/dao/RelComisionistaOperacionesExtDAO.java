package finanmadrid.persistencia.ext.dao;

import java.io.Serializable;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.RelComisionistaOperaciones;

@SuppressWarnings("unchecked")
public class RelComisionistaOperacionesExtDAO extends BaseHibernateDAO implements Serializable 
{
	private static final long serialVersionUID = 1L;
	public List<RelComisionistaOperaciones> find(RelComisionistaOperaciones find)
	{
		Criteria crite = getSession().createCriteria(RelComisionistaOperaciones.class);
		
		if (find.getId()!= null && find.getId().getOperaciones()!=null && find.getId().getOperaciones().getIdOper() != null)
			crite.add(Expression.eq("id.operaciones.idOper", find.getId().getOperaciones().getIdOper()));
		if (Parser.isCad(find.getActivo()))
			crite.add(Expression.eq("activo", find.getActivo()));
		return crite.list();
	}
	
	public Double asignadoOper(Long idOper, Long idComisionista)
	{
		if(idOper == null || idComisionista == null)	
			return 0D;
		return (Double)getSession().createQuery(
			" select nvl(sum(importeAsignado),0) from RelComisionistaOperaciones where id.operaciones.idOper=:idOper and id.catComisionistas.idComisionista !=:idComisionista ").
			setParameter("idOper", idOper).
			setParameter("idComisionista", idComisionista).
			uniqueResult();
	}
	
}
