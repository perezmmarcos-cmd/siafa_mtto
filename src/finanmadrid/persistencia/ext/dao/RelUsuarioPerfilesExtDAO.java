package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.dao.HibernateSessionFactory;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.CatPerfiles;
import finanmadrid.persistencia.pojo.RelUsuarioPerfiles;
@SuppressWarnings("unchecked")
public class RelUsuarioPerfilesExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(RelUsuarioPerfilesExtDAO.class);

	/**
	 * solo elimina y en la transacción si cierra sesión
	 * @param perCobra
	 * @param idUser
	 * @return
	 */
	public SQLQuery resetUserCobraPerfil(String perCobra, Long idUser) {
		return (SQLQuery) getSession().createSQLQuery(" delete rel_usuario_perfiles " + "where id_usuario =:idUser and cve_perfil in (" + perCobra + ") ").setParameter("idUser", idUser);
	}

	public List<RelUsuarioPerfiles> findByUsr(RelUsuarioPerfiles relUsuarioPerfiles) {
		log.debug("finding RelUsuarioPerfiles instance, value: " + relUsuarioPerfiles);
		Session session = HibernateSessionFactory.getSession();
		try {
			Query queryObject = getSession().createQuery("from RelUsuarioPerfiles as modelo where trim(modelo.id.catUsuarios.usuario)=:usr");
			queryObject.setParameter("usr", relUsuarioPerfiles.getId().getCatUsuarios().getUsuario().trim());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}finally {
			session.flush();
			session.close();
		}
	}

	public List<CatPerfiles> findPerByUsr(Object user) {
		Session session = HibernateSessionFactory.getSession();
		try {
			return session.createSQLQuery(" select cp.* " + "from cat_perfiles cp " + "inner join REL_USUARIO_PERFILES rup on cp.cve_perfil = rup.cve_perfil " + "where rup.id_usuario =:user").addEntity(CatPerfiles.class).setParameter("user", user).list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			return new ArrayList<CatPerfiles>();
		}finally {
			session.flush();
			session.close();
		}
	}
	
	public void delete(RelUsuarioPerfiles persistentInstance) {
		log.debug("deleting RelUsuarioPerfiles instance");
		try {
			getSession().delete(persistentInstance);
			log.debug("delete successful");
		} catch (RuntimeException re) {
			log.error("delete failed", re);
			throw re;
		}
	}
	
	public void attachDirty(RelUsuarioPerfiles instance) {
		log.debug("attaching dirty RelUsuarioPerfiles instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}
