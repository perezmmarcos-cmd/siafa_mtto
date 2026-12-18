package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCobrosMoratorios;

public class CondonacionCobrosMoratoriosSqlFilter extends SqlFilter {
	
	public CondonacionCobrosMoratoriosSqlFilter() {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCobrosMoratorios.class);
		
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
		stringSqlQuery.append(" SELECT   ");
		stringSqlQuery.append(" a.id_oper ");
		stringSqlQuery.append(" ,op.numero_contrato                             as numero_contrato ");
		stringSqlQuery.append(" ,vwc.nombre||' '||vwc.paterno||' '||vwc.materno as nombre_cliente ");
		stringSqlQuery.append(" ,prop.descripcion                               as propietario    ");
		stringSqlQuery.append(" ,mora.numero_recibo_mora                        as recibo ");
		stringSqlQuery.append(" ,a.fecha_fin+1                                  as fecha_vencimiento ");
		stringSqlQuery.append(" ,mora.numero_recibo_mora                        as recibo_b ");
		stringSqlQuery.append(" ,case when  NVL(cobros_a.cobro_amort_total,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) +  ");
		stringSqlQuery.append(" NVL(a.iva,0) +  NVL(a.extra,0),2) and a.fecha_fin <= add_months(last_day(trunc(sysdate)),-1)   ");
		stringSqlQuery.append(" then  nvl(a.amortizacion,0)  + nvl(a.extra,0) + nvl(a.interes,0)+ nvl(a.iva,0) - nvl(cobros_a.cobro_amort_total,0) +   ");
		stringSqlQuery.append(" (sum(nvl(mora.mora,0))+sum(nvl(mora.mora_iva,0)) )   else 0 end   as total_vencido  ");

		stringSqlQuery.append(" ,sum(nvl(mora.mora,0))                          as moratorios              ");
		stringSqlQuery.append(" ,sum(nvl(mora.mora_iva,0))                      as iva_moratorios ");
		stringSqlQuery.append(" ,sum(nvl(cobros_a.cobro_amort_capital,0))       as capital_cobrado   ");
		stringSqlQuery.append(" ,sum(nvl(cobros_a.cobro_amort_interes,0))       as intereses_cobrado   ");
		stringSqlQuery.append(" ,sum(nvl(mora.mora_pagada,0))                   as moratorio_cobrado ");
		stringSqlQuery.append(" ,cobros_a.ultima_fecha_cobro                    as fecha_pago ");
		stringSqlQuery.append(" ,sum(nvl(cobros_a.cobro_amort_total,0))    		as cobros_total ");
		stringSqlQuery.append(" ,case when COBRANZA.monto_condonacion is null then 0.0 else COBRANZA.monto_condonacion end moratorio_condonado ");
		stringSqlQuery.append(" ,COBRANZA.usuario_condonacion usuario_condonacion ");
		stringSqlQuery.append(" ,COBRANZA.comentario_condonacion motivo_condonacion ");
		stringSqlQuery.append(" ,COBRANZA.fecha_condonacion fecha_condonacion ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" FROM amortizaciones a ");
		stringSqlQuery.append(" inner join operaciones op on a.id_oper = op.id_oper ");
		stringSqlQuery.append(" inner join FMATF_T_CAT_PROPIETARIO prop on op.id_propietario = prop.id_propietario  ");
		stringSqlQuery.append(" inner join vw_clientes_prospecto vwc on op.id_pros_oper = vwc.ID_PROS_OPER ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19)     ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper   ");
		stringSqlQuery.append(" inner join cotizaciones cot on vpvc.id_cotizacion = cot.id_cotizacion   ");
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
		stringSqlQuery.append(" , sum(nvl(cbr.mora_pagada,0)) mora_pagada ");
		
		stringSqlQuery.append(" from penalizaciones p   ");
		stringSqlQuery.append(" inner join operaciones op on p.id_oper = op.id_oper        ");
		stringSqlQuery.append(" left join  ");
		stringSqlQuery.append(" ( ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" cp.id_penalizacion ");
		stringSqlQuery.append(" , nvl(cp.importe,0) importe ");
		stringSqlQuery.append(" , nvl(cp.iva,0) importe_iva   ");
		stringSqlQuery.append(" , sum(nvl(cp.importe,0) + nvl(cp.iva,0)) mora_pagada   ");
		
		stringSqlQuery.append(" from cobros_penalizacion cp    ");
		stringSqlQuery.append(" group by cp.id_penalizacion,cp.importe,cp.iva   ");
		stringSqlQuery.append(" ) cbr on p.id_penalizacion = cbr.id_penalizacion    ");
		stringSqlQuery.append(" group by p.id_oper, p.aux_1,p.id_penalizacion   ");
		stringSqlQuery.append(" ) mora on a.id_oper = mora.id_oper and a.numero_recibo = mora.numero_recibo_mora    ");
		stringSqlQuery.append(" LEFT OUTER JOIN  ");
		stringSqlQuery.append(" ( ");
		stringSqlQuery.append(" SELECT  ");
		stringSqlQuery.append(" ca.id_oper    ");
		stringSqlQuery.append(" ,ca.numero_recibo    ");
		stringSqlQuery.append(" , max(c.fecha_cobro) ultima_fecha_cobro    ");
		stringSqlQuery.append(" ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital    ");
		stringSqlQuery.append(" ,SUM(NVL(ca.interes,0)) cobro_amort_interes    ");
		stringSqlQuery.append(" ,SUM(NVL(ca.iva,0)) cobro_amort_iva     ");
		stringSqlQuery.append(" ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) cobro_amort_total    ");
		stringSqlQuery.append(" FROM cobros_amortizacion ca       ");
		stringSqlQuery.append(" inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro     ");
		stringSqlQuery.append(" inner join cobros c on dc.id_cobro = c.id_cobro    ");
		stringSqlQuery.append(" GROUP BY ca.id_oper, ca.numero_recibo     ");
		stringSqlQuery.append(" ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo  ");
		stringSqlQuery.append(" left join ");
		stringSqlQuery.append(" ( ");

		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" dc.id_oper ");
		stringSqlQuery.append(" , ac.recibo_condonacion   ");
		stringSqlQuery.append(" ,case when ac.monto_condonacion is null then 0.0 else ac.monto_condonacion end monto_condonacion ");
		stringSqlQuery.append(" ,c.usuario      as usuario_condonacion ");
		stringSqlQuery.append(" ,ac.comentario  as comentario_condonacion ");
		stringSqlQuery.append(" ,ac.fecha       as fecha_condonacion ");
		stringSqlQuery.append(" from detalle_cartera dc   ");
		stringSqlQuery.append(" inner join fmatf_t_historico_cartera hh on dc.id_cobranza = hh.id_cobranza and hh.activa = 'S' dc.id_cartera <> 34 ");
		stringSqlQuery.append(" inner join REL_DETALLE_CARTERA rdc on dc.id_cobranza = rdc.id_cobranza and rdc.id_oper = dc.id_oper     ");
		stringSqlQuery.append(" inner join ACCIONES_COBRANZA ac on  rdc.ID_REL_DETALLE_CARTERA = ac.ID_REL_DETALLE_CARTERA  ");
		stringSqlQuery.append(" inner join cat_seguimiento_cobranza csc on ac.id_seguimiento = csc.id_seguimiento  ");
		stringSqlQuery.append(" inner join CAT_USUARIOS c on  ac.id_usuario = c.ID_USUARIO  ");
		stringSqlQuery.append(" and ac.id_actividad_cobranza != 1 and csc.id_seguimiento = 19  ");
		stringSqlQuery.append(" inner join ");
		stringSqlQuery.append(" ( ");
		stringSqlQuery.append(" select      ");
		stringSqlQuery.append(" dc.id_oper ");
		stringSqlQuery.append(" , ac.recibo_condonacion ");
		stringSqlQuery.append(" ,max(ac.fecha) fecha_condonacion_interna ");
		stringSqlQuery.append(" from detalle_cartera dc   ");
		stringSqlQuery.append(" inner join fmatf_t_historico_cartera hh on dc.id_cobranza = hh.id_cobranza and hh.activa = 'S' ");
		stringSqlQuery.append(" inner join REL_DETALLE_CARTERA rdc on dc.id_cobranza = rdc.id_cobranza and rdc.id_oper = dc.id_oper     ");
		stringSqlQuery.append(" inner join ACCIONES_COBRANZA ac on  rdc.ID_REL_DETALLE_CARTERA = ac.ID_REL_DETALLE_CARTERA  ");
		stringSqlQuery.append(" inner join cat_seguimiento_cobranza csc on ac.id_seguimiento = csc.id_seguimiento  ");
		stringSqlQuery.append(" and ac.id_actividad_cobranza != 1 and csc.id_seguimiento = 19 ");
		stringSqlQuery.append(" group by dc.id_oper, ac.recibo_condonacion ");
		stringSqlQuery.append(" )FECHA_INTERNA on dc.id_oper =  FECHA_INTERNA.id_oper and  ac.fecha = FECHA_INTERNA.fecha_condonacion_interna ");

		stringSqlQuery.append(" )COBRANZA on a.id_oper = COBRANZA.id_oper and a.numero_recibo = COBRANZA.recibo_condonacion  ");

		stringSqlQuery.append(" where mora.numero_recibo_mora is not null   ");

		stringSqlQuery.append(" group by op.numero_contrato, a.id_oper,mora.numero_recibo_mora,a.fecha_fin ");
		stringSqlQuery.append(" ,vwc.nombre||' '||vwc.paterno||' '||vwc.materno, prop.descripcion,cobros_a.ultima_fecha_cobro ");
		stringSqlQuery.append(" ,COBRANZA.monto_condonacion, COBRANZA.usuario_condonacion, COBRANZA.comentario_condonacion, COBRANZA.fecha_condonacion ");
		stringSqlQuery.append(" ,cobros_a.cobro_amort_total,a.amortizacion,a.interes,a.iva,a.extra,a.fecha_fin  ");
		stringSqlQuery.append(" ,a.amortizacion, a.extra, a.interes ");

		stringSqlQuery.append(" order by op.numero_contrato ");		
	}

}
