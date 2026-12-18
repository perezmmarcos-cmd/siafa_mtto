package finanmadrid.persistencia.DAO;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.CatProveedores;

/**
 * A data access object (DAO) providing persistence and search support for
 * CatProveedores entities. Transaction control of the save(), update() and
 * delete() operations can directly support Spring container-managed
 * transactions or they can be augmented to handle user-managed Spring
 * transactions. Each of these methods provides additional information for how
 * to configure it for the desired type of transaction control.
 * 
 * @see finanmadrid.persistencia.DAO.CatProveedores
 * @author MyEclipse Persistence Tools
 */
public class CatProveedoresDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(CatProveedoresDAO.class);
	
	public CatProveedores findById(java.lang.Long id) {
		log.debug("getting CatProveedores instance with id: " + id);
		try {
			CatProveedores instance = (CatProveedores) getSession().get(
					"finanmadrid.persistencia.pojo.CatProveedores", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	@SuppressWarnings("unchecked")
	public List<CatParametros> findByidParam(java.lang.String llave) {
		log.debug("getting CatProveedores instance with id: " + llave);
		try {
			return getSession().createSQLQuery(" select ID_PARAMETRO,VALOR,DESCRIPCION " +
					" from cat_parametros cp " +
						"where   cp.descripcion =:xxx").
					addEntity(CatParametros.class).
					setParameter("xxx",llave).
					list();
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
}