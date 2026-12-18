package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.util.hql.HqlFactory;
import hildebrando.framework.util.hql.PagerBean;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.DetCobros;
import finanmadrid.persistencia.pojo.SqlSiguePendiente;

@SuppressWarnings("unchecked")
public class BaseSegCobraExtDAO extends BaseHibernateDAO
{	
	/**
	 * Codigo: memoria rota
	 * 
	 * @return
	 */
	public PagerBean rptPendAccsCobra() {
		
		Session session = getSession();
		try {
			HqlFactory fsql = new HqlFactory();
			return fsql.pager(((BigDecimal)
			(session.createSQLQuery(" select count(*) from ( " + SourceSqlParameters.sqlParameter.getMessage("siguePendiente") + ") ").
				uniqueResult())).
				longValue(),
				session.createSQLQuery(SourceSqlParameters.sqlParameter.getMessage("siguePendiente")).
				addEntity(SqlSiguePendiente.class));
		} finally {
			session.close();
		}
	}
	
	/**
	 * Codigo: memoria rota
	 * 
	 * @param refer
	 * @param fcarte
	 * @return
	 */
	public List<DetCobros> findCobra(String refer, Date fcarte) {
		Session session = getSession();
		try {
			return getSession().createSQLQuery(
				SourceSqlParameters.segCobranzaRDAO.getMessage("selectDetCobrosCarte") + " " + 
				SourceSqlParameters.segCobranzaRDAO.getMessage("nextDetCobros") + 
				" where fecha_histo>:fcarte and dc.referencia=:refer and dc.fecha_aplicacion is not null ").
			addEntity(DetCobros.class).
			setParameter("refer", refer).
			setParameter("fcarte", fcarte).
			list();
		} finally {
			session.close();
		}
	}

}