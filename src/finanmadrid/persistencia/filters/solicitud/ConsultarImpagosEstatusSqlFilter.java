package finanmadrid.persistencia.filters.solicitud;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.cobros.SqlReestructuraCobro;

public class ConsultarImpagosEstatusSqlFilter extends SqlFilter {
	
	private Long idEstatus; 
	
	public ConsultarImpagosEstatusSqlFilter(Long idEstatus) {
		this.idEstatus = idEstatus;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	
		stringSqlQuery.append(" select id_oper,ID_ESTATUS_CARTERA numero_recibo, count(*) amortizacion, null extra, null interes, null iva, null amortizacion_cobrado, null interes_cobrado, null iva_cobrado, null fecha_inicio,null total_amortiza, null total_cobro   from ( ");
		stringSqlQuery.append(" select   ");
		stringSqlQuery.append(" a.id_oper  ");
		stringSqlQuery.append(" , a.numero_recibo  ");
		stringSqlQuery.append(" , a.fecha_fin+1 fecha_inicio  ");
		stringSqlQuery.append(" , cobro_amortizacion_in+cobro_amortizacion_out+cobro_interes_in+cobro_interes_out+cobro_iva_in+cobro_iva_out+nvl(COMI.pago_comision,0)+nvl(COMI.pago_iva,0)total_cobro    ");
		stringSqlQuery.append(" , a.amortizacion+nvl(a.extra,0)+a.interes+a.iva+nvl(COMI.comision,0)+nvl(COMI.iva_comision,0) total_amortiza  ");
		stringSqlQuery.append(" ,cobro_amortizacion_in+cobro_amortizacion_out+cobro_interes_in+cobro_interes_out+cobro_iva_in+cobro_iva_out amortizacion_cobrado  ");
		stringSqlQuery.append(" ,a.amortizacion+nvl(a.extra,0)+a.interes+a.iva amortizacion  ");
		stringSqlQuery.append(" ,COMI.comision interes  ");
		stringSqlQuery.append(" ,COMI.iva_comision iva  ");
		stringSqlQuery.append(" ,COMI.pago_comision interes_cobrado  ");
		stringSqlQuery.append(" ,COMI.pago_iva iva_cobrado  ");
		stringSqlQuery.append(" ,o.ID_ESTATUS_CARTERA ");
		
		
	
		
		
	

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" from amortizaciones a   ");
		stringSqlQuery.append(" inner join FMATF_T_CONTINGENCIA_DETALLE deta on a.id_oper = deta.id_oper  ");
		stringSqlQuery.append(" inner join operaciones o on a.id_oper =o.id_oper  ");
		stringSqlQuery.append(" inner join prospecto_operaciones pro on o.id_pros_oper = pro.id_pros_oper  ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append(" select ca.id_oper, ca.numero_recibo, max(dc.id_det_cobro) id_det_cobro  ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro < a.fecha_fin+6 then ca.amortizacion else 0 end) cobro_amortizacion_in  ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro < a.fecha_fin+6 then ca.interes else 0 end) cobro_interes_in  ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro < a.fecha_fin+6 then ca.iva else 0 end) cobro_iva_in  ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro >= a.fecha_fin+6 then ca.amortizacion else 0 end) cobro_amortizacion_out  ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro >= a.fecha_fin+6 then ca.interes else 0 end) cobro_interes_out  ");
		stringSqlQuery.append(" , sum(case when c.fecha_cobro >= a.fecha_fin+6 then ca.iva else 0 end) cobro_iva_out   ");
		stringSqlQuery.append(" from cobros_amortizacion ca   ");
		stringSqlQuery.append(" inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append(" inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append(" inner join cobros c on c.id_cobro = dc.id_cobro   ");
		stringSqlQuery.append(" group by ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append(" )cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" aa.comision  ");
		stringSqlQuery.append(" ,aa.iva_comision  ");
		stringSqlQuery.append(" ,oo.id_oper    ");
		stringSqlQuery.append(" ,nvl(RIO.comision,0) pago_comision  ");
		stringSqlQuery.append(" ,nvl(RIO.iva_comision,0) pago_iva  ");
		stringSqlQuery.append(" ,aa.recibo  ");
		stringSqlQuery.append(" from fmatf_t_bit_comision_interes aa     ");
		stringSqlQuery.append(" inner join operaciones oo on aa.id_oper = oo.id_oper    ");
		stringSqlQuery.append(" inner join amortizaciones am on aa.id_oper = am.id_oper and aa.recibo = am.numero_recibo  ");
		stringSqlQuery.append(" left join(  ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" bb.id_pros_oper    ");
		stringSqlQuery.append(" , bb.recibo    ");
		stringSqlQuery.append(" , bb.id_oper    ");
		stringSqlQuery.append(" , nvl(sum(bb.comision),0) comision    ");
		stringSqlQuery.append(" , nvl(sum(bb.iva_comision),0)  iva_comision     ");
		stringSqlQuery.append(" from fmatf_t_saldo_comision_interes bb    ");
		stringSqlQuery.append(" group by bb.id_pros_oper, bb.recibo, bb.id_oper   ");
		stringSqlQuery.append(" )RIO on aa.id_pros_oper = RIO.id_pros_oper and aa.recibo = RIO.recibo    ");
		stringSqlQuery.append(" where (nvl(RIO.comision,0)+nvl(RIO.iva_comision,0))  <  (nvl(aa.comision,0)+nvl(aa.iva_comision,0))  ");
		stringSqlQuery.append(" order by aa.recibo asc  ");
		stringSqlQuery.append(" )COMI on a.id_oper =COMI.id_oper and a.numero_recibo = COMI.recibo  ");
		stringSqlQuery.append(" where a.numero_recibo  != 0  ");
		stringSqlQuery.append(" and abs((nvl(cobro_amortizacion_in,0)+nvl(cobro_amortizacion_out,0)+nvl(cobro_interes_in,0)+nvl(cobro_interes_out,0)+nvl(cobro_iva_in,0)+nvl(cobro_iva_out,0)+nvl(COMI.pago_comision,0)+nvl(COMI.pago_iva,0)) -  ");
		stringSqlQuery.append(" (a.amortizacion+nvl(a.extra,0)+a.interes+a.iva+nvl(COMI.comision,0)+nvl(COMI.iva_comision,0)))  >  1  ");
		stringSqlQuery.append(" and trunc(a.fecha_fin+1) <= trunc(sysdate) ");
		stringSqlQuery.append(" and o.ID_ESTATUS_CARTERA = "+idEstatus+" ");
		stringSqlQuery.append(" order by  a.numero_recibo asc  ");
		stringSqlQuery.append(" ) ");
		stringSqlQuery.append(" group by id_oper,ID_ESTATUS_CARTERA ");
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
		query.addEntity(SqlReestructuraCobro.class);

	}

	

	
	
}
