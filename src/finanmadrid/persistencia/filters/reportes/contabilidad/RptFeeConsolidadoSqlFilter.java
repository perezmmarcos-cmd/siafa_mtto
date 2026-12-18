package finanmadrid.persistencia.filters.reportes.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.ext.dao.CatParametrosExtDAO;
import finanmadrid.persistencia.filters.Filter;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.CatParametros;
import finanmadrid.persistencia.pojo.reportes.SqlRptFeeConsolidado;

/**
 * 
 *  
 * @author 
 *
 */
public class RptFeeConsolidadoSqlFilter extends SqlFilter {
	private Long idPropietario;
	private Integer periodoInicial;
	private Integer periodoFinal;
	CatParametrosExtDAO dato = new CatParametrosExtDAO();
	CatParametros catParametros= dato.findParam(SiafaConstantes.OMISION_REPORTE_FEE);

	public RptFeeConsolidadoSqlFilter(Long idPropietario,
			Integer periodoInicial, Integer periodoFinal) {
		super();
		this.idPropietario = idPropietario;
		this.periodoInicial = periodoInicial;
		this.periodoFinal = periodoFinal;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("  select *  ");
		stringSqlQuery.append("    from (SELECT pre.periodo pernum,  ");
		stringSqlQuery.append("                 PRE.id_propietario propietario,  ");
		
		if("ACTIVO".equals(catParametros.getValor().trim())){
			stringSqlQuery.append("                 SUM( case when pre.cve_status != 31 then t15_exigible  else (case when  PRE.periodo < (select id_periodo from VW_FECHA_PERIODO_CONTA where periodo =  to_char(ree.fecha,'yyyymm')) then t15_exigible else 0 end) end ) as exigible,  ");
		}else{
			stringSqlQuery.append("                 SUM(t15_exigible) as exigible,  ");
		}
		stringSqlQuery.append("                 SUM(t15_pago) as cobranza  ");
		stringSqlQuery.append("            FROM (select op.id_propietario,  ");
		stringSqlQuery.append("                         ftcp.descripcion CARTERA,  ");
		stringSqlQuery.append("                         tot.id_periodo PERIODO,  ");
		
		if("ACTIVO".equals(catParametros.getValor().trim())){
			stringSqlQuery.append("                         op.id_oper, proo.cve_status,			 ");
		}
		
		stringSqlQuery.append("                         MAX(tot.exigible_mes) t15_exigible,  ");
		stringSqlQuery.append("                         MAX(tot.pago) t15_pago  ");
		stringSqlQuery.append("                    from operaciones op  ");
		stringSqlQuery.append("                    inner join prospecto_operaciones proo on op.id_pros_oper = proo.id_pros_oper  ");

		

		if("ACTIVO".equals(catParametros.getValor().trim())){
			stringSqlQuery.append("                   inner join fmatf_t_cat_propietario ftcp  ");
			stringSqlQuery.append("                      on op.id_propietario = ftcp.id_propietario and proo.cve_status not in(16,11,24) ");
		}else{
			stringSqlQuery.append("                   inner join fmatf_t_cat_propietario ftcp  ");
			stringSqlQuery.append("                      on op.id_propietario = ftcp.id_propietario  ");
		} 

		
		stringSqlQuery.append("                   inner join (select t.contrato,  ");
		stringSqlQuery.append("                                     t.periodo periodo,t.id_periodo,  ");
		stringSqlQuery.append("                                     t.exigible_mes,  ");
		stringSqlQuery.append("                                     t.pago  ");
		stringSqlQuery.append("                                from (select ov.contrato,  ");
		stringSqlQuery.append("                                             ov.periodo,ov.id_periodo,  ");
		stringSqlQuery.append("                                             nvl(exg.insoluto, 0) insoluto,  ");
		stringSqlQuery.append("                                             nvl(exg.mensualidad, 0) exigible_mes,  ");
		stringSqlQuery.append("                                             nvl(cbr.pago, 0) pago,  ");
		stringSqlQuery.append("                                             nvl(exg.mensualidad, 0) +  ");
		stringSqlQuery.append("                                             (sum(nvl(exg.mensualidad, 0) -  ");
		stringSqlQuery.append("                                                  nvl(cbr.pago, 0))  ");
		stringSqlQuery.append("                                              over(partition by ov.contrato  ");
		stringSqlQuery.append("                                                   order by ov.periodo asc rows  ");
		stringSqlQuery.append("                                                   unbounded preceding) -  ");
		stringSqlQuery.append("                                              (nvl(exg.mensualidad, 0) -  ");
		stringSqlQuery.append("                                               nvl(cbr.pago, 0))) monto_exigible  ");
		stringSqlQuery.append("                                        from (select v.periodo,v.id_periodo,  ");
		stringSqlQuery.append("                                                     op.id_oper,  ");
		stringSqlQuery.append("                                                     op.contrato  ");
		stringSqlQuery.append("                                                from (select o.id_oper,  ");
		stringSqlQuery.append("                                                             to_number(o.numero_contrato) contrato  ");
		stringSqlQuery.append("                                                        from operaciones o  ");
		stringSqlQuery.append("                                                       where o.id_propietario > 1) op,  ");
		stringSqlQuery.append("                                                     (select v.ID_PERIODO,  ");
		stringSqlQuery.append("                                                             v.PERIODO  ");
		stringSqlQuery.append("                                                        from vw_fecha_periodo_conta v  ");
		stringSqlQuery.append("                                                      union  ");
		stringSqlQuery.append("                                                      select 0 ID_PERIODO,  ");
		stringSqlQuery.append("                                                             '200806' periodo  ");
		stringSqlQuery.append("                                                        from cat_periodos_contables cpc  ");
		stringSqlQuery.append("                                                       where cpc.id_periodo = 1) v) ov  ");
		stringSqlQuery.append("                                        left outer join (select a.id_oper,  ");
		stringSqlQuery.append("                                                               to_char(case  ");
		stringSqlQuery.append("                                                                         when last_day(a.fecha_fin) <=  ");
		stringSqlQuery.append("                                                                              to_date('30/06/2008',  ");
		stringSqlQuery.append("                                                                                      'dd/mm/yyyy') then  ");
		stringSqlQuery.append("                                                                          to_date('30/06/2008',  ");
		stringSqlQuery.append("                                                                                  'dd/mm/yyyy')  ");
		stringSqlQuery.append("                                                                         else  ");
		stringSqlQuery.append("                                                                          last_day(a.fecha_fin)  ");
		stringSqlQuery.append("                                                                       end,  ");
		stringSqlQuery.append("                                                                       'yyyymm') periodo,  ");
		stringSqlQuery.append("                                                               max(a.insoluto) insoluto,  ");
		stringSqlQuery.append("                                                               sum(case  ");
		stringSqlQuery.append("                                                                     when a.fecha_inicio <  ");
		stringSqlQuery.append("                                                                          a.fecha_fin then  ");
		stringSqlQuery.append("                                                                      a.amortizacion +  ");
		stringSqlQuery.append("                                                                      a.extra  ");
		stringSqlQuery.append("                                                                     else  0 ");
		stringSqlQuery.append("                                                                   end) mensualidad  ");
		stringSqlQuery.append("                                                          from amortizaciones a  ");
		stringSqlQuery.append("                                                         group by a.id_oper,  ");
		stringSqlQuery.append("                                                                  to_char(case  ");
		stringSqlQuery.append("                                                                            when last_day(a.fecha_fin) <=  ");
		stringSqlQuery.append("                                                                                 to_date('30/06/2008',  ");
		stringSqlQuery.append("                                                                                         'dd/mm/yyyy') then  ");
		stringSqlQuery.append("                                                                             to_date('30/06/2008',  ");
		stringSqlQuery.append("                                                                                     'dd/mm/yyyy')  ");
		stringSqlQuery.append("                                                                            else  ");
		stringSqlQuery.append("                                                                             last_day(a.fecha_fin)  ");
		stringSqlQuery.append("                                                                          end,  ");
		stringSqlQuery.append("                                                                          'yyyymm')) exg  ");
		stringSqlQuery.append("                                          on ov.id_oper = exg.id_oper  ");
		stringSqlQuery.append("                                         and ov.periodo = exg.periodo  ");
		stringSqlQuery.append("                                        left join (select ant.id_oper,  ");
		stringSqlQuery.append("                                                         to_char(case  ");
		stringSqlQuery.append("                                                                   when ant.mes_aplicacion <=  ");
		stringSqlQuery.append("                                                                        to_date('30/06/2008',  ");
		stringSqlQuery.append("                                                                                'dd/mm/yyyy') then  ");
		stringSqlQuery.append("                                                                    to_date('30/06/2008',  ");
		stringSqlQuery.append("                                                                            'dd/mm/yyyy')  ");
		stringSqlQuery.append("                                                                   else  ");
		stringSqlQuery.append("                                                                    ant.mes_aplicacion  ");
		stringSqlQuery.append("                                                                 end,  ");
		stringSqlQuery.append("                                                                 'yyyymm') periodo,  ");
		stringSqlQuery.append("                                                         sum(case  ");
		stringSqlQuery.append("                                                               when ant.tipo_cobro =  ");
		stringSqlQuery.append("                                                                    'cuenta' then  ");
		stringSqlQuery.append("                                                                ant.cobro_disperso  ");
		stringSqlQuery.append("                                                               else  0 ");
		stringSqlQuery.append("                                                             end + case  ");
		stringSqlQuery.append("                                                               when ant.tipo_cobro =  ");
		stringSqlQuery.append("                                                                    'normal' then  ");
		stringSqlQuery.append("                                                                ant.cobro_disperso  ");
		stringSqlQuery.append("                                                               else 0 ");
		stringSqlQuery.append("                                                             end) pago  ");
		stringSqlQuery.append("                                                    from (select ca.id_oper,  ");
		stringSqlQuery.append("                                                                 last_day(case  ");
		stringSqlQuery.append("                                                                            when c.fecha_cobro <  ");
		stringSqlQuery.append("                                                                                 add_months(a.fecha_fin + 1,  ");
		stringSqlQuery.append("                                                                                            -1) then  ");
		stringSqlQuery.append("                                                                             add_months(c.fecha_cobro,  ");
		stringSqlQuery.append("                                                                                        1) /*pago adelantado*/  ");
		stringSqlQuery.append("                                                                            else  ");
		stringSqlQuery.append("                                                                             case  ");
		stringSqlQuery.append("                                                                               when c.fecha_cobro >  ");
		stringSqlQuery.append("                                                                                    a.fecha_fin /*dias de gracia*/  ");
		stringSqlQuery.append("                                                                                then  ");
		stringSqlQuery.append("                                                                                add_months(c.fecha_cobro,  ");
		stringSqlQuery.append("                                                                                           -1)  ");
		stringSqlQuery.append("                                                                               else  ");
		stringSqlQuery.append("                                                                                c.fecha_cobro /* cobro normal*/  ");
		stringSqlQuery.append("                                                                             end  ");
		stringSqlQuery.append("                                                                          end) mes_aplicacion,  ");
		stringSqlQuery.append("                                                                 c.fecha_cobro,  ");
		stringSqlQuery.append("                                                                 case  ");
		stringSqlQuery.append("                                                                   when trunc(a.fecha_inicio) =  ");
		stringSqlQuery.append("                                                                        trunc(a.fecha_fin) then  ");
		stringSqlQuery.append("                                                                    'capital'  ");
		stringSqlQuery.append("                                                                   else  ");
		stringSqlQuery.append("                                                                    case  ");
		stringSqlQuery.append("                                                                      when c.fecha_cobro <  ");
		stringSqlQuery.append("                                                                           a.fecha_inicio then  ");
		stringSqlQuery.append("                                                                       'cuenta'  ");
		stringSqlQuery.append("                                                                      else  ");
		stringSqlQuery.append("                                                                       'normal'  ");
		stringSqlQuery.append("                                                                    end  ");
		stringSqlQuery.append("                                                                 end tipo_cobro,  ");
		stringSqlQuery.append("                                                                 nvl(ca.amortizacion,  ");
		stringSqlQuery.append("                                                                     0) cobro_disperso  ");
		stringSqlQuery.append("                                                            from cobros_amortizacion ca  ");
		stringSqlQuery.append("                                                           inner join amortizaciones a  ");
		stringSqlQuery.append("                                                              on ca.id_oper =  ");
		stringSqlQuery.append("                                                                 a.id_oper  ");
		stringSqlQuery.append("                                                             and ca.numero_recibo =  ");
		stringSqlQuery.append("                                                                 a.numero_recibo  ");
		stringSqlQuery.append("                                                           inner join det_cobros dc  ");
		stringSqlQuery.append("                                                              on ca.id_det_cobro =  ");
		stringSqlQuery.append("                                                                 dc.id_det_cobro  ");
		stringSqlQuery.append("                                                           inner join cobros c  ");
		stringSqlQuery.append("                                                              on dc.id_cobro =  ");
		stringSqlQuery.append("                                                                 c.id_cobro  ");
		stringSqlQuery.append("                                                           order by c.fecha_cobro desc) ant  ");
		stringSqlQuery.append("                                                   group by ant.id_oper,  ");
		stringSqlQuery.append("                                                            to_char(case  ");
		stringSqlQuery.append("                                                                      when ant.mes_aplicacion <=  ");
		stringSqlQuery.append("                                                                           to_date('30/06/2008',  ");
		stringSqlQuery.append("                                                                                   'dd/mm/yyyy') then  ");
		stringSqlQuery.append("                                                                       to_date('30/06/2008',  ");
		stringSqlQuery.append("                                                                               'dd/mm/yyyy')  ");
		stringSqlQuery.append("                                                                      else  ");
		stringSqlQuery.append("                                                                       ant.mes_aplicacion  ");
		stringSqlQuery.append("                                                                    end,  ");
		stringSqlQuery.append("                                                                    'yyyymm')) cbr  ");
		stringSqlQuery.append("                                          on ov.id_oper = cbr.id_oper  ");
		stringSqlQuery.append("                                         and ov.periodo = cbr.periodo) t) tot  ");
		stringSqlQuery.append("                      on op.numero_contrato = tot.contrato  ");
		stringSqlQuery.append("                    left join VW_FECHA_PERIODO_CONTA cpc  ");
		stringSqlQuery.append("                      on cpc.id_periodo = 100  ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("                   where op.id_propietario ="+idPropietario+"  ");
		//stringSqlQuery.append("                   and proo.cve_status not in(16,11,31) ");
		//stringSqlQuery.append("                   and ree.id_pros_oper is null  ");
		
		stringSqlQuery.append("                     and tot.id_periodo between :periodoInicial and :periodoFinal  ");
		stringSqlQuery.append("                   group by op.id_propietario,  ");
		stringSqlQuery.append("                            tot.contrato,  ");
		stringSqlQuery.append("                            op.fecha_activacion,  ");
		stringSqlQuery.append("                            ftcp.descripcion,  ");

		if("ACTIVO".equals(catParametros.getValor().trim())){
			stringSqlQuery.append("                            tot.id_periodo ,op.id_oper, proo.cve_status ) PRE  ");
			stringSqlQuery.append("           left join fmatf_t_rel_reestructurados ree on  PRE.id_oper = ree.id_oper  ");

		}else{
			stringSqlQuery.append("                            tot.id_periodo) PRE  ");		
	    }
		stringSqlQuery.append("           GROUP BY PRE.id_propietario, PRE.CARTERA, PRE.PERIODO  ");
		stringSqlQuery.append("           order by PERIODO) PIVOT(max(propietario) as propietario,sum(exigible) as exigible, sum(cobranza) as cobranza FOR propietario in("+idPropietario+" as   ");
		stringSqlQuery.append("                                                                                                                                            CI_BANCO))  ");

		this.setSort("pernum", Filter.SortDirection.ASCENDENTE);
//		System.out.println("QueryConsolida:"+stringSqlQuery.toString());
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {			
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodoInicial", periodoInicial);
		query.setParameter("periodoFinal", periodoFinal);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptFeeConsolidado.class);
	}


	



}
