package finanmadrid.persistencia.ext.dao;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.DAO.MoralesDAO;
import finanmadrid.persistencia.pojo.FmatFtExpedienteCibanco;
import finanmadrid.persistencia.pojo.FmatfTAccionistaMoral;
import finanmadrid.persistencia.pojo.Morales;
@SuppressWarnings("unchecked")
public class MoralesExtDAO extends MoralesDAO 
{
	private static final Log log = LogFactory.getLog(MoralesDAO.class);
	
    public Long maxIdMorales() 
    {
    	try 
    	{
    		String queryString ="select nvl(max(idPersona),0) + 1 from Morales";
    		Query queryObject = getSession().createQuery(queryString);			 
    		return (Long) queryObject.uniqueResult();
    	} catch (RuntimeException re) {
    		log.error("find by property name failed", re);
    		throw re;
    	}
    }
    
	public void save(Morales instance) 
	{
		if(instance != null && instance.getRfc() != null)
			instance.setRfc(instance.getRfc().trim());
		super.save(instance);
	}

	/**
	 * Regresa una lista de personas morales filtrado por el objeto Morales si no encuentra valores regresa null
	 * 
	 * @param moral
	 * @return
	 */
	public List<Morales> findBy(Morales moral) {
		List<Morales> moralesList = null;
		if (moral != null) {
			try {
				Criteria crit = getSession().createCriteria(Morales.class);

				if (moral.getIdPersona() != null) {
					crit.add(Expression.eq("idPersona", moral.getIdPersona()));
				}
				if (moral.getRazonSocial() != null) {
					crit.add(Expression.eq("razonSocial", moral.getRazonSocial()));
				}
				if (moral.getRfc() != null) {
					crit.add(Expression.eq("rfc", moral.getRfc()));
				}
				moralesList = crit.list();
			} catch (RuntimeException re) {
				log.error("find by example failed", re);
				throw re;
			}
		}
		return moralesList;
	}
	
	
	public void attachDirty(Morales instance) 
	{
		if(instance != null && instance.getRfc() != null){
			instance.setRfc(instance.getRfc().trim());
		}
		if (instance.getIdPersona() == null){
			instance.setIdPersona(maxIdMorales());
		}
		super.attachDirty(instance);
	}
	
	/**
	 * Obtiene una persona moral con su rfc
	 * @param rfc
	 * @return
	 */
	public Morales findUniqueByRfc(String rfc) {
		try {
			String queryString = "from Morales as model where model.rfc = :rfcParam";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("rfcParam", rfc);
			return (Morales) queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	public FmatfTAccionistaMoral findUniqueByFmatfTAccionistaMoral(Long idPersona) {
		try {
			String queryString = "from FmatfTAccionistaMoral as model where model.morales.idPersona = :idPersona";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("idPersona", idPersona);
			return (FmatfTAccionistaMoral) queryObject.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		}
	}
	
	// IMPLEMENTACION DE VIEJA ESCUELA PARA MARCA DE EXPEDIENTES CIBANCO EN MORALES
	/**
	 * consultar fmatf_t_expediente_cibanco por idProsOper
	 * @param idProsOper
	 * @return
	 */
	public List<FmatFtExpedienteCibanco> consultarExpedienteCibancoPorId(Long idProsOper) {
		List<FmatFtExpedienteCibanco> fmatFtExpedienteCibancoList = null;
		if (idProsOper != null) {
			try {
				Criteria crit = getSession().createCriteria(FmatFtExpedienteCibanco.class);

				if (idProsOper!= null) {
					crit.add(Expression.eq("prospectoOperaciones.idProsOper", idProsOper));
				}
				fmatFtExpedienteCibancoList = crit.list();
			} catch (RuntimeException re) {
				log.error("find by example failed", re);
				throw re;
			}
		}
		return fmatFtExpedienteCibancoList;
	}
	
	/**
	 * determinar si necesita id maximo el objeto
	 * @param instance
	 */
	public void attachDirtyExpedienteCibanco(FmatFtExpedienteCibanco instance) {
		if (instance.getIdExpedienteCibanco()== null){
			instance.setIdExpedienteCibanco(maxIdExpedienteCibanco());
		}
		attachDirtyExpedienteCibancoBase(instance);
	}
	/**
	 * guarda el dato de FmatFtExpedienteCibanco
	 * @param instance
	 */
	public void attachDirtyExpedienteCibancoBase(FmatFtExpedienteCibanco instance){
		log.debug("attaching dirty FmatFtExpedienteCibanco instance");
		try {
			getSession().save(instance);
			log.debug("attach successful");
		} catch (RuntimeException re) {
			log.error("attach failed", re);
			throw re;
		}
	}
	
	/**
	 * obtener maximo id de la tabla fmatf_t_expediente_cibanco
	 * @return
	 */
    public Long maxIdExpedienteCibanco() {
    	try 
    	{
    		String queryString ="select nvl(max(idExpedienteCibanco),0) + 1 from FmatFtExpedienteCibanco";
    		Query queryObject = getSession().createQuery(queryString);			 
    		return (Long) queryObject.uniqueResult();
    	} catch (RuntimeException re) {
    		log.error("find by property name failed", re);
    		throw re;
    	}
    }
	
}
