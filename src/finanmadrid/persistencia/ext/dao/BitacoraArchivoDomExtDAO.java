package finanmadrid.persistencia.ext.dao;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Projections;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.pojo.BitacoraArchivoDom;

@SuppressWarnings("unchecked")
public class BitacoraArchivoDomExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(BitacoraArchivoDomExtDAO.class);
	
	// agregar a esta consulta el parametro de id_banco
	/**
	 * Codigo: memoria rota
	 * 
	 * @param fechaCreacion1
	 * @param fechaCreacion2
	 * @param idBanco
	 * @return
	 */
	public int consecutivo(Date fechaCreacion1, Date fechaCreacion2, String idBanco)
	{
		Session session = getSession();
		try {
			int totalRegistros = 0;
			Criteria cri = session.createCriteria(BitacoraArchivoDom.class);	
			if(fechaCreacion1 != null && fechaCreacion2 != null) 
			{
				
				Criterion idBancoC = Expression.eq("catBancos.idBanco",Parser.mkLong(idBanco));
				cri.add(Expression.between("fechaCreacion", fechaCreacion1,fechaCreacion2));
				cri.add(idBancoC);
			}	
			List<BitacoraArchivoDom> valores = cri.setProjection(Projections.projectionList().add(Projections.rowCount())).list();
			for (Object o:valores)
			{
				totalRegistros = Integer.parseInt(o.toString());
			}
			return totalRegistros + 1;		
		} finally {
			session.close();
		}
	}
	
	public void attachDirty(BitacoraArchivoDom instance) {
		log.debug("attaching dirty BitacoraArchivoDom instance");
		try {
			getSession().saveOrUpdate(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
}
