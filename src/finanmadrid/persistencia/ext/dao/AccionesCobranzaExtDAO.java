package finanmadrid.persistencia.ext.dao;

import org.hibernate.Session;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.AccionesCobranza;

public class AccionesCobranzaExtDAO extends BaseHibernateDAO  {
	
	
	public Long maxId() {
		return (Long) getSession().createQuery("select max(idAcccionCobranza) + 1 from AccionesCobranza ").uniqueResult();
	}


	/**
	 * Codigo: memoria rota
	 * 
	 * @param relDetCarte
	 * @return
	 */
	public AccionesCobranza findNext(Object relDetCarte) {
		Session session = getSession();
		try {
			if (relDetCarte == null)
				return null;
			return (AccionesCobranza) session.createQuery("from AccionesCobranza " + "where catActividadCobranza.idActividad = 1 and relDetalleCartera.idRelDetalleCartera = :rdc ").setParameter("rdc", relDetCarte).uniqueResult();
		
		} finally {
			session.close();
		}
	}

	
	public void attachDirty(AccionesCobranza instance) {
		try {
			if (instance.getIdAcccionCobranza() == null) {
				instance.setIdAcccionCobranza(maxId());
			}
			getSession().saveOrUpdate(instance);
		} catch (RuntimeException re) {
			re.printStackTrace();
			throw re;
		}
	}

}
