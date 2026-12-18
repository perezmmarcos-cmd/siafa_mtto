package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.Restrictions;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.VwProspectosDomicilio;

@SuppressWarnings("unchecked")
public class VwProspectosDomicilioExtDAO extends BaseHibernateDAO {
	
	
	public List<VwProspectosDomicilio> findBy(long idProsOper){
		
		Criteria cite = getSession().createCriteria(VwProspectosDomicilio.class);
		
		if (idProsOper!= 0){
			cite.add(Restrictions.eq("id.prospectoOperaciones.idProsOper",idProsOper));
		}
		return cite.list();
	}
}
