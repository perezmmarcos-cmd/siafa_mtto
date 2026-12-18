package finanmadrid.persistencia.ext.dao;

import java.util.Date;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Expression;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.pojo.FmatfTBitComisionInteres;
import finanmadrid.persistencia.pojo.FmatfTRelCarenciaTarifa;
import finanmadrid.persistencia.pojo.FmatfTSaldoComisionInteres;
import finanmadrid.persistencia.pojo.tarifas.CatTarifas;
import finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa;

@SuppressWarnings("unchecked")
public class CatTarifasExtDAO extends BaseHibernateDAO {
	
	private static final Log log = LogFactory.getLog(CatTarifasExtDAO.class);
	
	public List<CatTarifas> findVigentes() {

		Session session = getSession();
		try {
			Criteria crite = session.createCriteria(CatTarifas.class);
			crite.add(Expression.le("fechaInicioVigencia", new Date()));
			crite.add(Expression.ge("fechaFinVigencia", new Date()));
			return crite.list();
		} finally {
			session.close();
		}
	}

	public CatTarifas findById(java.lang.Long id) {
		log.debug("getting CatTarifas instance with id: " + id);
		try {
			CatTarifas instance = (CatTarifas) getSession().get(
					"finanmadrid.persistencia.pojo.tarifas.CatTarifas", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	
	public CondicionesTarifa findByIdCondiciones(java.lang.Long id) {
		log.debug("getting CondicionesTarifa instance with id: " + id);
		try {
			CondicionesTarifa instance = (CondicionesTarifa) getSession().get(
					"finanmadrid.persistencia.pojo.tarifas.CondicionesTarifa", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public FmatfTRelCarenciaTarifa findByIdFmatfTRelCarenciaTarifa(Long cveTarifa){
		return (FmatfTRelCarenciaTarifa) getSession().createSQLQuery("" +
				"select * " +
				"from fmatf_t_rel_carencia_tarifa po " +
				"where po.cve_tarifa =:cveTarifa " +
				"").
				addEntity(FmatfTRelCarenciaTarifa.class).
				setParameter("cveTarifa", cveTarifa).
				uniqueResult();
	}
	
	
	public List<FmatfTBitComisionInteres> findByIdBitacoraComisionRecibo(Long idOper, Long recibo){
		Session session = getSession();
		try {
		return getSession().createSQLQuery("" +
				"select * " +
				"from fmatf_t_bit_comision_interes po " +
				"where po.id_oper =:idOper and po.recibo =:recibo " +
				"order by po.recibo asc  ").
				addEntity(FmatfTBitComisionInteres.class).
				setParameter("idOper", idOper).
				setParameter("recibo", recibo).
				list();
		} finally {
			session.close();
		}
	}
	
	public List<FmatfTBitComisionInteres> findByIdBitacoraComision(Long idOper){
		Session session = getSession();
		try {
		return getSession().createSQLQuery("" +
				"select * " +
				"from fmatf_t_bit_comision_interes po " +
				"where po.id_oper =:idOper " +
				"order by po.recibo asc  ").
				addEntity(FmatfTBitComisionInteres.class).
				setParameter("idOper", idOper).
				list();
		} finally {
			session.close();
		}
	}
	
	public List<FmatfTBitComisionInteres> findByIdBitacoraComisionProspecto(Long idProsOper){
		Session session = getSession();
		try {
		return getSession().createSQLQuery("" +
				"select * " +
				"from fmatf_t_bit_comision_interes po " +
				"where po.id_pros_oper =:idProsOper " +
				"order by po.recibo asc  ").
				addEntity(FmatfTBitComisionInteres.class).
				setParameter("idProsOper", idProsOper).
				list();
		} finally {
			session.close();
		}
	}
	
	public List<FmatfTSaldoComisionInteres> findByIdSaldoComision(Long idOper){
		Session session = getSession();
		try {
		return getSession().createSQLQuery("" +
				"select * " +
				"from fmatf_t_saldo_comision_interes gg " +
				"where gg.id_oper =:idOper " +
				" ").
				addEntity(FmatfTSaldoComisionInteres.class).
				setParameter("idOper", idOper).
				list();
	} finally {
		session.close();
	}
}
	
	
}
