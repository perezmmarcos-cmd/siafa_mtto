/**
 * 
 */
package finanmadrid.persistencia.filters.reportes;

import java.util.Arrays;
import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlBuroDiarioFisicaSumatoriaIntf;

/**
 * 
 * 
 * @author amarroqu
 *
 */
public class RptBuroDiarioFisicasSumatoriaSqlFilter extends SqlFilter {

	private String fecha;
	private String id_propietario;
	
	public RptBuroDiarioFisicasSumatoriaSqlFilter(final String fecha, final String id_propietario){
		this.id_propietario = id_propietario;
		this.fecha = fecha;
	}


	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select count(op_cob.id_oper) count_id_oper ");
		//stringSqlQuery.append("        , sum ( case when not rim.cve_status = 9 ");
		//stringSqlQuery.append("              and cast(rim.saldo_pendiente as integer) > 0 ");
		//stringSqlQuery.append("              then nvl(cast(rim.saldo_pendiente as integer), 0) ");
		//stringSqlQuery.append("              else null ");
		//stringSqlQuery.append("          end) sum_saldo_pendiente ");
		stringSqlQuery.append("        , sum(case when not rim.cve_status = 9 and cont.capital + cont.interes > 0 then nvl(cont.capital + cont.interes, 0) else 0 end) sum_saldo_pendiente ");
		stringSqlQuery.append("        , sum(case when not rim.cve_status = 9  ");
		stringSqlQuery.append("             and nvl(cast(rim.saldo_vencido as integer), 0) > 0 ");
		stringSqlQuery.append("             then nvl(cast(rim.saldo_vencido as integer), 0) ");
		stringSqlQuery.append("             else null ");
		stringSqlQuery.append("          end) sum_saldo_vencido ");
		
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("     from ( ");
		stringSqlQuery.append("           SELECT DISTINCT(ca.id_oper) id_oper ");
		stringSqlQuery.append("           FROM cobros_amortizacion ca ");
		stringSqlQuery.append("           INNER JOIN det_cobros dc ON dc.id_det_cobro = ca.id_det_cobro AND dc.id_tipo_aplicacion_cobro in (1,2,3,4,5,6,11,12)");
		stringSqlQuery.append("           WHERE TRUNC(dc.FECHA_APLICACION) = trunc(:fechaConsulta)  ");
		stringSqlQuery.append("           UNION ");
		stringSqlQuery.append("           SELECT DISTINCT(ac.id_oper) id_oper ");
		stringSqlQuery.append("           FROM det_cobros dc ");
		stringSqlQuery.append("           INNER JOIN asientos_contables ac  ON dc.id_det_cobro = ac.referencia ");
		stringSqlQuery.append("           INNER JOIN contabilidad c ON ac.id_contabilidad = c.id_contabilidad AND TRUNC(c.fecha_contable) = trunc(:fechaConsulta) ");
		stringSqlQuery.append("           where dc.id_tipo_aplicacion_cobro = 13  ");
		stringSqlQuery.append("           ) op_cob ");
		stringSqlQuery.append("       inner join operaciones o on o.id_oper = op_cob.id_oper and o.id_propietario in (:propietarios) ");
		stringSqlQuery.append("       inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("       inner join fisicas f on po.rfc = f.rfc ");
		stringSqlQuery.append("       left outer join (select cim.id_oper ");
		stringSqlQuery.append("                             , cim.dias_ria ");
		stringSqlQuery.append("                             , CASE WHEN nvl(cim.dias_ria,0) <= 0 AND cim.saldo_pendiente <= 0 AND cim.saldo_vencido <= 0 THEN 9  ");
		stringSqlQuery.append("                                    WHEN cim.dias_ria < 90 THEN 7  ");
		stringSqlQuery.append("                                    WHEN cim.dias_ria >= 90 THEN 8  ");
		stringSqlQuery.append("                               END cve_status ");
		//stringSqlQuery.append("                             , cim.saldo_pendiente ");
		stringSqlQuery.append("                             , cim.saldo_vencido ");
		stringSqlQuery.append("                        from(  select t.id_oper ");
		stringSqlQuery.append("                                    , to_char(min(t.fecha_inicio), 'rrrrmm') primer_pago ");
		//stringSqlQuery.append("                                    , nvl(sum(t.amortizacion + t.extra + t.interes + t.iva), 0) - sum(t.pago_capital + t.pago_interes + t.pago_iva) saldo_pendiente ");
		stringSqlQuery.append("                                    , nvl(sum(t.amortizacion + t.extra), 0) - sum(t.pago_capital) saldo_pendiente ");
		stringSqlQuery.append("                                    , sum(case when  t.fecha_fin < trunc(:fechaConsulta) then (t.amortizacion + t.extra + t.interes + t.iva) - (t.pago_capital + t.pago_interes + t.pago_iva) ");
		stringSqlQuery.append("                                               else 0 ");
		stringSqlQuery.append("                                             end) saldo_vencido ");
		stringSqlQuery.append("                                    ,   trunc(:fechaConsulta) - min(case when (t.desc_status_recibo = 'Impagado' or t.desc_status_recibo = 'Parcial') and t.fecha_fin < trunc(:fechaConsulta) then t.fecha_fin ");
		stringSqlQuery.append("                                             else case when t.desc_status_recibo = '-' then t.fecha_fin ");
		stringSqlQuery.append("                                                  else trunc(:fechaConsulta) ");
		stringSqlQuery.append("                                             end ");
		stringSqlQuery.append("                                          end ");
		stringSqlQuery.append("                                           ) dias_ria ");
		stringSqlQuery.append("                               from(select a.id_oper, ");
		stringSqlQuery.append("                                           a.fecha_inicio, ");
		stringSqlQuery.append("                                           a.fecha_fin, ");
		stringSqlQuery.append("                                           a.amortizacion, ");
		stringSqlQuery.append("                                           a.extra, ");
		stringSqlQuery.append("                                           a.interes, ");
		stringSqlQuery.append("                                           a.iva, ");
		stringSqlQuery.append("                                           nvl(cca.Pago_Capital, 0) Pago_Capital, ");
		stringSqlQuery.append("                                           nvl(Pago_Interes, 0) Pago_Interes, ");
		stringSqlQuery.append("                                           nvl(Pago_IVA, 0) Pago_IVA, ");
		stringSqlQuery.append("                                           case when (a.amortizacion + a.iva + a.interes + a.extra) <= nvl(Pago_Nominal, 0) then 'Pagado' ");
		stringSqlQuery.append("                                             else ");
		stringSqlQuery.append("                                               case when nvl(Pago_Nominal, 0) > 0 then 'Parcial' ");
		stringSqlQuery.append("                                               else ");
		stringSqlQuery.append("                                                 case when a.fecha_fin + 1 <= trunc(:fechaConsulta) then 'Impagado' ");
		stringSqlQuery.append("                                                 else '-' ");
		stringSqlQuery.append("                                                 end ");
		stringSqlQuery.append("                                               end ");
		stringSqlQuery.append("                                             end desc_status_recibo ");
		stringSqlQuery.append("                                    from amortizaciones a ");
		stringSqlQuery.append("                                         left outer join( ");
		stringSqlQuery.append("                                            select ca.id_oper ");
		stringSqlQuery.append("                                            , ca.numero_recibo ");
		stringSqlQuery.append("                                            , sum(ca.amortizacion) Pago_Capital ");
		stringSqlQuery.append("                                            , sum(ca.interes) Pago_Interes ");
		stringSqlQuery.append("                                            , sum(ca.iva) Pago_IVA ");
		stringSqlQuery.append("                                            , sum(ca.amortizacion + ca.interes + ca.iva) Pago_Nominal ");
		stringSqlQuery.append("                                            from det_cobros dc ");
		stringSqlQuery.append("                                            inner join cobros_amortizacion ca on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append("                                            where TRUNC(dc.FECHA_APLICACION) <= trunc(:fechaConsulta) ");
		stringSqlQuery.append("                                            group by ca.id_oper, ca.numero_recibo) cca ");
		stringSqlQuery.append("                                            on a.id_oper = cca.id_oper and a.numero_recibo = cca.numero_recibo ");
		stringSqlQuery.append("                                    ) t ");
		stringSqlQuery.append("                               group by t.id_oper ");
		stringSqlQuery.append("                            ) cim ");
		stringSqlQuery.append("                        ) rim ");
		stringSqlQuery.append("             on o.id_oper = rim.id_oper ");
		
		stringSqlQuery.append(" left join (select ac.id_oper, ");
		stringSqlQuery.append("                     sum(nvl(case when ac.id_cuenta in (13120200, 13533200, 13120100, 13530300) then ");
		stringSqlQuery.append("                             case ac.naturaleza when 'C' then -ac.importe else ac.importe end else 0 end, 0)) capital, ");
		stringSqlQuery.append("                     sum(nvl(case when ac.id_cuenta in (13190500, 13720200, 13190800, 13720100) then ");
		stringSqlQuery.append("                             case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end, 0)) interes, ");
		stringSqlQuery.append("                     sum(nvl(case when ac.id_cuenta in (14080200, 14080201) then ");
		stringSqlQuery.append("                             case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end, 0)) comision ");
		stringSqlQuery.append("            from contabilidad co ");
		stringSqlQuery.append("            left join asientos_contables ac on co.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("            where ac.id_cuenta in (14080200, 14080201, 13120200, 13533200, 13120100, 13530300, 13190500, 13720200, 13190800, 13720100, 14010309) ");
		stringSqlQuery.append("            group by ac.id_oper) cont on cont.id_oper = o.id_oper  ");
		stringSqlQuery.append(" 	where (f.actividad_empresarial <> 1 or f.actividad_empresarial is null)");
		
	}
	


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		if(id_propietario.equals("39")) {
			query.setParameterList("propietarios", new Long[] {39L});
		}else if(id_propietario.equals("40")) {
			query.setParameterList("propietarios", new Long[] {40L});
		}else if(id_propietario.equals("2")) {
			Propietario propietario = Propietario.getById(Long.valueOf(id_propietario));
			Long[] props = propietario.getClavesCatalogo();
			Long[] propsn = Arrays.copyOf(props, props.length - 1);
			Long[] propsm = Arrays.copyOf(propsn, propsn.length - 1);
			query.setParameterList("propietarios", propsm);
		}else {
			Propietario propietario = Propietario.getById(Long.valueOf(id_propietario));
			query.setParameterList("propietarios", propietario.getClavesCatalogo());
		}

		Date fechad = Parser.mkDate(fecha,"ddMMyyyy");
		query.setParameter("fechaConsulta", fechad);
		
//		query.setParameter("fecha", fecha);
//		query.setParameter("id_propietario", id_propietario);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlBuroDiarioFisicaSumatoriaIntf.class);
		
	}
}
