package finanmadrid.persistencia.ext.dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.DAO.AmortizacionesDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;
import finanmadrid.persistencia.pojo.Amortizaciones;
import finanmadrid.persistencia.pojo.Operaciones;
import finanmadrid.persistencia.pojo.SqlSaldosAmortiza;

@SuppressWarnings("unchecked")
public class AmortizacionesExtDAO extends AmortizacionesDAO implements java.io.Serializable
{
	private static final long serialVersionUID = 1L;
	private static final Log log = LogFactory.getLog(AmortizacionesDAO.class);

	public SqlSaldosAmortiza findSaldosById(Long idOper)
	{
		return (SqlSaldosAmortiza) getSession().createSQLQuery(SourceSqlParameters.amortizaRDAO.getMessage("amortiza_saldos")).
			addEntity(SqlSaldosAmortiza.class).
			setParameter("oper", idOper).
			uniqueResult();
	}
	public List<Amortizaciones> findByProperty(String propertyName, Object value) 
	{
		return super.findByProperty(propertyName, value);
	}
	
	
	/**
	 * 
	 * @param oper objeto operacion 
	 * @param param campo de la sumatoria
	 * @return
	 */
	public Double sumParam(Object oper, String param)
	{
		if(oper == null)
			return 0D;
		Query hql = getSession().createQuery("select sum(" + param + ") from Amortizaciones where id.operaciones=:oper");
		hql.setParameter("oper", oper);
		try{
			return (Double)hql.uniqueResult();
		}catch(Exception e){
			e.printStackTrace();
			return 0D;
		}
	}

	public Long findMin(Operaciones oper)
	{
		Query hql = getSession().createQuery("select min(id.numeroRecibo) from Amortizaciones where id.operaciones=:oper");
		hql.setParameter("oper", oper);
		try{
			return (Long)hql.uniqueResult();
		}catch(Exception e){
			e.printStackTrace();
			return null;
		}
	}
	
		
	public void deleteSince(Operaciones oper,Long recibo)
	{
		
		getSession().createQuery("delete FmatfTAmortizacionesDetalle where id.idOper=:idOper and id.numeroRecibo>:rec").
		setParameter("idOper",oper.getIdOper()).
		setParameter("rec",recibo).
		executeUpdate();
		
		getSession().createQuery("delete Amortizaciones where id.operaciones.idOper=:idOper and id.numeroRecibo>:rec").
			setParameter("idOper",oper.getIdOper()).
			setParameter("rec",recibo).
			executeUpdate();
	}

//	public Double mensualidad(Operaciones oper,Long recibo)
//	{
//		Query hql = getSession().createQuery("select sum(nvl(amortizacion,0) + nvl(iva,0) + nvl(interes,0)) from Amortizaciones where id.operaciones=:oper and id.numeroRecibo=:rec");
//		hql.setParameter("oper", oper);
//		hql.setParameter("rec", recibo);
//		return (Double)hql.uniqueResult();
//	}
	
//	public List findPagosDel(Operaciones oper, Long recibo)
//	{
//		Query hql = getSession().createQuery("from Amortizaciones where id.operaciones=:oper and id.numeroRecibo >:rec");
//		hql.setParameter("oper", oper);
//		hql.setParameter("rec", recibo);
//		return hql.list();
//	}
	
	public Date lastDate(Operaciones oper)
	{
		Query hql = getSession().createQuery("select max(fechaFin) from Amortizaciones where id.operaciones=:oper");
		hql.setParameter("oper", oper);
		return (Date)hql.uniqueResult();
	}
	public List<Amortizaciones> findByOper(Operaciones oper) 
	{
		log.debug("finding all Amortizaciones instances");
		try {
			String queryString = "from Amortizaciones where id.operaciones=:oper order by id.numeroRecibo";
			Query queryObject = getSession().createQuery(queryString);
			queryObject.setParameter("oper", oper);
			return queryObject.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
//	public List<Amortizaciones> findBy(Amortizaciones amortizacion)
//	{
//		Criteria cri = HibernateSessionFactory.getSession().createCriteria(Amortizaciones.class);	
//		if(amortizacion != null){			
//												
//			if(amortizacion.getId().getOperaciones().getIdOper() != null)
//				cri.add(Expression.eq("id.operaciones.idOper", amortizacion.getId().getOperaciones().getIdOper()));						
//		}	
//		return cri.list();
//		
//	}
	
//	public Amortizaciones getRecibo(long idOper, long numeroRecibo){
//		Criteria cri = getSession().createCriteria(Amortizaciones.class);
//		cri.add(Restrictions.eq("id.operaciones.idOper", idOper));
//		cri.add(Restrictions.eq("id.numeroRecibo", numeroRecibo));
//		List lista = cri.list();
//		
//		if (lista==null || lista.size()== 0) {
//			return null;
//		} else {
//			return (Amortizaciones) lista.get(0);
//		}
//		
//	}
	
//	public List getReciboK(long idOper, long numeroRecibo){
//		Criteria cri = getSession().createCriteria(Amortizaciones.class);
//		cri.add(Restrictions.eq("id.operaciones.idOper", idOper));
//		cri.add(Restrictions.eq("id.numeroRecibo", numeroRecibo));
//		List lista = cri.list();
//		
//		if (lista==null || lista.size()== 0) {
//			return null;
//		} else {
//			return lista;
//		}
//		
//	}

	public List<Amortizaciones> findVigenteAt(Object oper, Date at)
	{
		try{
			Query hql = getSession().createQuery("from Amortizaciones where fechaInicio<=:at and fechaFin>=:at and id.operaciones=:oper");
			hql.setParameter("oper", oper);
			hql.setParameter("at", at);
			return hql.list();

		}catch(Exception e){
			return new ArrayList();
		}
	}
	
	public List<Date> findPlazoAct(Object oper)
	{
		try 
		{
			SQLQuery hql= getSession().createSQLQuery(" select FECHA_FIN from amortizaciones WHERE ID_OPER = ? ");
			hql.setParameter(0, oper);
			return hql.list();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	public Date findExtreme(Object oper, String ext)
	{
		try {
			Query hql= getSession().createSQLQuery("select " + ext + "(fecha_fin) + interval '1' day as fecha " +
				"from amortizaciones a " +
					"inner join ( " +
						"select min(numero_recibo) min_rec, max(numero_recibo) max_rec, id_oper	" +
						"from amortizaciones " +
						"group by id_oper " +
					")ae on ae.id_oper = a.id_oper and (min_rec=a.numero_Recibo or max_rec=a.numero_Recibo) " +
				"where a.id_oper= ? ");
			hql.setParameter(0, oper);
			return (Date) hql.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	
//	public Date findExtreme(Object oper, String ext)
//	{
//		try {
//			Query hql= getSession().createSQLQuery("select " + ext + "(fecha_fin) + interval '1' day as fecha " +
//				"from amortizaciones a " +
//					"inner join ( " +
//						"select min(numero_recibo) min_rec, max(numero_recibo) max_rec, id_oper	" +
//						"from amortizaciones " +
//						"group by id_oper " +
//					")ae on ae.id_oper = a.id_oper and (min_rec=a.numero_Recibo or max_rec=a.numero_Recibo) " +
//				"where a.id_oper= ? ");
//			hql.setParameter(0, oper);
//			return (Date) hql.uniqueResult();
//		} catch (RuntimeException re) {
//			log.error("find all failed", re);
//			throw re;
//		}
//	}

	public Date findFinContAct(Object oper)
	{
		return findExtreme(oper, "max");
	}
	
	public Date findIniContAct(Object oper)
	{
		return findExtreme(oper, "min");
	}
	
	
	public Date findFinContIni(Object oper)
	{
		try 
		{
			Query hql= getSession().createSQLQuery(" select CASE WHEN TO_NUMBER(TO_CHAR(op.fecha_firma, 'DD')) > 23 " +
					"THEN ADD_MONTHS(op.fecha_firma - (TO_NUMBER(TO_CHAR(op.fecha_firma, 'DD'))-1), (c.plazo+1)) " +
					"else ADD_MONTHS(op.fecha_firma - (TO_NUMBER(TO_CHAR(op.fecha_firma, 'DD'))-1), c.plazo) end Fe_Fin_Cont "+
				"from prospecto_operaciones po " +
					"inner join prospecto pv on po.id_pros_oper = pv.id_Pros_oper and pv.tipo_Accesorio = 14 and pv.status_Activo = 'S' " +
					"left join prospecto pc on pv.id_accesorio = pc.id_persona and pc.tipo_Accesorio = 8 and pc.status_Activo = 'S' " +
					"right join cotizaciones c on  pc.id_accesorio = c.id_cotizacion " +
					"right join operaciones op on  pv.id_pros_oper = op.id_pros_oper " +
				"where po.id_pros_oper= ? ");
			hql.setParameter(0, oper);
			return (Date) hql.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}

	
	public BigDecimal findMensAct(Object oper){
		try {
			SQLQuery hql= getSession().createSQLQuery(" SELECT MENSUALIDAD FROM VW_TABLA_AMORTIZA WHERE ID_OPER = ? and current_date < fecha_inicio and rownum =1 ");
			hql.setParameter(0, oper);
			return (BigDecimal)hql.uniqueResult();
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	public int findNumPlazAct(Long idOper)
	{
		List <Date> fechas = findPlazoAct(idOper);
		HashSet<Double> hs = new HashSet<Double>(); 
		
		for(Date dt : fechas )
		{
			Calendar c = Calendar.getInstance();
			c.setTime(dt);
			double key = c.get(Calendar.YEAR) * 100;
			key += c.get(Calendar.MONTH);
			hs.add(key);
		}
		return hs.size();
	}
	
//	public BigDecimal buscaReciboPeriodoEnCurso(Object oper)
//	{
//		try 
//		{
//			Query hql= getSession().createSQLQuery(" select a.numero_recibo from amortizaciones a " +
//					" LEFT JOIN vw_fecha_periodo_conta vf ON  vf.abierto = 'S' "+
//					" WHERE "+
//					" a.fecha_fin = vf.Fecha_fin "+
//			        " AND a.id_oper = ? ");
//					
//			hql.setParameter(0, oper);
//			return (BigDecimal)hql.uniqueResult();
//		} catch (RuntimeException re) {
//			log.error("find all failed", re);
//			throw re;
//		}
//	}
	
	/**
	 * Busca recibo no devngado mas reciente
	 * 
	 * @param idOper
	 * @return
	 */
	public BigDecimal buscaReciboNoDevengado(Long idOper) {
		try {
			StringBuilder stringSqlQuery =  new StringBuilder();
			stringSqlQuery.append("SELECT min(a.numero_recibo) numero_recibo ");
			stringSqlQuery.append("FROM amortizaciones a  ");
			stringSqlQuery.append("LEFT OUTER JOIN (  ");
			stringSqlQuery.append("    SELECT ca.id_oper ");
			stringSqlQuery.append("        ,ca.numero_recibo ");
			stringSqlQuery.append("        ,SUM(NVL(ca.amortizacion,0)) capital ");
			stringSqlQuery.append("    FROM cobros_amortizacion ca  ");
			stringSqlQuery.append("    inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
			stringSqlQuery.append("    inner join cobros c on dc.id_cobro = c.id_cobro  ");
			stringSqlQuery.append("    GROUP BY ca.id_oper, ca.numero_recibo  ");
			stringSqlQuery.append(") cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo  ");
			stringSqlQuery.append("where a.id_oper = ? and a.fecha_fin > sysdate and a.amortizacion > nvl(cobros_a.capital,0) ");
			stringSqlQuery.append("group by a.id_oper ");
			
			Query hql= getSession().createSQLQuery(stringSqlQuery.toString());					
			hql.setParameter(0, idOper);
			return (BigDecimal)hql.uniqueResult();
			
		} catch (RuntimeException re) {
			log.error("find all failed", re);
			throw re;
		}
	}
	
	
}

