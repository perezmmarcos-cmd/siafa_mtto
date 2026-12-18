package finanmadrid.persistencia.ext.dao;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwSaldosDetalle;

/**
 * @deprecated la suma de insoluto y vencido no esta bien relacionada
 * @see SqlCobrosExtDAO
 * @author jbaldera
 *
 */
public class VwSaldosDetalleExtDAO extends BaseHibernateDAO 
{
	
	public VwSaldosDetalle findByidOper(Long idOper){
		Criteria cite = getSession().createCriteria(VwSaldosDetalle.class);
		try {
			if(idOper != 0)
			{
				cite.add(Restrictions.eq("idOper",idOper));
			}
					
			return (VwSaldosDetalle) cite.list().get(0);
			
		} catch (Exception e) {
			return null;
		}
				
	}

}
