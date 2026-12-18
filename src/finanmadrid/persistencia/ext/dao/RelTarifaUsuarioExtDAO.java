package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.RelTarifaUsuario;

@SuppressWarnings("unchecked")
public class RelTarifaUsuarioExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(RelTarifaUsuarioExtDAO.class);

	public List<RelTarifaUsuario> findBy(RelTarifaUsuario find) {
		Long ant = null;
		try {
			ant = find.getId().getCatTarifas().getAntiguedad();
		} catch (Exception e) {
			ant = null;
		}
		Long tpPer = null;
		try {
			tpPer = find.getId().getCatTarifas().getCatTipoPersonaTarifa().getIdTipoPersonaTarifa();
		} catch (Exception e) {
			tpPer = null;
		}

		log.debug("finding RelTarifaUsuario instance with: ");
		try {
			String shql = "from RelTarifaUsuario where id.catTarifas.fechaInicioVigencia<:fechaIni and " + "id.catTarifas.fechaFinVigencia>:fechaFin ";
			if (find.getId().getCatUsuarios() != null)
				shql += "and id.catUsuarios=:catUsu ";
			if (ant != null)
				shql += "and (id.catTarifas.antiguedad<=:ant or id.catTarifas.antiguedad is null) ";
			if (tpPer != null)
				shql += "and (id.catTarifas.catTipoPersonaTarifa.idTipoPersonaTarifa=:tpPer or " + "id.catTarifas.catTipoPersonaTarifa.idTipoPersonaTarifa=3) ";
			shql += "order by id.catTarifas.nombre";
			Query hql = getSession().createQuery(shql);
			hql.setParameter("fechaIni", new Date());
			hql.setParameter("fechaFin", new Date());
			if (find.getId().getCatUsuarios() != null)
				hql.setParameter("catUsu", find.getId().getCatUsuarios());
			if (ant != null)
				hql.setParameter("ant", ant);
			if (tpPer != null)
				hql.setParameter("tpPer", tpPer);
			return hql.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			return new ArrayList<RelTarifaUsuario>();
		}
	}

	public List<RelTarifaUsuario> findActivas(RelTarifaUsuario find) {
		log.debug("finding RelTarifaUsuario instance with: ");
		try {
			String queryString = "from RelTarifaUsuario as model where model.id.catUsuarios=:catUsu " + "and model.id.catTarifas.fechaInicioVigencia<:fechaIni and model.id.catTarifas.fechaFinVigencia>:fechaFin " + "order by model.id.catTarifas.nombre";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("catUsu", find.getId().getCatUsuarios());
			queryObject.setParameter("fechaIni", new Date());
			queryObject.setParameter("fechaFin", new Date());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<RelTarifaUsuario> findAll(RelTarifaUsuario find) {
		log.debug("finding All RelTarifaUsuario for a user : ");
		try {
			String queryString = "from RelTarifaUsuario as model where model.id.catUsuarios=:catUsu " + "order by model.id.catTarifas.nombre";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("catUsu", find.getId().getCatUsuarios());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	public List<CatTarifas> findTarifasDispActivas(RelTarifaUsuario find) {
		log.debug("finding RelTarifaUsuario instance with: ");
		try {
			String queryString = "from CatTarifas as model where model.fechaInicioVigencia<:fechaIni and model.fechaFinVigencia>:fechaFin " + "and model.cveTarifa not in (select TU.id.catTarifas.cveTarifa from RelTarifaUsuario TU where TU.id.catUsuarios=:catUsu) " + "order by model.nombre";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("catUsu", find.getId().getCatUsuarios());
			queryObject.setParameter("fechaIni", new Date());
			queryObject.setParameter("fechaFin", new Date());
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	
	public List<RelTarifaUsuario> obtenerTarifaActualXsolicitud(Long cveTarifa, Long idUsuario) {
		log.debug("finding All RelTarifaUsuario for a user : ");
		try {
			String queryString = "from RelTarifaUsuario as model where model.id.catUsuarios.idUsuario=:idUsu and model.id.catTarifas.cveTarifa=:cveTa ";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("idUsu", idUsuario);
			queryObject.setParameter("cveTa", cveTarifa);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	
	
}