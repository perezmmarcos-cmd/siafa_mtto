package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTRefPolizas;

@SuppressWarnings("unchecked")
public class FmatfTRefPolizasExtDAO extends BaseHibernateDAO {
	
	private static final Log log = LogFactory.getLog(FmatfTRefPolizasExtDAO.class);
	
	public List<FmatfTRefPolizas> findByCotiza(Object cotiza)
	{
		return getSession().createSQLQuery(" select * from FMATF_T_REF_POLIZAS where id_cotizacion =:cotiza ").
			addEntity(FmatfTRefPolizas.class).
			setParameter("cotiza", cotiza).
			list();
	}
	
	public void attachDirty(FmatfTRefPolizas instance) {
		log.debug("attaching dirty FmatfTRefPolizas instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
}
