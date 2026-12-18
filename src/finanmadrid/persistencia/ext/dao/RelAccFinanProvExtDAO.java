package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.ClaveDescripcion;
import finanmadrid.persistencia.pojo.RelAccFinanProv;

@SuppressWarnings("unchecked")
public class RelAccFinanProvExtDAO extends BaseHibernateDAO {
	
	private static final Log log = LogFactory.getLog(RelAccFinanProvExtDAO.class);
	
	public List<RelAccFinanProv> findByATAcc(Object vo) {
		Query hql = getSession().createQuery("from RelAccFinanProv where id.catAccesoriosFinanciados=:acc and id.catProveedores.activo='S' order by id.catProveedores.nombre desc ");
		hql.setParameter("acc", vo);
		return hql.list();
	}
	
	public List<RelAccFinanProv> findByProperty(String propertyName, Object value) {
		log.debug("finding RelAccFinanProv instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "from RelAccFinanProv as model where model."
					+ propertyName + "= ?";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	public List<ClaveDescripcion> findByProperty2(String propertyName, Object value) {
		log.debug("finding RelAccFinanProv instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "select new finanmadrid.comun.dominio.ClaveDescripcion(id.catProveedores.idProveedor, id.catProveedores.provRfc) from RelAccFinanProv as model where model."
					+ propertyName + "= ? and id.catProveedores.activo = 'S' and id.catProveedores.numCuenta is not null ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	public List<ClaveDescripcion> findByProperty3(String propertyName, Object value) {
		log.debug("finding RelAccFinanProv instance with property: "
				+ propertyName + ", value: " + value);
		try {
			String queryString = "select new finanmadrid.comun.dominio.ClaveDescripcion(id.catProveedores.idProveedor, id.catProveedores.nombre) from RelAccFinanProv as model where model."
					+ propertyName + "= ? and id.catProveedores.activo = 'S' and id.catProveedores.numCuenta is not null ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter(0, value);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
}
