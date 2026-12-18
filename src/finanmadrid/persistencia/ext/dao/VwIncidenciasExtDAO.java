package finanmadrid.persistencia.ext.dao;

import hildebrando.framework.logging.Logger;

import java.math.BigDecimal;

import finanmadrid.bo.DAO.session.BaseHibernateDAO;
import finanmadrid.persistencia.ext.sqlQuery.SourceSqlParameters;

public class VwIncidenciasExtDAO extends BaseHibernateDAO 
{
	
	public BigDecimal incidenciasCount(Long idOper)
	{	
		return (BigDecimal)getSession().createSQLQuery(
				" select count(*) as incidencias  "+
				" from (    "+
				"     select a.id_oper   "+
				"     , a.numero_recibo   "+
				"     , a.fecha_fin + 1 fecha_vencimiento   "+
				"     , ccb.fecha_liquidacion   "+
				"     , nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) dias  "+
				"     , case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) <= 0 and nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5 then 1 else 0 end Se_pago_desp_gracia   "+
				"     , case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) < 100 and months_between(nvl(ccb.fecha_liquidacion, sysdate), (a.fecha_fin)) + 5 > 6 then 1 else 0 end Debe_menos_100_mas_30dias  "+
				"     , case when a.amortizacion - nvl(ccb.cobro_amortizacion, 0) >= 100 and nvl(ccb.fecha_liquidacion, sysdate) -(a.fecha_fin) >5 then 1 else 0 end Debe_mas_100_mas_5dias    "+
				"     from amortizaciones a   "+
				"      left outer join (  "+
				"       select cb.id_oper  "+
				"       , cb.numero_recibo  "+
				"        , sum(cb.amortizacion) cobro_amortizacion, sum(cb.interes) c_interes  "+
				"       , sum(cb.iva) c_Iva, max(cb.fecha_cobro) fecha_liquidacion   "+
				"        from vw_cobros_aplicados cb  "+
				"       group by cb.id_oper  "+
				"       , cb.numero_recibo  "+
				"      ) ccb on a.id_oper = ccb.id_oper and a.numero_recibo = ccb.numero_recibo   "+
				"     where a.fecha_fin <= sysdate and ccb.fecha_liquidacion is not NULL  "+
				"      and a.id_oper = "+idOper+" "+
				"      and (  "+
				"       (a.amortizacion - nvl(ccb.cobro_amortizacion, 0) <= 0 and nvl(ccb.fecha_liquidacion, sysdate) - (a.fecha_fin) > 5 )   "+
				"       or  (a.amortizacion - nvl(ccb.cobro_amortizacion, 0) >= 100 and nvl(ccb.fecha_liquidacion, sysdate) -(a.fecha_fin) >5)  "+
				"       or  (a.amortizacion - nvl(ccb.cobro_amortizacion, 0) < 100 and months_between(nvl(ccb.fecha_liquidacion, sysdate), (a.fecha_fin)) + 5 > 6)  "+
				"     )  "+
				"  ) inc  ").uniqueResult();
			
		
	}
	
	public Long findIncideOper(Object oper)
	{
		Long solve = 0l;
		try {
			Object incides[] =(Object[]) getSession().createSQLQuery(SourceSqlParameters.basePagosRDAO.getMessage("incidencias")).setParameter("oper", oper).uniqueResult();
			if(incides == null || incides.length < 2 || incides[1] == null)
				return solve;
			return ((BigDecimal)incides[1]).longValue();
		} catch (RuntimeException re) {
			Logger.log(Logger.ERROR, getClass().getName() + " Error:findIncidencias " + re.getMessage());
			return solve;
		}
	}

}

