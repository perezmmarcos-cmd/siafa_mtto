package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosEliminaComi;

public class ConsultarCandidatosVigentesSqlFilter extends SqlFilter {
	
	private String contratos;

	public ConsultarCandidatosVigentesSqlFilter(String contratos) {
		super();
		this.contratos = contratos;
	}

	public ConsultarCandidatosVigentesSqlFilter() {
		super();
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		 
		stringSqlQuery.append(" select rownum indice, t.id_oper , null id_pros_oper , null recibo  ");
		stringSqlQuery.append(" , t.pago , t.monto_exigible - t.pago pendiente   ");
		stringSqlQuery.append(" ,ROUND(t.pago,2) Pago_tot ");
		stringSqlQuery.append(" ,ROUND(t.monto_exigible,2) pago_ex ");
		stringSqlQuery.append(" from (   ");
		stringSqlQuery.append(" select ov.contrato,ov.id_oper , ov.periodo , nvl(exg.mensualidad,0)  exigible_mes   ");
		stringSqlQuery.append(" , nvl(cbr.pago,0) pago   ");
		stringSqlQuery.append(" , nvl(exg.mensualidad,0) + (sum( nvl(exg.mensualidad,0) - nvl(cbr.pago,0)) over (partition by ov.contrato order by ov.periodo asc rows unbounded preceding)  - ( nvl(exg.mensualidad,0) - nvl(cbr.pago,0))) monto_exigible   ");
		stringSqlQuery.append(" from  (   ");
		stringSqlQuery.append(" select v.periodo, op.id_oper, op.contrato   ");
		stringSqlQuery.append(" from (   ");
		stringSqlQuery.append(" select o.id_oper, to_number(o.numero_contrato) contrato   ");
		stringSqlQuery.append(" from operaciones o   ");
		stringSqlQuery.append(" ) op , ( select v.ID_PERIODO, v.PERIODO   ");
		stringSqlQuery.append(" from vw_fecha_periodo_conta v   ");
		stringSqlQuery.append(" union   ");
		stringSqlQuery.append(" select 0 ID_PERIODO , '200806' periodo   ");
		stringSqlQuery.append(" from cat_periodos_contables cpc   ");
		stringSqlQuery.append(" where cpc.id_periodo = 1  ) v   ");
		stringSqlQuery.append(" ) ov left outer join (   ");
		stringSqlQuery.append(" select a.id_oper   ");
		stringSqlQuery.append(" , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm') periodo   ");
		stringSqlQuery.append(" , sum(case when a.fecha_inicio < a.fecha_fin then a.amortizacion + a.extra + a.interes + a.iva else 0 end) mensualidad   ");
		stringSqlQuery.append(" from  amortizaciones a   ");
		stringSqlQuery.append(" group by a.id_oper ");
		stringSqlQuery.append(" , to_char(case when last_day(a.fecha_fin) <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else last_day(a.fecha_fin) end,'yyyymm')   ");
		stringSqlQuery.append(" ) exg on ov.id_oper = exg.id_oper and ov.periodo = exg.periodo   ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append(" select ant.id_oper   ");
		stringSqlQuery.append(" , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm') periodo   ");
		stringSqlQuery.append(" , sum(case when ant.tipo_cobro = 'cuenta' then ant.cobro_disperso else 0 end + case when ant.tipo_cobro = 'normal' then ant.cobro_disperso else 0 end) pago   ");
		stringSqlQuery.append(" from (   ");
		stringSqlQuery.append(" select ca.id_oper                                   ");
		stringSqlQuery.append(" , last_day(case when c.fecha_cobro < add_months(a.fecha_fin+1,-1)   then add_months(c.fecha_cobro,1) ");
		stringSqlQuery.append(" else   ");
		stringSqlQuery.append(" case when c.fecha_cobro > a.fecha_fin ");
		stringSqlQuery.append(" then add_months(c.fecha_cobro,-1) ");
		stringSqlQuery.append(" else c.fecha_cobro ");
		stringSqlQuery.append(" end   ");
		stringSqlQuery.append(" end)  mes_aplicacion   ");
		stringSqlQuery.append(" , c.fecha_cobro                 ");
		stringSqlQuery.append(" , case when trunc(a.fecha_inicio) = trunc(a.fecha_fin) then 'capital' else case when c.fecha_cobro < a.fecha_inicio then 'cuenta' else 'normal' end end tipo_cobro   ");
		stringSqlQuery.append(" , nvl(ca.amortizacion,0) + nvl(ca.interes,0) + nvl(ca.iva,0) cobro_disperso   ");
		stringSqlQuery.append(" from cobros_amortizacion ca   ");
		stringSqlQuery.append(" inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append(" inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append(" inner join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append(" order by c.fecha_cobro desc ");
		stringSqlQuery.append(" ) ant   ");
		stringSqlQuery.append(" group by ant.id_oper   ");
		stringSqlQuery.append(" , to_char(case when ant.mes_aplicacion <= to_date('30/06/2008','dd/mm/yyyy') then to_date('30/06/2008','dd/mm/yyyy') else ant.mes_aplicacion end,'yyyymm')   ");
		stringSqlQuery.append(" ) cbr on ov.id_oper = cbr.id_oper and ov.periodo = cbr.periodo ");
		stringSqlQuery.append(" ) t   ");
		stringSqlQuery.append(" inner join operaciones op on t.id_oper= op.id_oper ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");

		stringSqlQuery.append(" where t.periodo ='202106' ");
		stringSqlQuery.append(" and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append(" and ROUND(t.monto_exigible,2)  <= 0  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {

	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosEliminaComi.class);		
	}

}
