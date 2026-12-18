/**
 * 
 */
package finanmadrid.persistencia.filters.reportes;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlBuroDiarioMoralesSumatoriaIntf;

/**
 * 
 * @author MCHAVEZ
 *
 */
public class RptBuroDiarioMoralesSumatoriaSqlFilter extends SqlFilter {

	private String fecha;
	private String id_propietario;
	
	public RptBuroDiarioMoralesSumatoriaSqlFilter(final String fecha, final String id_propietario){
		this.id_propietario = id_propietario;
		this.fecha = fecha;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBuroDiarioMoralesSumatoriaIntf.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
//		query.setParameter("fecha", fecha);
//		query.setParameter("id_propietario", id_propietario);
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		// TODO Auto-generated method stub
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		//stringSqlQuery.append(" select count(o.id_oper) count_id_oper ");
		stringSqlQuery.append(" select count(distinct m.razon_social) count_id_oper ");
		stringSqlQuery.append("          , sum (case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                           and cast(rim.saldo_pendiente as integer) > 0 ");
		stringSqlQuery.append("                           then nvl(cast(rim.saldo_pendiente as integer), 0) ");
		stringSqlQuery.append("                          else 0 ");
		stringSqlQuery.append("                     end ");
		stringSqlQuery.append("                 )sum_cantidad ");
		stringSqlQuery.append("     from ( SELECT DISTINCT(ca.id_oper) id_oper ");
		stringSqlQuery.append("             FROM cobros_amortizacion ca ");
		stringSqlQuery.append("             INNER JOIN det_cobros dc ON dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("             inner join cat_tipo_aplicacion_cobro cat on cat.id_tipo_aplicacion_cobro = dc.id_tipo_aplicacion_cobro ");
		stringSqlQuery.append("             WHERE TRUNC(dc.FECHA_APLICACION) = TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("               AND dc.id_tipo_aplicacion_cobro in (1,2,3,4,5,6,11,12)  ");
		stringSqlQuery.append("             UNION ");
		stringSqlQuery.append("            SELECT DISTINCT(ac.id_oper) id_oper ");
		stringSqlQuery.append("             FROM det_cobros dc ");
		stringSqlQuery.append("             INNER JOIN asientos_contables ac ON dc.id_det_cobro = ac.referencia ");
		stringSqlQuery.append("             INNER JOIN contabilidad c ON ac.id_contabilidad = c.id_contabilidad ");
		stringSqlQuery.append("             where dc.id_tipo_aplicacion_cobro = 13  ");
		stringSqlQuery.append("               AND TRUNC(c.fecha_contable) = TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("           ) op_cob ");
		stringSqlQuery.append("      inner join operaciones o on o.id_oper = op_cob.id_oper ");
		stringSqlQuery.append("      inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("      inner join morales m on po.rfc = m.rfc ");
		/*stringSqlQuery.append("      inner join vw_pros_vehiculo_cotizacion vc on o.id_pros_oper = vc.id_pros_oper ");
		stringSqlQuery.append("      inner join cotizaciones c on vc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("      inner join vw_monto_financiado mf on o.id_pros_oper = mf.id_pros_oper ");
		stringSqlQuery.append("      inner join prospecto p on po.id_pros_oper = p.id_pros_oper ");
		stringSqlQuery.append("      inner join prospectos_morales prm on p.id_accesorio = prm.id_pros_moral ");
		stringSqlQuery.append("        and p.tipo_accesorio = 9  ");
		stringSqlQuery.append("        and p.status_activo = 'S' ");
		stringSqlQuery.append("        and p.id_rol = 1  ");
		stringSqlQuery.append("      inner join prospecto p1 on po.id_pros_oper = p1.id_pros_oper ");
		stringSqlQuery.append("      inner join domicilios d on p1.id_accesorio = d.id_domicilio ");
		stringSqlQuery.append("        and p1.tipo_accesorio = 1 and p1.status_activo = 'S' ");
		stringSqlQuery.append("        and p1.id_rol = 1  ");
		stringSqlQuery.append("    inner join cat_ciudades c on d.cve_ciudad = c.cve_ciudad ");
		stringSqlQuery.append("      inner join cat_estados e on c.cve_estado = e.cve_estado "); */
		//stringSqlQuery.append("      inner join prospecto p2 on po.id_pros_oper = p2.id_pros_oper ");
		//stringSqlQuery.append("      inner join inf_economica_moral iem on p2.id_accesorio = iem.id_iem ");
		//stringSqlQuery.append("          and p2.tipo_accesorio = 9  ");
		//stringSqlQuery.append("          and p2.status_activo = 'S' ");
		//stringSqlQuery.append("          and p2.id_rol = 1  ");
		//stringSqlQuery.append("      left outer join cat_claves_banxico ccb on ccb.cve_clave_banxico = iem.cve_clave_banxico ");
		stringSqlQuery.append("      left outer join(select cim.id_oper ");
		stringSqlQuery.append("                           , CASE WHEN nvl(cim.dias_ria,0) <= 0 ");
		stringSqlQuery.append("                                     AND cim.saldo_pendiente <= 0 ");
		stringSqlQuery.append("                                     AND cim.saldo_vencido <= 0 ");
		stringSqlQuery.append("                                  THEN 9  ");
		stringSqlQuery.append("                                  WHEN cim.dias_ria < 90 ");
		stringSqlQuery.append("                                     THEN 7  ");
		stringSqlQuery.append("                                  WHEN cim.dias_ria >= 90 ");
		stringSqlQuery.append("                                     THEN 8  ");
		stringSqlQuery.append("                             END cve_status ");
		stringSqlQuery.append("                           , cim.saldo_pendiente ");
		stringSqlQuery.append("                           , cim.saldo_vencido ");
		stringSqlQuery.append("                       from (select t.id_oper ");
		stringSqlQuery.append("                                  , nvl(sum(t.amortizacion ");
		stringSqlQuery.append("                                          + t.extra ");
		stringSqlQuery.append("                                          + t.interes ");
		stringSqlQuery.append("                                          + t.iva), 0)  ");
		stringSqlQuery.append("                                      - sum(t.pago_capital ");
		stringSqlQuery.append("                                          + t.pago_interes  ");
		stringSqlQuery.append("                                          + t.pago_iva) saldo_pendiente ");
		stringSqlQuery.append("                                  , sum(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                               or t.desc_status_recibo = 'Parcial') ");
		stringSqlQuery.append("                                              and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                             then (t.amortizacion ");
		stringSqlQuery.append("                                                 + t.extra ");
		stringSqlQuery.append("                                                 + t.interes ");
		stringSqlQuery.append("                                                 + t.iva)  ");
		stringSqlQuery.append("                                                - (t.pago_capital ");
		stringSqlQuery.append("                                                 + t.pago_interes ");
		stringSqlQuery.append("                                                 + t.pago_iva)  ");
		stringSqlQuery.append("                                             else 0 ");
		stringSqlQuery.append("                                           end) saldo_vencido ");
		stringSqlQuery.append("                                  ,   TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                    - min(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                                 or t.desc_status_recibo = 'Parcial') ");
		stringSqlQuery.append("                                                and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                 then t.fecha_fin ");
		stringSqlQuery.append("                                                 else case when t.desc_status_recibo = '-' ");
		stringSqlQuery.append("                                                                then t.fecha_fin ");
		stringSqlQuery.append("                                                                else TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                           end ");
		stringSqlQuery.append("                                               end ");
		stringSqlQuery.append("                                         ) dias_ria ");
		stringSqlQuery.append("                               from (select a.id_oper, ");
		stringSqlQuery.append("                                           a.fecha_fin, ");
		stringSqlQuery.append("                                           a.amortizacion, ");
		stringSqlQuery.append("                                           a.extra, ");
		stringSqlQuery.append("                                           a.interes, ");
		stringSqlQuery.append("                                           a.iva, ");
		stringSqlQuery.append("                                           nvl(cca.Pago_Capital, 0) Pago_Capital, ");
		stringSqlQuery.append("                                           nvl(Pago_Interes, 0) Pago_Interes, ");
		stringSqlQuery.append("                                           nvl(Pago_IVA, 0) Pago_IVA, ");
		stringSqlQuery.append("                                           case when (a.amortizacion + a.iva + a.interes + a.extra) <= nvl(Pago_Nominal, 0) ");
		stringSqlQuery.append("                                             then 'Pagado' ");
		stringSqlQuery.append("                                             else ");
		stringSqlQuery.append("                                               case when nvl(Pago_Nominal, 0) > 0 ");
		stringSqlQuery.append("                                               then 'Parcial' ");
		stringSqlQuery.append("                                               else ");
		stringSqlQuery.append("                                                 case when a.fecha_fin + 1 <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                 then 'Impagado' ");
		stringSqlQuery.append("                                                 else '-' ");
		stringSqlQuery.append("                                                 end ");
		stringSqlQuery.append("                                               end ");
		stringSqlQuery.append("                                             end desc_status_recibo ");
		stringSqlQuery.append("                                         from amortizaciones a ");
		stringSqlQuery.append("                                         left outer join ( ");
		stringSqlQuery.append("                                                           select ca.id_oper ");
		stringSqlQuery.append("                                                                , ca.numero_recibo ");
		stringSqlQuery.append("                                                                , sum(ca.amortizacion) Pago_Capital ");
		stringSqlQuery.append("                                                                , sum(ca.interes) Pago_Interes ");
		stringSqlQuery.append("                                                                , sum(ca.iva) Pago_IVA ");
		stringSqlQuery.append("                                                                , sum(ca.amortizacion + ca.interes + ca.iva) Pago_Nominal ");
		stringSqlQuery.append("                                                           from det_cobros dc ");
		stringSqlQuery.append("                                                             inner join cobros_amortizacion ca ");
		stringSqlQuery.append("                                                               on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                                                           where TRUNC(dc.FECHA_APLICACION) <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                           group by ca.id_oper ");
		stringSqlQuery.append("                                                                  , ca.numero_recibo ");
		stringSqlQuery.append("                                                          ) cca ");
		stringSqlQuery.append("                                            on a.id_oper = cca.id_oper ");
		stringSqlQuery.append("                                            and a.numero_recibo = cca.numero_recibo ");
		stringSqlQuery.append("                                         order by a.id_oper, a.numero_recibo) t ");
		stringSqlQuery.append("                        group by t.id_oper) cim) rim ");
		stringSqlQuery.append("          on o.id_oper = rim.id_oper ");
		if(id_propietario.equals("1")){
			stringSqlQuery.append("      where o.id_propietario = 1");
		}else if(id_propietario.equals("2")){
			stringSqlQuery.append("      where o.id_propietario between 2 and 79");
		}else if (id_propietario.equals("80")){
			stringSqlQuery.append("      where o.id_propietario = 80");
		}else{
			stringSqlQuery.append("      where o.id_propietario = 100");
		}
		
		
		stringSqlQuery.append(" UNION ");		
		stringSqlQuery.append(" select count(distinct fae.nombre) count_id_oper ");
		stringSqlQuery.append("          , sum (case when not rim.cve_status = 9  ");
		stringSqlQuery.append("                           and cast(rim.saldo_pendiente as integer) > 0 ");
		stringSqlQuery.append("                           then nvl(cast(rim.saldo_pendiente as integer), 0) ");
		stringSqlQuery.append("                          else 0 ");
		stringSqlQuery.append("                     end ");
		stringSqlQuery.append("                 )sum_cantidad ");
		stringSqlQuery.append("     from ( SELECT DISTINCT(ca.id_oper) id_oper ");
		stringSqlQuery.append("             FROM cobros_amortizacion ca ");
		stringSqlQuery.append("             INNER JOIN det_cobros dc ON dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("             inner join cat_tipo_aplicacion_cobro cat on cat.id_tipo_aplicacion_cobro = dc.id_tipo_aplicacion_cobro ");
		stringSqlQuery.append("             WHERE TRUNC(dc.FECHA_APLICACION) = TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("               AND dc.id_tipo_aplicacion_cobro in (1,2,3,4,5,6,11,12)  ");
		stringSqlQuery.append("             UNION ");
		stringSqlQuery.append("            SELECT DISTINCT(ac.id_oper) id_oper ");
		stringSqlQuery.append("             FROM det_cobros dc ");
		stringSqlQuery.append("             INNER JOIN asientos_contables ac ON dc.id_det_cobro = ac.referencia ");
		stringSqlQuery.append("             INNER JOIN contabilidad c ON ac.id_contabilidad = c.id_contabilidad ");
		stringSqlQuery.append("             where dc.id_tipo_aplicacion_cobro = 13  ");
		stringSqlQuery.append("               AND TRUNC(c.fecha_contable) = TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("           ) op_cob ");
		stringSqlQuery.append("      inner join operaciones o on o.id_oper = op_cob.id_oper ");
		stringSqlQuery.append("      inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");

		//stringSqlQuery.append("      inner join morales m on po.rfc = m.rfc ");
		stringSqlQuery.append("      inner join( ");
		stringSqlQuery.append("          select pp.id_pros_oper, f.paterno, f.materno, f.nombre, oo.id_tipo_cartera, f.actividad_empresarial, f.cve_clave_banxico ");
		stringSqlQuery.append("          from operaciones oo ");
		stringSqlQuery.append("          inner join prospecto_operaciones po on po.id_pros_oper = oo.id_pros_oper ");
		stringSqlQuery.append("          inner join prospecto pp on pp.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("          inner join fisicas f on f.id_persona = pp.id_persona ");
		stringSqlQuery.append("          where pp.tipo_accesorio = 4 and pp.id_rol = 1 and pp.status_activo = 'S' and f.actividad_empresarial = 1 and oo.id_tipo_cartera = 2 ");
		stringSqlQuery.append("          and oo.id_propietario = 1 and po.cve_status IN ( 7, 8, 9, 10, 18, 19, 20, 21, 22, 23, 58) ");
		stringSqlQuery.append("      ) fae on fae.id_pros_oper = o.id_pros_oper ");

		stringSqlQuery.append("      left outer join(select cim.id_oper ");
		stringSqlQuery.append("                           , CASE WHEN nvl(cim.dias_ria,0) <= 0 ");
		stringSqlQuery.append("                                     AND cim.saldo_pendiente <= 0 ");
		stringSqlQuery.append("                                     AND cim.saldo_vencido <= 0 ");
		stringSqlQuery.append("                                  THEN 9  ");
		stringSqlQuery.append("                                  WHEN cim.dias_ria < 90 ");
		stringSqlQuery.append("                                     THEN 7  ");
		stringSqlQuery.append("                                  WHEN cim.dias_ria >= 90 ");
		stringSqlQuery.append("                                     THEN 8  ");
		stringSqlQuery.append("                             END cve_status ");
		stringSqlQuery.append("                           , cim.saldo_pendiente ");
		stringSqlQuery.append("                           , cim.saldo_vencido ");
		stringSqlQuery.append("                       from (select t.id_oper ");
		stringSqlQuery.append("                                  , nvl(sum(t.amortizacion ");
		stringSqlQuery.append("                                          + t.extra ");
		stringSqlQuery.append("                                          + t.interes ");
		stringSqlQuery.append("                                          + t.iva), 0)  ");
		stringSqlQuery.append("                                      - sum(t.pago_capital ");
		stringSqlQuery.append("                                          + t.pago_interes  ");
		stringSqlQuery.append("                                          + t.pago_iva) saldo_pendiente ");
		stringSqlQuery.append("                                  , sum(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                               or t.desc_status_recibo = 'Parcial') ");
		stringSqlQuery.append("                                              and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                             then (t.amortizacion ");
		stringSqlQuery.append("                                                 + t.extra ");
		stringSqlQuery.append("                                                 + t.interes ");
		stringSqlQuery.append("                                                 + t.iva)  ");
		stringSqlQuery.append("                                                - (t.pago_capital ");
		stringSqlQuery.append("                                                 + t.pago_interes ");
		stringSqlQuery.append("                                                 + t.pago_iva)  ");
		stringSqlQuery.append("                                             else 0 ");
		stringSqlQuery.append("                                           end) saldo_vencido ");
		stringSqlQuery.append("                                  ,   TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                    - min(case when (t.desc_status_recibo = 'Impagado' ");
		stringSqlQuery.append("                                                 or t.desc_status_recibo = 'Parcial') ");
		stringSqlQuery.append("                                                and t.fecha_fin < TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                 then t.fecha_fin ");
		stringSqlQuery.append("                                                 else case when t.desc_status_recibo = '-' ");
		stringSqlQuery.append("                                                                then t.fecha_fin ");
		stringSqlQuery.append("                                                                else TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                           end ");
		stringSqlQuery.append("                                               end ");
		stringSqlQuery.append("                                         ) dias_ria ");
		stringSqlQuery.append("                               from (select a.id_oper, ");
		stringSqlQuery.append("                                           a.fecha_fin, ");
		stringSqlQuery.append("                                           a.amortizacion, ");
		stringSqlQuery.append("                                           a.extra, ");
		stringSqlQuery.append("                                           a.interes, ");
		stringSqlQuery.append("                                           a.iva, ");
		stringSqlQuery.append("                                           nvl(cca.Pago_Capital, 0) Pago_Capital, ");
		stringSqlQuery.append("                                           nvl(Pago_Interes, 0) Pago_Interes, ");
		stringSqlQuery.append("                                           nvl(Pago_IVA, 0) Pago_IVA, ");
		stringSqlQuery.append("                                           case when (a.amortizacion + a.iva + a.interes + a.extra) <= nvl(Pago_Nominal, 0) ");
		stringSqlQuery.append("                                             then 'Pagado' ");
		stringSqlQuery.append("                                             else ");
		stringSqlQuery.append("                                               case when nvl(Pago_Nominal, 0) > 0 ");
		stringSqlQuery.append("                                               then 'Parcial' ");
		stringSqlQuery.append("                                               else ");
		stringSqlQuery.append("                                                 case when a.fecha_fin + 1 <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                 then 'Impagado' ");
		stringSqlQuery.append("                                                 else '-' ");
		stringSqlQuery.append("                                                 end ");
		stringSqlQuery.append("                                               end ");
		stringSqlQuery.append("                                             end desc_status_recibo ");
		stringSqlQuery.append("                                         from amortizaciones a ");
		stringSqlQuery.append("                                         left outer join ( ");
		stringSqlQuery.append("                                                           select ca.id_oper ");
		stringSqlQuery.append("                                                                , ca.numero_recibo ");
		stringSqlQuery.append("                                                                , sum(ca.amortizacion) Pago_Capital ");
		stringSqlQuery.append("                                                                , sum(ca.interes) Pago_Interes ");
		stringSqlQuery.append("                                                                , sum(ca.iva) Pago_IVA ");
		stringSqlQuery.append("                                                                , sum(ca.amortizacion + ca.interes + ca.iva) Pago_Nominal ");
		stringSqlQuery.append("                                                           from det_cobros dc ");
		stringSqlQuery.append("                                                             inner join cobros_amortizacion ca ");
		stringSqlQuery.append("                                                               on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                                                           where TRUNC(dc.FECHA_APLICACION) <= TO_DATE('"+fecha+"','DDMMRRRR') ");
		stringSqlQuery.append("                                                           group by ca.id_oper ");
		stringSqlQuery.append("                                                                  , ca.numero_recibo ");
		stringSqlQuery.append("                                                          ) cca ");
		stringSqlQuery.append("                                            on a.id_oper = cca.id_oper ");
		stringSqlQuery.append("                                            and a.numero_recibo = cca.numero_recibo ");
		stringSqlQuery.append("                                         order by a.id_oper, a.numero_recibo) t ");
		stringSqlQuery.append("                        group by t.id_oper) cim) rim ");
		stringSqlQuery.append("          on o.id_oper = rim.id_oper ");		

		if(id_propietario.equals("1")){
			stringSqlQuery.append("      where o.id_propietario = 1");
		}else if(id_propietario.equals("2")){
			stringSqlQuery.append("      where o.id_propietario between 2 and 79");
		}else if (id_propietario.equals("80")){
			stringSqlQuery.append("      where o.id_propietario = 80");
		}else{
			stringSqlQuery.append("      where o.id_propietario = 100");
		}
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
//		if(id_propietario.equals("1")){
//			stringSqlQuery.append("      where o.id_propietario = 1");
//		}else if(id_propietario.equals("2")){
//			stringSqlQuery.append("      where o.id_propietario between 2 and 79");
//		}else if (id_propietario.equals("80")){
//			stringSqlQuery.append("      where o.id_propietario = 80");
//		}else{
//			stringSqlQuery.append("      where o.id_propietario = 100");
//		}

	}
	

}
