package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.VwInsolvencias;
/**
 * Regresa repos
 * 
 * 
 * @author amarroqu
 *
 */
public class InsolvenciasReporteFilter extends SqlFilter {

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select dt.id_oper ");
		stringSqlQuery.append(", dt.nombre_persona ");
		stringSqlQuery.append(", dt.ultimo_pago ");
		stringSqlQuery.append(", case dt.clasificacion when 5 then 0 when 4 then .25 when 3 then .5 when 2 then .75  when 1 then 1 end porcentaje ");
		stringSqlQuery.append(", case dt.clasificacion when 5 then case when Capital_Exigible <= 0 then 0 else 5 end when 4 then 15 when 3 then 20 when 2 then 30 when 1 then 80 end codigo_insolvencia ");
		stringSqlQuery.append(", case dt.clasificacion when 5 then 'De 0 a 3' when 4 then 'De 3 a 6' when 3 then 'De 6 a 9' when 2 then 'De 9 a 12' when 1 then 'Mas de 12' end descripcion_insolv ");
		stringSqlQuery.append(", dt.insoluto ");
		stringSqlQuery.append(", dt.saldo_insolvencia ");
		stringSqlQuery.append(", dt.status ");
		stringSqlQuery.append(", dt.meses_vencimiento ");
		stringSqlQuery.append(", Capital_Exigible ");
		stringSqlQuery.append(", Capital_No_Exigible ");
		stringSqlQuery.append(", Interes ");
		stringSqlQuery.append(", IVA ");
		stringSqlQuery.append(", impagados ");
		stringSqlQuery.append(", dt.tipo_persona "); 
		stringSqlQuery.append(", dt.propietario ");   
		stringSqlQuery.append(", dt.fecha_activacion ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
				stringSqlQuery.append("select o.id_oper, cp.descripcion tipo_persona, cta.fecha_exigible ultimo_pago ");
			     stringSqlQuery.append(", case when MONTHS_BETWEEN(f_fecha_contable, cta.fecha_exigible) < 0 then 0 else ROUND(MONTHS_BETWEEN(f_fecha_contable, cta.fecha_exigible), 2) + 1 end meses_vencimiento ");
			     stringSqlQuery.append(", case when MONTHS_BETWEEN(f_fecha_contable, cta.fecha_exigible) >= 12 then 1 else case when MONTHS_BETWEEN(f_fecha_contable, cta.fecha_exigible) >= 9 then 2 else case when MONTHS_BETWEEN(f_fecha_contable, cta.fecha_exigible) >= 6 then 3 else case when MONTHS_BETWEEN(f_fecha_contable, cta.fecha_exigible) >= 3 then 4 else 5 end end end end clasificacion ");
			     stringSqlQuery.append(", riesgo_vivo insoluto ");
			     stringSqlQuery.append(", so.descripcion status ");
			     stringSqlQuery.append(", cta.impagados ");
			     stringSqlQuery.append(", o.numero_contrato ");
			     stringSqlQuery.append(", nvl(acc.C_13120100,0) + nvl(sid.C_13120100,0) Capital_Exigible ");
			     stringSqlQuery.append(", nvl(acc.C_13120200,0) + nvl(sid.C_13120200,0) Capital_No_Exigible ");
			     stringSqlQuery.append(", nvl(acc.C_13533200,0) + nvl(sid.C_13533200,0) Interes ");
			     stringSqlQuery.append(", nvl(acc.C_62010000,0) + nvl(sid.C_62010000,0) saldo_insolvencia ");
			     stringSqlQuery.append(", nvl(acc.C_13530300,0) + nvl(sid.C_13530300,0) IVA ");
			     stringSqlQuery.append(", cpr.descripcion propietario ");
			     stringSqlQuery.append(", trim(vcp.nombre || ' ' ||vcp.paterno || ' ' || vcp.materno ) nombre_persona ");
			     stringSqlQuery.append(", o.fecha_activacion ");
			     stringSqlQuery.append("from operaciones o ");
			     stringSqlQuery.append("left outer join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper and po.cve_status in(7, 8, 19, 20, 22, 23, 25, 9, 18, 21, 24) "); 
			     stringSqlQuery.append("left outer join cat_status_operacion so on po.cve_status = so.cve_status ");
			     stringSqlQuery.append("left outer join vw_clientes_prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER ");
			     stringSqlQuery.append("left outer join cat_personas cp on vcp.tp = cp.tipo_persona ");
			     stringSqlQuery.append("inner join fmatf_t_cat_propietario cpr on o.id_propietario = cpr.id_propietario ");
			     stringSqlQuery.append("inner join ( ");
			    	   stringSqlQuery.append("select ac.id_oper ");
			           stringSqlQuery.append(", sum(case when ac.id_cuenta = 62010000 then case when ac.naturaleza ='D' then ac.importe else -ac.importe end else 0 end) C_62010000 ");
			           stringSqlQuery.append(", sum(case when ac.id_cuenta = 13120100 then case when ac.naturaleza ='D' then ac.importe else -ac.importe end else 0 end) C_13120100 ");
			           stringSqlQuery.append(", sum(case when ac.id_cuenta = 13120200 then case when ac.naturaleza ='D' then ac.importe else -ac.importe end else 0 end) C_13120200 ");
			           stringSqlQuery.append(", sum(case when ac.id_cuenta = 13533200 then case when ac.naturaleza ='D' then ac.importe else -ac.importe end else 0 end) C_13533200 ");
			           stringSqlQuery.append(", sum(case when ac.id_cuenta = 13530300 then case when ac.naturaleza ='D' then ac.importe else -ac.importe end else 0 end) C_13530300 ");
			           stringSqlQuery.append("from asientos_contables ac ");
			           stringSqlQuery.append("group by ac.id_oper ");
			      stringSqlQuery.append(")acc on o.id_oper = acc.id_oper "); 
			      stringSqlQuery.append("left join saldos_iniciales_diciembre sid on o.id_oper = sid.id_oper "); 
			      stringSqlQuery.append("left join ( ");
			    	   stringSqlQuery.append("select si.id_oper ");
			           stringSqlQuery.append(", sum(case when (amortiza > nvl(cobro_amortiza,0)) and fecha_exigible < sysdate then 1 else 0 end) impagados ");
			           stringSqlQuery.append(", sum(capital - cobro_capital) riesgo_vivo ");
			           stringSqlQuery.append(", min(case when (amortiza > nvl(cobro_amortiza,0)) then si.fecha_exigible else null end) fecha_exigible "); 
			           stringSqlQuery.append("from ( ");
			        		stringSqlQuery.append("select a.id_oper ");
			                stringSqlQuery.append(", a.numero_recibo ");
			                stringSqlQuery.append(", a.amortizacion + a.extra + a.interes + a.iva amortiza ");
			                stringSqlQuery.append(", nvl(cobro_amortizacion,0) + nvl(cobro_interes,0) + nvl(cobro_iva,0) cobro_amortiza ");
			                stringSqlQuery.append(", a.amortizacion + a.extra capital ");
			                stringSqlQuery.append(", nvl(cobro_amortizacion,0) cobro_capital ");
			                stringSqlQuery.append(", a.fecha_fin + 1 fecha_exigible ");
			                stringSqlQuery.append("from amortizaciones a ");
			                stringSqlQuery.append("left join ( ");
			                	stringSqlQuery.append("select ca.id_oper ");
			                     stringSqlQuery.append(", ca.numero_recibo ");
			                     stringSqlQuery.append(", sum(ca.amortizacion) cobro_amortizacion ");
			                     stringSqlQuery.append(", sum(ca.interes) cobro_interes ");
			                     stringSqlQuery.append(", sum(ca.iva) cobro_iva ");
			                     stringSqlQuery.append("from cobros_amortizacion ca "); 
			                     stringSqlQuery.append("inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo "); 
			                     stringSqlQuery.append("inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro in ( 1, 2, 3, 4, 5, 6, 10, 11, 12) "); 
			                     stringSqlQuery.append("group by ca.id_oper, ca.numero_recibo "); 
		                     stringSqlQuery.append(")cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo "); 
		                stringSqlQuery.append(") si group by si.id_oper ");
		          stringSqlQuery.append(") cta on o.id_oper = cta.id_oper "); 
			      stringSqlQuery.append("where po.cve_status in(7, 8, 19, 20, 22, 23, 25) or (po.cve_status in (9, 18, 21, 24) and acc.C_62010000 > 0) ");
		      stringSqlQuery.append(") dt ");		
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
		query.addEntity(VwInsolvencias.class);
		
	}
}
