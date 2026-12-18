package finanmadrid.persistencia.ext.dao;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Pattern;
import finanmadrid.persistencia.pojo.CatBancos;
import finanmadrid.persistencia.pojo.FmatfTSaldosDevoluciones;
@SuppressWarnings("unchecked")
public class CatBancosExtDAO extends BaseHibernateDAO
{
	private static final Log log = LogFactory.getLog(CatBancosExtDAO.class);
	
	public static List<Pattern> mkCriteria(CatBancos find)
	{
		List<Pattern> exp = new ArrayList<Pattern>();
		if(find == null)
			return exp;
		if(find.getDescripcion()!= null)
		{
			Pattern pat = new Pattern();
			pat.setName("descripcion");
			pat.setAtt(find.getDescripcion());
			exp.add(pat);
		}
		if(find.getIdBanco()!= null)
		{
			Pattern pat = new Pattern();
			pat.setName("idBanco");
			pat.setAtt(find.getIdBanco());
			exp.add(pat);
		}
		if(find.getCveBanco()!= null)
		{
			Pattern pat = new Pattern();
			pat.setName("cveBanco");
			pat.setAtt(find.getCveBanco());
			exp.add(pat);
		}
		return exp;
	}
	
	public List<CatBancos> findBy(CatBancos find)
	{
		Criteria cite = getSession().createCriteria(CatBancos.class);
		List<Pattern> exp = mkCriteria(find);
		for(int i=0; i<exp.size(); i++)
		{
			Pattern pat = (Pattern) exp.get(i);
			cite.add(Expression.eq(pat.getName(),pat.getAtt()));
		}
		return cite.list();
	}

	/**
	 * Codigo: memoria rota
	 */
	public List<CatBancos> findAll() {
		Session session = getSession();
		log.debug("finding all Bancos");
		try {
			String queryString = "from finanmadrid.persistencia.pojo.CatBancos "+
			"order by descripcion";
			Query queryObject = session.createQuery(queryString);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find by property name failed", re);
			throw re;
		} finally {
			session.close();
		}
	}
	
	public List<CatBancos> findCollectionIn(String propertyName, Collection restricciones) {
		Criteria cite = getSession().createCriteria(CatBancos.class);
		if(restricciones != null && propertyName != null ){
			cite.add(Expression.in(propertyName, restricciones));
		}
		return cite.list();
	}
	
	public List<CatBancos> findCollectionNotIn(String propertyName, Collection restricciones) {
		Criteria cite = getSession().createCriteria(CatBancos.class);
		if(restricciones != null && propertyName != null ){
			cite.add(Expression.not(Expression.in(propertyName, restricciones)));
			cite.addOrder(Order.asc("descripcion"));
		}
		return cite.list();
	}

	
	public CatBancos findById(java.lang.Long id) {
		log.debug("getting CatBancos instance with id: " + id);
		try {
			CatBancos instance = (CatBancos) getSession().get(
					"finanmadrid.persistencia.pojo.CatBancos", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	
	public Long FmatfTSaldosDevoluciones(String parametro){
		return ((Long) getSession().createSQLQuery(" " +
			" SELECT id_banco from fmatf_t_saldos_devoluciones where id_oper =:parametro ").setParameter("parametro", parametro).uniqueResult());
	}
	
}
