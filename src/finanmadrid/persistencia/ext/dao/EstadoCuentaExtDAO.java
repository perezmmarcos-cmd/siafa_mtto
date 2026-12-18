package finanmadrid.persistencia.ext.dao;

import java.util.List;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTEstadoCuenta;

/**
 * objeto de implementacion de persistencia para el acceso a datos de los movimientos de una operacion
 * @author jbaldera
 *
 */
@SuppressWarnings("unchecked")
public class EstadoCuentaExtDAO extends BaseHibernateDAO 
{
	/**
	 * busca la sequencia a ingrerar de la operacion.
	 * @param oper 
	 * @return
	 */
	public Long findSeqOper(Object oper)
	{
		return (Long)getSession().createQuery("select nvl(max(id.idEstadoCuenta),0)+1 from FmatfTEstadoCuenta where id.operaciones=:oper").
			setParameter("oper", oper).
			uniqueResult();
	}
	/**
	 * busca los movimientos registrados para la operacion dada
	 * @param oper
	 * @return
	 */
	public List<FmatfTEstadoCuenta> findByOper(Object oper)
	{
		return getSession().createQuery("from FmatfTEstadoCuenta where id.operaciones.idOper =:oper order by fechaValor, numeroRecibo").
			setParameter("oper", oper).
			list();
	}
	
	
	public List<FmatfTEstadoCuenta> findByOperReverso(Object oper, String conjuntoFecha, String conjuntoIdOper)
	{
		return getSession().createQuery("from FmatfTEstadoCuenta where id.operaciones.idOper =:oper  and reverso = 2 and trunc(fechaValor) = to_date('"+conjuntoFecha+"','dd/mm/yyyy') order by fechaValor, numeroRecibo ").
			setParameter("oper", oper).
			list();
	}
	
	
	public List<FmatfTEstadoCuenta> findByOperReverso(Long idOper, String conjuntoFecha, String conjuntoIdOper){
		return getSession().createSQLQuery(
				"  SELECT " +
				"  gg.*" +	
				"  from operaciones o " +
				"  inner join FMATF_T_ESTADO_CUENTA gg on o.id_oper = gg.id_oper " +
				"  where trunc(gg.fecha_valor) = to_date('"+conjuntoFecha+"','dd/mm/yyyy') and gg.reverso in(1,2) and gg.id_oper in("+conjuntoIdOper+") " +
				"  ").
			addEntity(FmatfTEstadoCuenta.class).
			list();
	}
	
	
	
	
}
