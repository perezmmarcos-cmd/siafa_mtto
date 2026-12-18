package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.logging.Logger;

import java.util.Date;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Session;
import org.hibernate.Transaction;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable.ModoSaldo;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.SaldosImpagados;

/**
 *  class SaldosImpagadosExtDAO
 *  clase para interactuar con los saldos de las operaciones, condiciones de pago
 *  SaldosImpagadosRDAO es el archivo de recursos destinado a las fuentes de datos.
 */
public class SaldosImpagadosExtDAO extends BaseHibernateDAO {
	private static final Log log = LogFactory.getLog(SaldosImpagadosExtDAO.class);
	
	public SaldosImpagados findById(Long id, String psts) {
		updSaldoOper(id, psts);
		return findById(id);
	}
	
	public SaldosImpagados findById(java.lang.Long id) {
		log.debug("getting SaldosImpagados instance with id: " + id);
		try {
			SaldosImpagados instance = (SaldosImpagados) getSession().get("finanmadrid.persistencia.pojo.SaldosImpagados", id);
			return instance;
		} catch (RuntimeException re) {
			log.error("get failed", re);
			throw re;
		}
	}
	
	public boolean updAllSaldos(String psts) {
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {
			Logger.log(Logger.INFO, SaldosImpagadosExtDAO.class.getName() + " updAllSaldos: " + session.createSQLQuery(" delete saldos_impagados ").executeUpdate() + " to "
					+ session.createSQLQuery(" insert into saldos_impagados " + mkSaldoOper(ModoSaldo.ALL.getModo(), psts)).executeUpdate());
			tx.commit();
			return true;
		} catch (Exception e) {
			tx.rollback();
			Logger.log(Logger.ERROR, getClass().getName() + " Error:findByIdAllSts " + e.getMessage());
			return false;
		} finally {
			session.close();
		}
	}
	
	/**
	 * vive en una transaccion anidada, se tiene que cambiar arquitectura
	 * @param oper
	 * @return
	 */
	public SaldosImpagados findByIdAllSts(Object oper) {
		if (oper == null)
			return null;
		try {
			return (SaldosImpagados) getSession().createSQLQuery(" select id_Oper, saldo saldos_Impagados, recibos recibos_Impagados, ria num_Recibo_Ria from (" + mkSaldoOper(ModoSaldo.ALL_STS.getModo(), null) + ")").addEntity(SaldosImpagados.class).setParameter("oper", oper).uniqueResult();
		} catch (Exception e) {
			Logger.log(Logger.ERROR, getClass().getName() + " Error:findByIdAllSts " + e.getMessage());
			return null;
		}
	}

	
	private String mkSaldoOper(int op, String psts) {
		return mkSaldoOper(op, 1, psts);
	}

	/**
	 * @see mkSaldoOper(int op, int thx, Date dt)
	 * @return
	 */
	private String mkSaldoOper(int op, int thx, String psts) {
		return mkSaldoOper(op, thx, null, psts);
	}

	/**
	 * obtener la cadena de consulta de saldos impagados a una fecha segun
	 * estatus y dias de gracia
	 * 
	 * @param op
	 *            status de consulta impagados
	 * @param thx
	 *            dias de gracia
	 * @param dt
	 *            fecha referencia de impagados
	 * @param psts
	 *            parametro de status a actualizar
	 * @return
	 */
	private String mkSaldoOper(int op, int thx, Date dt, String psts) {
		String sql=SourceSqlParameters.saldosImpagadosRDAO.getMessage("saldoImpa", (op == ModoSaldo.ALL_STS.getModo() ? "" : " and po.cve_status in (" + psts + ") "), thx, (op == ModoSaldo.ONE.getModo() || op == ModoSaldo.ALL_STS.getModo() ? " where si.id_oper =:oper " : ""), (dt == null ? "sysdate"
				: "to_date('" + Parser.shDate(dt) + "','dd/mm/rrrr')"));
		return sql;
	}

	

	private boolean updSaldoOper(Object oper, String psts) {
		if (oper == null)
			return false;
		Session session = getSession();
		Transaction tx = session.beginTransaction();
		try {
			Logger.log(Logger.INFO, getClass().getName() + " saldo oper: " + oper + " : " + session.createSQLQuery(" delete saldos_impagados where id_oper =:oper ").setParameter("oper", oper).executeUpdate() + " to "
					+ session.createSQLQuery(" insert into saldos_impagados " + mkSaldoOper(ModoSaldo.ONE.getModo(), psts)).setParameter("oper", oper).executeUpdate());
			tx.commit();
			return true;
		} catch (Exception e) {
			tx.rollback();
			Logger.log(Logger.ERROR, getClass().getName() + " Error:findByIdAllSts " + e.getMessage());
			return false;
		} finally {
			session.close();
		}

	}

}
