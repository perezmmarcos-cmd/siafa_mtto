package finanmadrid.persistencia.filters.procesos.comisiones.apertura;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlComisionAperturaProvision;
/**
 * 
 * @author amarroqu
 *
 */
public class ComisionAperturaProvisionadoSqlFilter extends SqlFilter {

	@Override	
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append(" SELECT  opera.id_oper, opera.id_estatus_cartera, opera.id_tipo_cartera ");
		stringSqlQuery.append(" , amort.numero_recibo ");
		stringSqlQuery.append(" , amort.comision_apertura provision_periodo ");
		stringSqlQuery.append(" , amort.comision_apertura_iva iva ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" FROM operaciones opera  ");
		stringSqlQuery.append(" inner JOIN prospecto_operaciones po ON opera.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append(" inner JOIN ( ");		
			stringSqlQuery.append(" select deta.id_oper ");
			stringSqlQuery.append(" , SUM(case when deta.id_accesorio = 4 then  deta.capital+deta.extraordinario else 0 end) comision_apertura ");
			stringSqlQuery.append(" , SUM(case when deta.id_accesorio = 5 then  deta.capital+deta.extraordinario else 0 end) comision_apertura_iva ");
			stringSqlQuery.append(" , MAX(deta.numero_recibo) numero_recibo ");
			stringSqlQuery.append(" from FMATF_T_AMORTIZACIONES_DETALLE deta ");
			stringSqlQuery.append(" inner JOIN vw_fecha_periodo_conta fpc ON fpc.abierto = 'S'  ");
			stringSqlQuery.append(" where TRUNC(deta.Fecha_fin) between TRUNC(fpc.Fecha_inicio) and TRUNC(fpc.Fecha_fin) ");
			stringSqlQuery.append(" and deta.id_accesorio in(4,5) ");
			stringSqlQuery.append(" group by deta.id_oper ");
		stringSqlQuery.append(" )amort ON opera.id_oper = amort.id_oper  ");
		stringSqlQuery.append(" WHERE  po.cve_status not in (9,18,21,24,16,11,31,5)     ");
			
		stringSqlQuery.append(" UNION ALL ");

		stringSqlQuery.append("select op.id_oper, op.id_estatus_cartera, op.id_tipo_cartera, am.numero_recibo ");
		stringSqlQuery.append(", round((nvl(vpaf.comision_apertura,0)/ (1 + ci.valor)) + sum(nvl(a.provision,0)),2) provision_periodo ");
		//TODO: Validar factor IVA
		stringSqlQuery.append(", round(((nvl(vpaf.comision_apertura,0)/ (1 + ci.valor)) * ci.valor) + sum(nvl(a.iva,0)),2) iva ");
		stringSqlQuery.append("from operaciones op  ");
		stringSqlQuery.append("left join ( ");
			stringSqlQuery.append("select a.id_oper, max(a.numero_recibo) numero_recibo ");
			stringSqlQuery.append("from amortizaciones a  ");
			stringSqlQuery.append("group by a.id_oper ");
		stringSqlQuery.append(") am on op.id_oper = am.id_oper  ");
		stringSqlQuery.append("left join vw_pros_accesorios_financiados vpaf on op.id_pros_oper = vpaf.id_pros_oper ");
		stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");		
		stringSqlQuery.append("left join vw_pros_vehiculo_cotizacion vpvc on op.id_pros_oper = vpvc.id_pros_oper ");
		stringSqlQuery.append("left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("left join cat_iva ci on c.cve_iva = ci.cve_iva ");		
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("    select ac.id_oper   ");
		stringSqlQuery.append("      , co.ID_PERIODO                                                         ");
		stringSqlQuery.append("      , nvl(sum(case when ac.id_cuenta in (14080200) and ac.id_transaccion = 100 then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end else 0 end),0)  alta ");
		stringSqlQuery.append("      , nvl(sum(case when ac.id_cuenta in (53050002) then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end else 0 end),0)  provision ");
		stringSqlQuery.append("      , nvl(sum(case when ac.id_cuenta in (24030702) then case when ac.naturaleza = 'D' then ac.importe else -ac.importe end else 0 end),0)  iva       ");
		stringSqlQuery.append("    from contabilidad co  ");
		stringSqlQuery.append("    inner join asientos_contables ac on ac.id_contabilidad = co.id_contabilidad     ");
		stringSqlQuery.append("    where ac.id_cuenta in (53050002,24030702,14080200) and ac.id_transaccion in (114,100) ");
		//stringSqlQuery.append("    and co.id_periodo <= 107 ");
		stringSqlQuery.append("    group by co.id_periodo, ac.id_oper           ");
		stringSqlQuery.append("    union all  ");
		stringSqlQuery.append("    select sid.id_oper  ");
		stringSqlQuery.append("      , 0 id_periodo      ");
		stringSqlQuery.append("      , nvl(sid.c_14080200,0) alta ");
		stringSqlQuery.append("      , nvl(sid.c_53050002,0) provision  ");
		stringSqlQuery.append("      , nvl(sid.c_24030702,0) iva ");
		stringSqlQuery.append("    from saldos_iniciales_diciembre sid         ");
		stringSqlQuery.append(") a on op.id_oper = a.id_oper  ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("        select op.id_oper, max(c.fecha_cobro) ult_fecha_cobro ");
		stringSqlQuery.append("        from operaciones op         ");
		stringSqlQuery.append("        left join det_cobros dc on op.referencia_unica = dc.referencia ");
		stringSqlQuery.append("        left join cobros c on dc.id_cobro = c.id_cobro ");
		stringSqlQuery.append("        where dc.id_det_cobro in (select ca.id_det_cobro from cobros_amortizacion ca) ");
		stringSqlQuery.append("        or dc.id_det_cobro in (select cp.id_det_cobro from cobros_penalizacion cp) ");
		stringSqlQuery.append("        group by op.id_oper ");
		stringSqlQuery.append(") l on op.id_oper = l.id_oper ");
		stringSqlQuery.append("where po.cve_status in (18,21,9)  ");
		stringSqlQuery.append("and trunc(l.ult_fecha_cobro) >= to_date('01012017','ddmmrrrr') ");
		stringSqlQuery.append("group by op.id_oper, op.id_estatus_cartera, op.id_tipo_cartera, vpaf.comision_apertura, ci.valor, l.ult_fecha_cobro, am.numero_recibo  ");
		stringSqlQuery.append("having  nvl(vpaf.comision_apertura,0) <> 0 and abs(round(sum(nvl(a.alta,0)),2)) > 0 ");
		stringSqlQuery.append("and (abs(round((nvl(vpaf.comision_apertura,0)/ (1 + ci.valor)) + sum(nvl(nvl(a.provision,0),0)),2)) >= 0.01 or abs(round(((nvl(vpaf.comision_apertura,0)/ (1 + ci.valor)) * ci.valor) + sum(nvl(a.iva,0)),2)) >= 0.01) ");
		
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
		query.addEntity(SqlComisionAperturaProvision.class);
	}

}
