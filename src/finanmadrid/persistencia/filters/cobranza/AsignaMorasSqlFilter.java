package finanmadrid.persistencia.filters.cobranza;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlAsignaMoras;

public class AsignaMorasSqlFilter extends SqlFilter {
	private String creditosSinMora;
	
	public AsignaMorasSqlFilter(String creditosSinMora) {
		this.creditosSinMora = creditosSinMora;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlAsignaMoras.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" amorti.ID_OPER as id_oper  ");
		stringSqlQuery.append(" , amorti.NUMERO_RECIBO as recibo  ");
		stringSqlQuery.append(" , nvl(p.importe,0) pena  ");
		stringSqlQuery.append(" , nvl(p.iva,0)     pena_iva  ");


		stringSqlQuery.append(" , case when op.fecha_activacion < to_date('31/07/2013','dd/mm/yyyy') then  ");
		//TODO: Validar factor IVA
		stringSqlQuery.append(" round (((max(amorti.AMORTIZACION)+max(amorti.EXTRA)+max(amorti.INTERES)+max(amorti.IVA))*(0.10))-(((max(amorti.AMORTIZACION)+max(amorti.EXTRA)+max(amorti.INTERES)+max(amorti.IVA))*(0.10))*(0.16)),2) else  ");
		stringSqlQuery.append(" round ((((.0016)) ");
		stringSqlQuery.append(" * ");
		stringSqlQuery.append(" (trunc(sysdate) - trunc(amorti.FECHA_FIN+1)) ");
		stringSqlQuery.append(" * ");
		stringSqlQuery.append(" (case when  SUM(NVL(cobr.amortizacion,0) + NVL(cobr.interes,0) + NVL(cobr.iva,0)) < ROUND(NVL(amorti.amortizacion,0) + NVL(amorti.interes,0) +  ");
		stringSqlQuery.append(" NVL(amorti.iva,0) +  NVL(amorti.extra,0),2) and amorti.fecha_fin <= add_months(last_day(trunc(sysdate)),-1)   ");
		stringSqlQuery.append(" then  nvl(amorti.amortizacion,0)  + nvl(amorti.extra,0) + nvl(amorti.interes,0)+ nvl(amorti.iva,0) - SUM(NVL(cobr.amortizacion,0) + NVL(cobr.interes,0) + NVL(cobr.iva,0))  ");
		stringSqlQuery.append(" else 0 end) ");
		stringSqlQuery.append(" ) ");
		stringSqlQuery.append(" - ");
		stringSqlQuery.append(" ( ");
		stringSqlQuery.append(" ( ");
		stringSqlQuery.append(" ((.0016)) ");
		stringSqlQuery.append(" * ");
		stringSqlQuery.append(" (trunc(sysdate) - trunc(amorti.FECHA_FIN+1)) ");
		stringSqlQuery.append(" * ");
		stringSqlQuery.append(" (case when  SUM(NVL(cobr.amortizacion,0) + NVL(cobr.interes,0) + NVL(cobr.iva,0)) < ROUND(NVL(amorti.amortizacion,0) + NVL(amorti.interes,0) +  ");
		stringSqlQuery.append(" NVL(amorti.iva,0) +  NVL(amorti.extra,0),2) and amorti.fecha_fin <= add_months(last_day(trunc(sysdate)),-1)   ");
		stringSqlQuery.append(" then  nvl(amorti.amortizacion,0)  + nvl(amorti.extra,0) + nvl(amorti.interes,0)+ nvl(amorti.iva,0) - SUM(NVL(cobr.amortizacion,0) + NVL(cobr.interes,0) + NVL(cobr.iva,0))  ");
		stringSqlQuery.append(" else 0 end ");
		stringSqlQuery.append(" ) ");
		stringSqlQuery.append(" * ");
		//TODO: Validar factor IVA
		stringSqlQuery.append(" (0.16) ");
		stringSqlQuery.append(" ) ");
		stringSqlQuery.append(" ),2) end  ");
		stringSqlQuery.append(" cargo_mora  ");
		stringSqlQuery.append(" , case when op.fecha_activacion < to_date('31/07/2013','dd/mm/yyyy') then   ");
		//TODO: Validar factor IVA
		stringSqlQuery.append(" round (((max(amorti.AMORTIZACION)+max(amorti.EXTRA)+max(amorti.INTERES)+max(amorti.IVA))*(0.10))*(0.16),2) else  ");
		stringSqlQuery.append(" round ((((.0016))*(trunc(sysdate) - trunc(amorti.FECHA_FIN+1)) ");
		stringSqlQuery.append(" * ");
		stringSqlQuery.append(" (case when  SUM(NVL(cobr.amortizacion,0) + NVL(cobr.interes,0) + NVL(cobr.iva,0)) < ROUND(NVL(amorti.amortizacion,0) + NVL(amorti.interes,0) +  ");
		stringSqlQuery.append(" NVL(amorti.iva,0) +  NVL(amorti.extra,0),2) and amorti.fecha_fin <= add_months(last_day(trunc(sysdate)),-1)   ");
		stringSqlQuery.append(" then  nvl(amorti.amortizacion,0)  + nvl(amorti.extra,0) + nvl(amorti.interes,0)+ nvl(amorti.iva,0) - SUM(NVL(cobr.amortizacion,0) + NVL(cobr.interes,0) + NVL(cobr.iva,0)) ");
		stringSqlQuery.append(" else 0 end) ");
		//TODO: Validar factor IVA
		stringSqlQuery.append(" *(0.16) ");
		stringSqlQuery.append(" ),2) end cargo_mora_iva "); 		
		
//		stringSqlQuery.append(" , case when op.fecha_activacion < to_date('31/07/2013','dd/mm/yyyy') then  ");
//		stringSqlQuery.append(" round (((max(amorti.AMORTIZACION)+max(amorti.EXTRA)+max(amorti.INTERES)+max(amorti.IVA))*(0.10))-(((max(amorti.AMORTIZACION)+max(amorti.EXTRA)+max(amorti.INTERES)+max(amorti.IVA))*(0.10))*(0.16)),2) else  ");
//		stringSqlQuery.append(" round ((((.0016))*(trunc(sysdate) - trunc(amorti.FECHA_FIN+1))*(max(amorti.AMORTIZACION)+max(amorti.EXTRA)+max(amorti.INTERES)+max(amorti.IVA)))-((((.0016))*(trunc(sysdate) - trunc(amorti.FECHA_FIN+1))*(max(amorti.AMORTIZACION)+max(amorti.EXTRA)+max(amorti.INTERES)+max(amorti.IVA)))*(0.16)),2) end cargo_mora  ");
//
//		stringSqlQuery.append(" , case when op.fecha_activacion < to_date('31/07/2013','dd/mm/yyyy') then   ");
//		stringSqlQuery.append(" round (((max(amorti.AMORTIZACION)+max(amorti.EXTRA)+max(amorti.INTERES)+max(amorti.IVA))*(0.10))*(0.16),2) else  ");
//		stringSqlQuery.append(" round ((((.0016))*(trunc(sysdate) - trunc(amorti.FECHA_FIN+1))*(max(amorti.AMORTIZACION)+max(amorti.EXTRA)+max(amorti.INTERES)+max(amorti.IVA))*(0.16) ),2) end cargo_mora_iva  ");

		
		
		
		stringSqlQuery.append(" , amorti.FECHA_FIN+1 as fecha_vigencia  ");

//		stringSqlQuery.append(" ,case when  SUM(NVL(cobr.amortizacion,0) + NVL(cobr.interes,0) + NVL(cobr.iva,0)) < ROUND(NVL(amorti.amortizacion,0) + NVL(amorti.interes,0) +  ");
//		stringSqlQuery.append(" NVL(amorti.iva,0) +  NVL(amorti.extra,0),2) and amorti.fecha_fin <= add_months(last_day(trunc(sysdate)),-1)   ");
//		stringSqlQuery.append(" then  nvl(amorti.amortizacion,0)  + nvl(amorti.extra,0) + nvl(amorti.interes,0)+ nvl(amorti.iva,0) - SUM(NVL(cobr.amortizacion,0) + NVL(cobr.interes,0) + NVL(cobr.iva,0)) +   ");
//		stringSqlQuery.append(" (sum(nvl(mora.mora,0))+sum(nvl(mora.mora_iva,0)) )   else 0 end   as total_vencido  ");
//
//		stringSqlQuery.append(" ,(trunc(sysdate) - trunc(amorti.FECHA_FIN+1)) dias ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from AMORTIZACIONES amorti  ");
		stringSqlQuery.append(" inner join operaciones op on amorti.id_oper = op.id_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on op.id_pros_oper = pro.id_pros_oper and pro.cve_status in(7,8,19) ");
		stringSqlQuery.append(" left outer join COBROS_AMORTIZACION cobr on amorti.NUMERO_RECIBO=cobr.NUMERO_RECIBO and amorti.ID_OPER=cobr.ID_OPER  ");
		stringSqlQuery.append(" left outer join penalizaciones p on p.id_oper = amorti.id_oper and p.aux_1 = amorti.numero_recibo  ");

		stringSqlQuery.append(" LEFT OUTER JOIN  ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" p.id_oper ");
		stringSqlQuery.append(" , p.aux_1 numero_recibo_mora ");
		stringSqlQuery.append(" , p.id_penalizacion   ");
		stringSqlQuery.append(" , sum(nvl(p.importe,0)) mora ");
		stringSqlQuery.append(" , sum(nvl(p.iva,0))     mora_iva   ");
		stringSqlQuery.append(" , sum(nvl(cbr.importe,0)) mora_cobro   ");
		stringSqlQuery.append(" , sum(nvl(p.importe,0) + nvl(p.iva,0) - nvl(cbr.importe,0)) mora_diferencia ");

		stringSqlQuery.append(" from penalizaciones p   ");
		stringSqlQuery.append(" inner join operaciones op on p.id_oper = op.id_oper        ");
		stringSqlQuery.append(" left join  ");
		stringSqlQuery.append(" ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" cp.id_penalizacion ");
		stringSqlQuery.append(" , nvl(cp.importe,0) importe ");
		stringSqlQuery.append(" , nvl(cp.iva,0) importe_iva   ");
		stringSqlQuery.append(" from cobros_penalizacion cp    ");
		stringSqlQuery.append(" group by cp.id_penalizacion,cp.importe,cp.iva   ");
		stringSqlQuery.append(" ) cbr on p.id_penalizacion = cbr.id_penalizacion    ");
		stringSqlQuery.append(" group by p.id_oper, p.aux_1,p.id_penalizacion   ");
		stringSqlQuery.append(" ) mora on amorti.id_oper = mora.id_oper and amorti.numero_recibo = mora.numero_recibo_mora  ");

		stringSqlQuery.append(" and amorti.FECHA_FIN< to_date('"+Parser.shDate(new Date())+"','dd/mm/yyyy')  ");
		stringSqlQuery.append(" group by amorti.ID_OPER , amorti.NUMERO_RECIBO , amorti.FECHA_INICIO , amorti.FECHA_FIN  ");
		stringSqlQuery.append(" ,p.importe,p.iva,op.fecha_activacion,op.id_oper  ");
		stringSqlQuery.append(" ,amorti.amortizacion,amorti.interes,amorti.iva,amorti.extra ");
		stringSqlQuery.append(" having max(amorti.AMORTIZACION)+max(amorti.EXTRA)+max(amorti.INTERES)+max(amorti.IVA)  ");
		stringSqlQuery.append(" >sum(case when cobr.AMORTIZACION is null then 0 else cobr.AMORTIZACION end)  ");
		stringSqlQuery.append(" +sum(case when cobr.INTERES is null then 0 else cobr.INTERES end)  ");
		stringSqlQuery.append(" +sum(case when cobr.IVA is null then 0 else cobr.IVA end)  ");
		stringSqlQuery.append(" and trunc(sysdate) > trunc(amorti.FECHA_FIN+1) ");
		stringSqlQuery.append(" and p.importe is null and p.iva is null ");
		
		stringSqlQuery.append(" and op.id_oper not in( ");
		stringSqlQuery.append(" "+creditosSinMora+" ");
		stringSqlQuery.append(" ) ");
		
		
		stringSqlQuery.append(" order by amorti.NUMERO_RECIBO ");
		
	}

	public String getCreditosSinMora() {
		return creditosSinMora;
	}

	public void setCreditosSinMora(String creditosSinMora) {
		this.creditosSinMora = creditosSinMora;
	}

	
	
	
}
