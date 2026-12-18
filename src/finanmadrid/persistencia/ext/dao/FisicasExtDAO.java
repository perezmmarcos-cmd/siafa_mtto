package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.criterion.Expression;

import finanmadrid.persistencia.DAO.FisicasDAO;
import finanmadrid.persistencia.pojo.CatClavesBanxico;
import finanmadrid.persistencia.pojo.Fisicas;

@SuppressWarnings("unchecked")
public class FisicasExtDAO extends FisicasDAO {
	private static final Log log = LogFactory.getLog(FisicasDAO.class);
	
	public Long maxId() {
		log.debug("finding max idFisicas ");
	      try {
	         String queryString = "select nvl(max(model.idPersona),0) + 1 from Fisicas as model";
	         Query queryObject = getSession().createQuery(queryString);			 
			 return (Long) queryObject.uniqueResult();
	      } catch (RuntimeException re) {
	         log.error("find by property name failed", re);
	         throw re;
	      }
	}

	public Long maxIdAccesorio() {
		return maxId();
	}
	
	/**
	 * Obtiene una persona fisica con su rfc
	 * 
	 * @param rfc
	 * @return
	 */
	public Fisicas findUniqueByRfc(String rfc) {
		try {
			String queryString = "from Fisicas as model where model.rfc = :rfcParam";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("rfcParam", rfc);
			return (Fisicas) queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}

	/**
	 * Regresa una lista de personas morales filtrado por el objeto Morales si
	 * no encuentra valores regresa null
	 * 
	 * @param fisica
	 * @return
	 */
	public List<Fisicas> findBy(Fisicas fisica) {
		List<Fisicas> fisicasList = null;
		if (fisica != null) {
			try {
				Criteria crit = getSession().createCriteria(Fisicas.class);

				if (fisica.getIdPersona() != null) {
					crit.add(Expression.eq("idPersona", fisica.getIdPersona()));
				}
				if (fisica.getNombre() != null) {
					crit.add(Expression.eq("nombre", fisica.getNombre()));
				}
				if (fisica.getPaterno() != null) {
					crit.add(Expression.eq("paterno", fisica.getPaterno()));
				}
				if (fisica.getMaterno() != null) {
					crit.add(Expression.eq("materno", fisica.getMaterno()));
				}
				if (fisica.getRfc() != null) {
					crit.add(Expression.eq("rfc", fisica.getRfc()));
				}
				fisicasList = crit.list();
			} catch (RuntimeException re) {
				log.error("find by example failed", re);
				throw re;
			}
		}
		return fisicasList;
	}
	
	/**
	 * Regresa la instancia de un detached objetc, en caso de que no exista,
	 * regresa una instancia nueva del objecto
	 * 
	 * @param fisicas
	 * @return
	 */
	public Fisicas getFisica(Fisicas fisicaParam){
		Fisicas fisica = null;
		if (fisicaParam != null){
			if (fisicaParam.getIdPersona() != null){
				fisica = (Fisicas) getSession().get(Fisicas.class,
						fisicaParam.getIdPersona());
			} else {
				fisica = fisicaParam;
			}
		} else {
			fisica = new Fisicas();
		}
		return fisica;
	}
	 
	/**
	 * 
	 */
	public void attachDirty(Fisicas instance) {
		log.debug("attaching dirty Fisicas instance");
		
		if (instance.getIdPersona() == null){
			instance.setIdPersona(this.maxId());
		}
		try {
			super.attachDirty(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	public CatClavesBanxico getClaveBanxico(Long cveClaveBanxico){
		try {
			String queryString = "from CatClavesBanxico as model where model.cveClaveBanxico = :cveClaveBanxico";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("cveClaveBanxico", cveClaveBanxico);
			return (CatClavesBanxico) queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("No se pudo obtener el objeto de CatClavesBanxico", re);
			throw re;
		}
	}
}
