package finanmadrid.persistencia.ext.dao;

import java.util.List;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.SqlProveedoresPago;

@SuppressWarnings("unchecked")
public class SqlProveedoresPagoExtDAO extends BaseHibernateDAO 
{
	public List<SqlProveedoresPago> findBySol(Object sol)
	{
		if(sol == null)
			return null;
		return getSession().createSQLQuery(" select vvc.id_cotizacion, rpp.ID_OPCION_ACCESORIO, cta_provedores " +
			"from vw_pros_vehiculo_cotizacion vvc " +
				"inner join ( " +
					"select id_cotizacion, ID_OPCION_ACCESORIO, count(ID_OPCION_ACCESORIO) cta_provedores " +
					"from rel_pago_proveedor " +
					"group by id_cotizacion, ID_OPCION_ACCESORIO " +
					"having count(ID_OPCION_ACCESORIO) > 1 " +
				") rpp on rpp.id_cotizacion = vvc.id_cotizacion " +
			"where vvc.id_pros_oper =:sol ").
			addEntity(SqlProveedoresPago.class).
			setParameter("sol", sol).
			list();
	}
}
