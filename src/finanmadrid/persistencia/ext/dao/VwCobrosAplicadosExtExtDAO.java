package finanmadrid.persistencia.ext.dao;

import java.util.Date;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.Str;
import finanmadrid.persistencia.pojo.VwCobrosAplicadosExt;

@SuppressWarnings("unchecked")
public class VwCobrosAplicadosExtExtDAO extends BaseHibernateDAO {
	
	public List<VwCobrosAplicadosExt> find(VwCobrosAplicadosExt find, Date ini, Date fin) {
		getSession().flush();
		getSession().clear();
		Criteria cri = getSession().createCriteria(VwCobrosAplicadosExt.class);

		if (find.getId() != null)
			if (find.getId().getIdOper() != null)
				cri.add(Restrictions.eq("id.idOper", find.getId().getIdOper()));

		if (Str.tieneValor(find.getNumeroContrato()))
			cri.add(Restrictions.like("numeroContrato", find.getNumeroContrato(), MatchMode.ANYWHERE));

		if (Str.tieneValor(find.getNombre()))
			cri.add(Restrictions.like("nombre", find.getNombre(), MatchMode.ANYWHERE));

		if (Str.tieneValor(find.getPaterno()))
			cri.add(Restrictions.like("paterno", find.getPaterno(), MatchMode.ANYWHERE));

		if (Str.tieneValor(find.getMaterno()))
			cri.add(Restrictions.like("materno", find.getMaterno(), MatchMode.ANYWHERE));

		if (find.getIdBanco() != null)
			cri.add(Restrictions.eq("idBanco", find.getIdBanco()));

		if (ini != null)
			cri.add(Restrictions.ge("fechaCobro", ini));

		if (fin != null)
			cri.add(Restrictions.le("fechaCobro", fin));

		cri.addOrder(Order.asc("numeroContrato"));
		cri.addOrder(Order.asc("id.numeroRecibo"));

		return cri.list();
	}

	public List<VwCobrosAplicadosExt> findDesc(VwCobrosAplicadosExt find, Date ini, Date fin) {
		getSession().flush();
		getSession().clear();
		Criteria cri = getSession().createCriteria(VwCobrosAplicadosExt.class);

		if (find.getId() != null)
			if (find.getId().getIdOper() != null)
				cri.add(Restrictions.eq("id.idOper", find.getId().getIdOper()));

		if (Str.tieneValor(find.getNumeroContrato()))
			cri.add(Restrictions.like("numeroContrato", find.getNumeroContrato(), MatchMode.ANYWHERE));

		if (Str.tieneValor(find.getNombre()))
			cri.add(Restrictions.like("nombre", find.getNombre(), MatchMode.ANYWHERE));

		if (Str.tieneValor(find.getPaterno()))
			cri.add(Restrictions.like("paterno", find.getPaterno(), MatchMode.ANYWHERE));

		if (Str.tieneValor(find.getMaterno()))
			cri.add(Restrictions.like("materno", find.getMaterno(), MatchMode.ANYWHERE));

		if (find.getIdBanco() != null)
			cri.add(Restrictions.eq("idBanco", find.getIdBanco()));

		if (ini != null)
			cri.add(Restrictions.ge("fechaCobro", ini));

		if (fin != null)
			cri.add(Restrictions.le("fechaCobro", fin));

		cri.addOrder(Order.asc("numeroContrato"));
		cri.addOrder(Order.desc("id.numeroRecibo"));
		cri.addOrder(Order.desc("fechaAplicacion"));
		return cri.list();
	}

}
