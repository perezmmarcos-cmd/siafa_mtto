package finanmadrid.persistencia.filters.procesos.comisiones.apertura;

import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionAperturaReporte;

/**
 * 
 * @author amarroqu
 *
 */
public class ComisionAperturaReporteSqlFilter extends SqlFilter {
	
	private long periodo;
	private Long[] idPropietariosArray;
	private Long[] carterasCIBanco;
	private Long idOper;

	/**
	 * @param provisionar
	 * @param periodo
	 */
	public ComisionAperturaReporteSqlFilter(final long periodo) {
		super();
		this.periodo = periodo;
	}
	
	public ComisionAperturaReporteSqlFilter(final long periodo, final Long[] idPropietario, final Long[] carterasCIBanco, Long idOper) {
		super();
		this.periodo = periodo;
		this.idPropietariosArray = idPropietario;
		this.carterasCIBanco = carterasCIBanco;
		this.idOper = idOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		  stringSqlQuery.append("	select op.id_oper, 	 ");
		  stringSqlQuery.append("	       op.numero_contrato,  	 ");
		  stringSqlQuery.append("	       cso.descripcion estatus,  	 ");
		  stringSqlQuery.append("	       op.fecha_activacion, 	 ");
		  stringSqlQuery.append("	       nvl(vmf.monto, 0) financiado, 	 ");
		  stringSqlQuery.append("	       vwpaf.Auto base_comision_apert, 	 ");
		  stringSqlQuery.append("	       contar.comision_apertura tasa_comision_apert, 	 ");
		  stringSqlQuery.append("	       case when nvl(imp.apertura, 0) <> 0 then imp.apertura else  	 ");
		  stringSqlQuery.append("	       case when nvl(rmc.monto, 0) <> 0 then -rmc.monto / (iva.valor + 1) else 0.0  	 ");
		  stringSqlQuery.append("	       end end comision_apertura, 	 ");
		  stringSqlQuery.append("	       nvl(imp.iva_apertura,0) iva_apertura,	 ");
		  stringSqlQuery.append("	       abs(case when nvl(imp.apertura, 0) <> 0 then imp.apertura else 	 ");
		  stringSqlQuery.append("	       case when nvl(rmc.monto, 0) <> 0 then -rmc.monto / (iva.valor + 1) else 0.0 	 ");
		  stringSqlQuery.append("	       end end) -   abs(nvl(imp.acumulado, 0)) pendiente,	 ");
		  stringSqlQuery.append("	       abs(nvl(imp.iva_apertura, 0))  -abs(round(nvl(imp.iva_acumulado, 0),1)) iva_pendiente,	 ");
		  stringSqlQuery.append("	       nvl(imp.acumulado, 0) acumulado, 	 ");
		  stringSqlQuery.append("	       nvl(iva_acumulado,0) iva_acumulado, 	 ");
		  stringSqlQuery.append("	       nvl(imp.provision_periodo, 0) provision_periodo,     	 ");
		  stringSqlQuery.append("	       nvl(iva_provision,0) iva_provision, 	 ");
		  stringSqlQuery.append("	       round(nvl(cob_amort.comision_pagada_cob,0),2) total_comision_cobrada, 	 ");
		  stringSqlQuery.append("	       round(nvl(cob_amort.iva_comision_pagada_cob,0),2) total_iva_comision_cobrada, 	 ");
		  stringSqlQuery.append("	       round(abs(nvl(imp.acumulado, 0))- nvl(cob_amort.comision_pagada_cob ,0),2) comision_por_cobrar, 	 ");
		  stringSqlQuery.append("	       round(abs(nvl(iva_acumulado,0))-nvl(cob_amort.iva_comision_pagada_cob ,0),2) iva_comision_por_cobrar, 	 ");
		  stringSqlQuery.append("	       cob.fecha_fin +1 fec_ultimo_pago, 	 ");
		  stringSqlQuery.append("	       cob.recibos recibos_impagados, 	 ");
		  stringSqlQuery.append("	       cpr.descripcion cartera,"
		  		+               "          nvl(tipoCartera.Descripcion, '-') tipo_cartera 	 ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("	  from operaciones op 	 ");
		  stringSqlQuery.append("	 left outer join fmatf_t_cat_propietario cpr on op.id_propietario = cpr.id_propietario 	 ");
		  stringSqlQuery.append("	  left outer join (select iniac.id_oper, 	 ");
		  stringSqlQuery.append("	                          sum(apertura) apertura, 	 ");
		  stringSqlQuery.append("	                          sum(acumulado) acumulado, 	 ");
		  stringSqlQuery.append("	                          sum(provision_periodo) provision_periodo,  	 ");
		  stringSqlQuery.append("	                          sum(iva_apertura) iva_apertura, 	 ");
		  stringSqlQuery.append("	                          sum(iva_provision) iva_provision, 	 ");
		  stringSqlQuery.append("	                          sum(iva_acumulado) iva_acumulado 	 ");
		  stringSqlQuery.append("	                          from (select ac.id_oper, 	 ");
		  stringSqlQuery.append("	                                  nvl(sum(case 	 ");
		  stringSqlQuery.append("	                                            when ac.id_cuenta = 14080200 and 	 ");
		  stringSqlQuery.append("	                                                 ac.id_transaccion in (100) then 	 ");
		  stringSqlQuery.append("	                                             case 	 ");
		  stringSqlQuery.append("	                                               when ac.naturaleza = 'D' then 	 ");
		  stringSqlQuery.append("	                                                ac.importe 	 ");
		  stringSqlQuery.append("	                                               else 	 ");
		  stringSqlQuery.append("	                                                -1 * ac.importe 	 ");
		  stringSqlQuery.append("	                                             end 	 ");
		  stringSqlQuery.append("	                                            else 	0 ");
		  stringSqlQuery.append("	                                          end), 	 ");
		  stringSqlQuery.append("	                                      0) apertura, 	 ");
		  stringSqlQuery.append("	                                      nvl(sum(case 	 ");
		  stringSqlQuery.append("	                                            when ac.id_cuenta = 14080201 and 	 ");
		  stringSqlQuery.append("	                                                 ac.id_transaccion in (100) then 	 ");
		  stringSqlQuery.append("	                                             case 	 ");
		  stringSqlQuery.append("	                                               when ac.naturaleza = 'D' then 	 ");
		  stringSqlQuery.append("	                                                ac.importe 	 ");
		  stringSqlQuery.append("	                                               else 	 ");
		  stringSqlQuery.append("	                                                -1 * ac.importe 	 ");
		  stringSqlQuery.append("	                                             end 	 ");
		  stringSqlQuery.append("	                                            else 	0 ");
		  stringSqlQuery.append("	                                          end), 	 ");
		  stringSqlQuery.append("	                                      0) iva_apertura, 	 ");
		  stringSqlQuery.append("	                                  nvl(sum(case 	 ");
		  stringSqlQuery.append("	                                            when ac.id_cuenta = 53050002 then 	 ");
		  stringSqlQuery.append("	                                             case 	 ");
		  stringSqlQuery.append("	                                               when ac.naturaleza = 'D' then 	 ");
		  stringSqlQuery.append("	                                                ac.importe 	 ");
		  stringSqlQuery.append("	                                               else 	 ");
		  stringSqlQuery.append("	                                                -1 * ac.importe 	 ");
		  stringSqlQuery.append("	                                             end 	 ");
		  stringSqlQuery.append("	                                            else 0	 ");
		  stringSqlQuery.append("	                                          end), 	 ");
		  stringSqlQuery.append("	                                      0) acumulado, 	 ");
		  stringSqlQuery.append("	                                      nvl(sum(case 	 ");
		  stringSqlQuery.append("	                                            when ac.id_cuenta = 24030702 and 	 ");
		  stringSqlQuery.append("	                                                 ac.id_transaccion in (114) then 	 ");
		  stringSqlQuery.append("	                                             case 	 ");
		  stringSqlQuery.append("	                                               when ac.naturaleza = 'C' then 	 ");
		  stringSqlQuery.append("	                                                -1*ac.importe 	 ");
		  stringSqlQuery.append("	                                               else 	 ");
		  stringSqlQuery.append("	                                                ac.importe 	 ");
		  stringSqlQuery.append("	                                             end 	 ");
		  stringSqlQuery.append("	                                            else 0	 ");
		  stringSqlQuery.append("	                                          end), 	 ");
		  stringSqlQuery.append("	                                      0) iva_acumulado, 	 ");
		  stringSqlQuery.append("	                                  nvl(sum(case 	 ");
		  stringSqlQuery.append("	                                            when ac.id_cuenta = 53050002 and 	 ");
		  stringSqlQuery.append("	                                                 ac.id_transaccion in (114, 214) and 	 ");
		  stringSqlQuery.append("	                                                 co.id_periodo = :periodo then 	 ");
		  stringSqlQuery.append("	                                             case 	 ");
		  stringSqlQuery.append("	                                               when ac.naturaleza = 'D' then 	 ");
		  stringSqlQuery.append("	                                                ac.importe 	 ");
		  stringSqlQuery.append("	                                               else 	 ");
		  stringSqlQuery.append("	                                                -1 * ac.importe 	 ");
		  stringSqlQuery.append("	                                             end 	 ");
		  stringSqlQuery.append("	                                            else 0	 ");
		  stringSqlQuery.append("	                                          end), 	 ");
		  stringSqlQuery.append("	                                      0) provision_periodo, 	 ");
		  stringSqlQuery.append("	                                      nvl(sum(case 	 ");
		  stringSqlQuery.append("	                                            when ac.id_cuenta = 24030701  and 	 ");
		  stringSqlQuery.append("	                                                 ac.id_transaccion in (114) and 	 ");
		  stringSqlQuery.append("	                                                 co.id_periodo = :periodo 	 ");
		  stringSqlQuery.append("	                                                 then 	 ");
		  stringSqlQuery.append("	                                             case 	 ");
		  stringSqlQuery.append("	                                               when ac.naturaleza = 'D' then 	 ");
		  stringSqlQuery.append("	                                                -1*ac.importe 	 ");
		  stringSqlQuery.append("	                                               else 	 ");
		  stringSqlQuery.append("	                                                ac.importe 	 ");
		  stringSqlQuery.append("	                                             end 	 ");
		  stringSqlQuery.append("	                                            else 	0 ");
		  stringSqlQuery.append("	                                          end), 	 ");
		  stringSqlQuery.append("	                                      0) iva_provision 	 ");
		  stringSqlQuery.append("	                             from asientos_contables ac 	 ");
		  stringSqlQuery.append("	                             left outer join contabilidad co 	 ");
		  stringSqlQuery.append("	                               on ac.id_contabilidad = co.id_contabilidad 	 ");
		  stringSqlQuery.append("	                            where ac.id_cuenta in (14080200,14080201,53050002,24030702,24030701) 	 ");
		  stringSqlQuery.append("	                              and co.id_periodo <= :periodo 	 ");
		  stringSqlQuery.append("	                            group by ac.id_oper 	 ");
		  stringSqlQuery.append("	                           union all  	 ");
		  stringSqlQuery.append("	                           select sid.id_oper, 	 ");
		  stringSqlQuery.append("	                                  0 apertura, 	 ");
		  stringSqlQuery.append("	                                  0 iva_apertura, 	 ");
		  stringSqlQuery.append("	                                  nvl(sid.c_53050002, 0) acumulado, 	 ");
		  stringSqlQuery.append("	                                  nvl(sid.c_24030702,0) iva_acumulado,	 ");
		  stringSqlQuery.append("	                                  0 provision_periodo, 	 ");
		  stringSqlQuery.append("	                                  0 iva_provision 	 ");
		  stringSqlQuery.append("	                          from saldos_iniciales_diciembre sid) iniac 	 ");
		  stringSqlQuery.append("	                    group by iniac.id_oper) imp 	 ");
		  stringSqlQuery.append("	    on op.id_oper = imp.id_oper 	 ");
		  stringSqlQuery.append("	  left outer join( 	 ");
		stringSqlQuery.append("                      select op.id_oper,sum(cobro_amort.comision_pagada_cob) comision_pagada_cob,  sum(cobro_amort.iva_comision_pagada_cob) iva_comision_pagada_cob  ");
		stringSqlQuery.append("                      from operaciones op  ");
		stringSqlQuery.append("                      inner join (  ");
		stringSqlQuery.append("                        select id_oper,numero_recibo,  fecha_conta  ");
		stringSqlQuery.append("                          from  ");
		stringSqlQuery.append("                            (select ac.id_oper id_oper, max(c.fecha_contable ) fecha_conta,ac.numero_recibo   ");
		stringSqlQuery.append("                                    ,sum(nvl( case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end,0)) cobro_comision_total                           ");
		stringSqlQuery.append("                            from asientos_contables ac    ");
		stringSqlQuery.append("                            inner join operaciones op on ac.id_oper = op.id_oper  ");
		stringSqlQuery.append("                            inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo <= :periodo  ");
		stringSqlQuery.append("                            inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso =2    ");
		stringSqlQuery.append("                            where ac.id_cuenta =14010309   ");
		stringSqlQuery.append("                            group by ac.id_oper,ac.numero_recibo  ");
		stringSqlQuery.append("                            )  where cobro_comision_total <> 0             ");
		stringSqlQuery.append("                      ) cobros_conta on op.id_oper =cobros_conta.id_oper  ");
		stringSqlQuery.append("                      inner join (  ");
		stringSqlQuery.append("                            select cad.id_oper,max(trunc(dc.fecha_aplicacion)) fecha_aplicacion,cad.numero_recibo,                      ");
		stringSqlQuery.append("                                    nvl(sum(case when cad.id_accesorio = 4 then cad.capital else 0 end),0) comision_pagada_cob,  ");
		stringSqlQuery.append("                                    nvl(sum(case  when cad.id_accesorio = 5 then cad.capital else 0 end),0) iva_comision_pagada_cob  ");
		stringSqlQuery.append("                            from FMATF_T_COBRO_AMORTIZA_DETALLE cad  ");
		stringSqlQuery.append("                            inner join det_cobros dc ON cad.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("                            where cad.id_accesorio in (4, 5) ");
		stringSqlQuery.append("                            group by cad.id_oper,cad.numero_recibo  ");
		stringSqlQuery.append("                      )cobro_amort on op.id_oper =  cobro_amort.id_oper and cobros_conta.numero_recibo  =cobro_amort.numero_recibo and cobros_conta.fecha_conta >= cobro_amort.fecha_aplicacion  ");
		stringSqlQuery.append("                       group by    op.id_oper  ");
		  
		  stringSqlQuery.append("	  	) cob_amort 	 ");
		  stringSqlQuery.append("	  on cob_amort.id_oper = op.id_oper  	 ");
		  stringSqlQuery.append("	  left outer join (select si.id_oper id_oper, 	 ");
		  stringSqlQuery.append("	               count(si.numero_recibo) recibos, 	 ");
		  stringSqlQuery.append("	               min(si.fecha_fin) fecha_fin 	 ");
		  stringSqlQuery.append("	          from (select a.id_oper, 	 ");
		  stringSqlQuery.append("	                       a.numero_recibo, 	 ");
		  stringSqlQuery.append("	                       a.fecha_fin 	 ");
		  stringSqlQuery.append("	                  from amortizaciones a 	 ");
		  stringSqlQuery.append("	                 inner join operaciones o 	 ");
		  stringSqlQuery.append("	                    on a.id_oper = o.id_oper 	 ");
		  stringSqlQuery.append("	                 inner join prospecto_operaciones po 	 ");
		  stringSqlQuery.append("	                    on o.id_pros_oper = po.id_pros_oper 	 ");
		  stringSqlQuery.append("	                  left join (select ca.id_oper, 	 ");
		  stringSqlQuery.append("	                                   ca.numero_recibo, 	 ");
		  stringSqlQuery.append("	                                   sum(ca.amortizacion) cobro_amortizacion, 	 ");
		  stringSqlQuery.append("	                                   sum(ca.interes) cobro_interes, 	 ");
		  stringSqlQuery.append("	                                   sum(ca.iva) cobro_iva 	 ");
		  stringSqlQuery.append("	                              from cobros_amortizacion ca	 ");
		  stringSqlQuery.append("	                              inner join amortizaciones a 	 ");
		  stringSqlQuery.append("	                                on ca.id_oper = a.id_oper 	 ");
		  stringSqlQuery.append("	                               and ca.numero_recibo = a.numero_recibo 	 ");
		  stringSqlQuery.append("	                             inner join det_cobros dc 	 ");
		  stringSqlQuery.append("	                                ON ca.id_det_cobro = dc.id_det_cobro 	 ");
		  stringSqlQuery.append("	                               and dc.id_tipo_aplicacion_cobro in 	 ");
		  stringSqlQuery.append("	                                   (1, 2, 3, 4, 5, 6, 10, 11, 12) 	 ");
		  stringSqlQuery.append("	                             group by ca.id_oper, ca.numero_recibo) cca 	 ");
		  stringSqlQuery.append("	                    on cca.id_oper = a.id_oper 	 ");
		  stringSqlQuery.append("	                   and cca.numero_recibo = a.numero_recibo 	 ");
		  stringSqlQuery.append("	                  left join penalizaciones p 	 ");
		  stringSqlQuery.append("	                    on p.id_oper = a.id_oper 	 ");
		  stringSqlQuery.append("	                   and p.aux_1 = a.numero_recibo 	 ");
		  stringSqlQuery.append("	                 where (round(a.amortizacion + a.extra + a.interes + a.iva, 1) > 	 ");
		  stringSqlQuery.append("	                       round(nvl(cobro_amortizacion, 0) +  nvl(cobro_interes, 0) + nvl(cca.cobro_iva, 0),1) )  ");
		  stringSqlQuery.append("	                   and fecha_fin + 1 < sysdate) si 	 ");
		  stringSqlQuery.append("	         group by si.id_oper) cob 	 ");
		  stringSqlQuery.append("	         on cob.id_oper = op.id_oper 	 ");
		  stringSqlQuery.append("	  left outer join prospecto_operaciones po 	 ");
		  stringSqlQuery.append("	    on op.id_pros_oper = po.id_pros_oper 	 ");
		  stringSqlQuery.append("	  left outer join cat_status_operacion cso 	 ");
		  stringSqlQuery.append("	    on po.cve_status = cso.cve_status 	 ");
		  stringSqlQuery.append("	  left outer join vw_monto_financiado vmf 	 ");
		  stringSqlQuery.append("	    on po.id_pros_oper = vmf.id_pros_oper 	 ");
		  stringSqlQuery.append("	  left outer join vw_pros_vehiculo_cotizacion vpvc 	 ");
		  stringSqlQuery.append("	    on po.id_pros_oper = vpvc.id_pros_oper 	 ");
		  stringSqlQuery.append("	  left outer join cotizaciones cot 	 ");
		  stringSqlQuery.append("	    on vpvc.id_cotizacion = cot.id_cotizacion 	 ");
		  stringSqlQuery.append("	  left outer join cat_iva iva 	 ");
		  stringSqlQuery.append("	    on cot.cve_iva = iva.cve_iva 	 ");
		  stringSqlQuery.append("	  left join condiciones_tarifa contar 	 ");
		  stringSqlQuery.append("	  on contar.id_condicion = cot.id_condicion 	 ");
		  stringSqlQuery.append("	  left outer join residencia_movtos_cotizacion rmc 	 ");
		  stringSqlQuery.append("	    on vpvc.id_cotizacion = rmc.id_cotizacion 	 ");
		  stringSqlQuery.append("	   and rmc.id_opcion_accesorio = 4 	 ");
		  stringSqlQuery.append("	  left outer join cat_periodos_contables cpc 	 ");
		  stringSqlQuery.append("	    on cpc.id_periodo = :periodo 	 ");
		  stringSqlQuery.append("	 left outer join  vw_pros_accesorios_financiados vwpaf 	 ");
		  stringSqlQuery.append("	 on op.id_pros_oper = vwpaf.id_pros_oper 	 "
		  		+               "    left join FMATF_T_CAT_TIPOS_CARTERA tipoCartera on tipoCartera.Id_Tipo_Cartera = op.id_tipo_cartera");
		  stringSqlQuery.append("	 where (op.fecha_activacion <= 	 ");
		  stringSqlQuery.append("	       trunc(ADD_MONTHS(TO_DATE(cpc.periodo, 'YYYYMM'), 1), 'MM') or 	 ");
		  stringSqlQuery.append("	       (op.fecha_activacion is null and 	 ");
		  stringSqlQuery.append("	       (imp.acumulado <> 0 or	 ");
		  stringSqlQuery.append("	       imp.provision_periodo <> 0))) 	 ");
		  stringSqlQuery.append("	   and po.cve_status not in (4, 5, 17, 16, 28, 11, 27, 30, 26, 10) 	 ");
		  stringSqlQuery.append("	   and not (po.cve_status not in (7, 8) and round(imp.acumulado, 2) = 0 ) 	 ");
//		stringSqlQuery.append("   and op.id_propietario in (:idPropietario) ");
//		stringSqlQuery.append("order by op.id_pros_oper desc ");
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (idPropietariosArray != null && idPropietariosArray.length > 0){
			stringSqlQuery.append("and op.id_propietario in (:idPropietario) ");
		}
		
		if (idOper != null) {
			stringSqlQuery.append("and op.id_oper in (:idOper) ");
		}

		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("periodo", periodo);
		
		if (idPropietariosArray != null && idPropietariosArray.length > 0) {
			
			Long[] propietarios = new Long[0];	
			for (Long id: idPropietariosArray) {
				if(Propietario.CIBANCO.getId().equals(id)) {
					if (carterasCIBanco != null && carterasCIBanco.length > 0){
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, carterasCIBanco);
					} else {
						propietarios = (Long[]) ArrayUtils.addAll(propietarios, Propietario.CIBANCO.getClavesCatalogo());
					}
				} else {
					propietarios = (Long[]) ArrayUtils.add(propietarios,id);
				}
			}
			query.setParameterList("idPropietario", propietarios);
		}
		
		if (idOper != null) {
			query.setParameter("idOper", idOper);
		}
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlComisionAperturaReporte.class);
	}


}
