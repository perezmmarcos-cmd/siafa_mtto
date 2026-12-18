package finanmadrid.persistencia.ext.dao;

import java.util.Date;

import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;

@SuppressWarnings("unchecked")
public class VwRecibosPendientesExtDAO extends BaseHibernateDAO 
{	
	
	/**
	 * reingenieria
	 * 
	 * obtener el saldo de una operacion a una fecha
	 * @param idOper
	 * @param at
	 * @return
	 */
	public Double saldoByOper(Long idOper, Date at)
	{
		Query hql = getSession().createQuery("select nvl(sum(nvl(saldoIva,0)) + sum(nvl(saldoInteres,0)) + sum(nvl(saldoAmortiza,0)) + sum(nvl(moratorios,0)) + " +
				"sum(nvl(ivaMoratorios,0)) + sum(nvl(gastosCobranza,0)) + sum(nvl(ivaGastosCobranza,0)),0) " +
			"from VwRecibosPendientes " +
			"where id.operaciones.idOper=:idOper and (fechaExigibilidad <=:at or idStatusPago=2)");
		hql.setParameter("idOper", idOper);
		hql.setParameter("at", at);
		return (Double)hql.uniqueResult();
	}
}
