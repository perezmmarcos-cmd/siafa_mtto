package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.fmm.parametros.IndiceParametros;
import org.fmm.parametros.ParametrosSistema;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.DatosPerNiveles;
import finanmadrid.persistencia.pojo.RelUsuarioNivel;

@SuppressWarnings("unchecked")
public class RelUsuarioNivelExtDAO extends BaseHibernateDAO {

	private static final Log log = LogFactory.getLog(RelUsuarioNivelExtDAO.class);
	
	/**
	 * 
	 * Criteria toma sesion y cierra implicitamente la sesion
	 * @param find
	 * @return
	 */
	public List<RelUsuarioNivel> findBy(RelUsuarioNivel find) {
		Criteria cite = getSession().createCriteria(RelUsuarioNivel.class);
		if (find.getCatUsuarios() != null)
			cite.add(Expression.eq("catUsuarios", find.getCatUsuarios()));
		if (find.getDatosPerNiveles() != null)
			cite.add(Expression.eq("datosPerNiveles", find.getDatosPerNiveles()));
		return cite.list();
		
	}

	/*
	 * no se puede cerrar sesion porque cortaria transaccion
	 */
	public List<String> getCanal(Long idCanal) {

		List<String> listaTMP = new ArrayList<String>();
		try {
			Query queryObject = getSession().createSQLQuery("select r.ID_USUARIO " + 
															"from REL_USUARIO_NIVEL r, DATOS_PER_NIVELES d, cat_usuarios cu " + 
															"where r.ID_DATOS_PER_NIVEL = d.ID_DATOS_PER_NIVEL  " +
															"and cu.id_usuario = r.id_usuario " +
															"and cu.cve_status_usuario = 1"+
															"and d.canal ='" + idCanal + "'");
			for (Object o : queryObject.list()) {
				String cad = o.toString();
				listaTMP.add(cad);
			}
			return listaTMP;
		} catch (RuntimeException re) {
			throw re;
		}
	}

	public DatosPerNiveles getDatosByUserNave(String user) {
		try {
//			return (DatosPerNiveles) getSession().createSQLQuery(SourceSqlParameters.sqlParameter.getMessage("datosByUser", DataHard.getParamStr("PSNL_NAVEGA"), user)).addEntity(DatosPerNiveles.class).uniqueResult();
			return (DatosPerNiveles) getSession().createSQLQuery(SourceSqlParameters.sqlParameter.getMessage("datosByUser", ParametrosSistema.obtenerValor(IndiceParametros.PSNL_NAVEGA), user)).addEntity(DatosPerNiveles.class).uniqueResult();
		} catch (Exception e) {
			return null;
		}
	}

	
	public RelUsuarioNivel findById(java.lang.Long id) {
		log.debug("getting RelUsuarioNivel instance with id: " + id);
		try {
			RelUsuarioNivel instance = (RelUsuarioNivel) getSession().get(
					"finanmadrid.persistencia.pojo.RelUsuarioNivel", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public void attachDirty(RelUsuarioNivel instance) {
		log.debug("attaching dirty RelUsuarioNivel instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}