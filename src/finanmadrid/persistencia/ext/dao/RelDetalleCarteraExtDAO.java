package finanmadrid.persistencia.ext.dao;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.DetalleCartera;
import finanmadrid.persistencia.pojo.RelDetalleCartera;

public class RelDetalleCarteraExtDAO extends BaseHibernateDAO {
	
	private static final Log log = LogFactory.getLog(RelDetalleCarteraExtDAO.class);
	
	
	public RelDetalleCartera findRel(DetalleCartera dc) {
		return (RelDetalleCartera) getSession().createSQLQuery("select * " + "from rel_detalle_cartera " + "where id_oper=:oper and ID_cobranza=:idcobra ").addEntity(RelDetalleCartera.class).setParameter("oper", dc.getId().getOperaciones().getIdOper()).setParameter("idcobra",
				dc.getId().getFmatfTHistoricoCartera().getIdCobranza()).uniqueResult();
	}

	public RelDetalleCartera findOpenRel(Long idOper) {
		if (idOper == null)
			return null;
		return (RelDetalleCartera) getSession().createSQLQuery(SourceSqlParameters.segCobranzaRDAO.getMessage("findRelAct")).addEntity(RelDetalleCartera.class).setParameter("oper", idOper).uniqueResult();
	}
	
	public void attachDirty(RelDetalleCartera instance) {
		log.debug("attaching dirty RelDetalleCartera instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public RelDetalleCartera findById(java.lang.Long id) {
		log.debug("getting RelDetalleCartera instance with id: " + id);
		try {
			RelDetalleCartera instance = (RelDetalleCartera) getSession().get(
					"finanmadrid.persistencia.pojo.RelDetalleCartera", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
}
