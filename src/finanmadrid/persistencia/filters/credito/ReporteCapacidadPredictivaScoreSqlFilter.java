package finanmadrid.persistencia.filters.credito;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCapacidadPredictivaScore;


/**
 * @author MCHAVEZ
 * @since 14/12/2017
 *
 */
public class ReporteCapacidadPredictivaScoreSqlFilter extends SqlFilter {

	private Long idPeriodo;
	private String fechaFin;
	private String fechaInicio;
	
	
	public ReporteCapacidadPredictivaScoreSqlFilter() {
		super();
	}
	
	public ReporteCapacidadPredictivaScoreSqlFilter(Long idPeriodo, String fechaFin, String fechaInicio) {
		super();
		this.idPeriodo = idPeriodo;
		this.fechaFin = fechaFin;
		this.fechaInicio = fechaInicio;
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select op.numero_contrato contrato ");
		stringSqlQuery.append(" , ftc2.descripcion predictamen ");
		stringSqlQuery.append(" , bc.cad_recibida cad_recibida ");
		stringSqlQuery.append(" , null bc_score ");
		stringSqlQuery.append(" , CASE WHEN ftn.dictamen is not null then ftc.descripcion  ");
		stringSqlQuery.append("   	   WHEN fso.dictamen_final is not null then cd.descripcion "); 
		stringSqlQuery.append("        else null end scoring ");
		stringSqlQuery.append(" , ftc.descripcion scoring ");
		stringSqlQuery.append(" , cso.descripcion estatus ");
		stringSqlQuery.append(" , da.dias_atraso dias_atraso ");
		stringSqlQuery.append(" , to_char(op.fecha_activacion,'dd/mm/yyyy') fecha_disposicion ");
		stringSqlQuery.append(" , mf.monto importe_financiado ");
		stringSqlQuery.append(" , cot.plazo plazo ");
		stringSqlQuery.append(" , ROUND(im.saldo,2) importe_impagado ");
		stringSqlQuery.append(" , eprc.pi pi ");
		stringSqlQuery.append(" , pro.descripcion propietario ");
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op ");
		stringSqlQuery.append(" inner join prospecto_operaciones pr on pr.id_pros_oper = op.id_pros_oper and pr.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append(" inner join prospecto p on p.id_pros_oper = pr.id_pros_oper and p.tipo_accesorio in (4) and p.id_rol = 1 and p.status_activo = 'S' ");
		stringSqlQuery.append(" inner join cat_status_operacion cso on cso.cve_status = pr.cve_status ");
		stringSqlQuery.append(" inner join vw_pros_accesorios_financiados vpa on vpa.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append(" inner join cotizaciones cot on cot.id_cotizacion = vpa.id_cotizacion ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario pro on pro.id_propietario = op.id_propietario ");
		stringSqlQuery.append(" left join fmatf_t_scoring_operacion fso on fso.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append(" left join fmatf_t_cat_dictamen cd on cd.id_dictamen = fso.dictamen_final ");
		stringSqlQuery.append(" left join FMATF_T_NVO_SCORING_OPERACION ftn on ftn.id_pros_oper = pr.id_pros_oper ");
		stringSqlQuery.append(" left join Fmatf_t_Cat_Nvo_Dictamen ftc on ftc.id_dictamen = ftn.dictamen ");
		stringSqlQuery.append(" left join fmatf_t_scoring_individual fsi on fsi.id_scoring_operacion = ftn.id_scoring and fsi.id_rol = 1 ");
		stringSqlQuery.append(" left join Fmatf_t_Cat_Nvo_Dictamen ftc2 on ftc2.id_dictamen = fsi.dictamen_inicial ");
		
		stringSqlQuery.append(" left outer join( ");
		stringSqlQuery.append("	     SELECT PRO.ID_PROS_OPER  ");
		stringSqlQuery.append("			     , bas.id_estatus_autenticacion ");
		stringSqlQuery.append("			     , bas.id_forma_autenticacion ");
		stringSqlQuery.append("				 , bas.id_autenticacion ");
		stringSqlQuery.append("				 , bas.cad_recibida ");
		stringSqlQuery.append("			     FROM PROSPECTO PRO  ");
		stringSqlQuery.append("				 inner join prospecto_operaciones po on po.id_pros_oper = pro.id_pros_oper ");
		stringSqlQuery.append("				 inner join buros_autenticados bas on bas.id_autenticacion = pro.id_accesorio ");
		stringSqlQuery.append("			     WHERE PRO.TIPO_ACCESORIO IN (11) AND PRO.ID_ROL in (1) and bas.id_estatus_autenticacion = 1 AND PRO.STATUS_ACTIVO = 'S' ");
		stringSqlQuery.append("			     and pro.id_pros_oper   in (select distinct nso.id_pros_oper from FMATF_T_NVO_SCORING_OPERACION nso) ");
		stringSqlQuery.append("			) bc on bc.id_pros_oper = pr.id_pros_oper 		 ");
		
		stringSqlQuery.append(" inner join vw_monto_financiado mf on mf.id_pros_oper = op.id_pros_oper ");
		stringSqlQuery.append(" left join fmatf_t_eprc_consumo eprc on eprc.id_oper = op.id_oper and eprc.id_periodo = :idPeriodo ");

		stringSqlQuery.append(" 		left outer join( ");
		stringSqlQuery.append(" 				  SELECT opers.numero_contrato, ");
		stringSqlQuery.append(" 				         opers.id_pros_oper, ");
		stringSqlQuery.append(" 				         ria.fecha_vencimiento_pago, ");
		stringSqlQuery.append(" 				         ria.meses_atraso, ");
		stringSqlQuery.append(" 				         CASE WHEN ria.meses_atraso = 0 THEN 0  ELSE to_date(:fechaFin, 'dd/MM/yyyy') - ria.fecha_vencimiento_pago + 1 END dias_atraso, ");
		stringSqlQuery.append(" 				         tc.descripcion tipo_cartera ");
		stringSqlQuery.append(" 				  from operaciones opers ");
		stringSqlQuery.append(" 				  inner join prospecto_operaciones po on po.id_pros_oper = opers.id_pros_oper ");
		stringSqlQuery.append(" 				  inner join FMATF_T_CAT_TIPOS_CARTERA tc on tc.id_tipo_cartera = opers.id_tipo_cartera ");
		stringSqlQuery.append(" 				  left outer join (SELECT a.id_oper, ");
		stringSqlQuery.append(" 				                      max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro, ");
		stringSqlQuery.append(" 				                      min(case when ROUND(NVL(cobros_a.importe, 0), 2) < ROUND(NVL(a.amortizacion, 0) + NVL(a.interes, 0) + NVL(a.iva, 0) + NVL(a.extra, 0), 2) and ");
		stringSqlQuery.append(" 				                      MONTHS_BETWEEN(add_months(trunc(TO_DATE(:fechaFin,'dd/MM/yyyy')),1), a.fecha_fin) > 0 then a.fecha_fin ");
		stringSqlQuery.append(" 				                      else add_months(trunc(to_date(:fechaFin, 'dd/MM/yyyy')), -1)end) + 1 fecha_vencimiento_pago, ");
		stringSqlQuery.append(" 				                      max(case when ROUND(NVL(cobros_a.importe, 0), 2) < ROUND(NVL(a.amortizacion, 0) + NVL(a.interes, 0) + NVL(a.iva, 0) + NVL(a.extra, 0), 2) and ");
		stringSqlQuery.append(" 				                      MONTHS_BETWEEN(add_months(trunc(to_date(:fechaFin,'dd/MM/yyyy')),1), a.fecha_fin) > 0 then  ");
		stringSqlQuery.append(" 				                      MONTHS_BETWEEN(trunc(to_date(:fechaFin, 'dd/MM/yyyy')), a.fecha_fin) else 0 end) meses_atraso, ");
		stringSqlQuery.append(" 				                      max(CASE WHEN a.NUMERO_RECIBO = 1 THEN add_months(a.FECHA_FIN + 1, -1) END) fecha_inicio, ");
		stringSqlQuery.append(" 				                      max(CASE WHEN a.NUMERO_RECIBO = 1 THEN a.FECHA_FIN + 1 END) primer_exigible, ");
		stringSqlQuery.append(" 				                      max(CASE WHEN a.NUMERO_RECIBO = 1 THEN a.INSOLUTO END) insoluto_inicial, ");
		stringSqlQuery.append(" 				                      sum(a.amortizacion + a.interes + a.iva + a.extra) ppa ");
		stringSqlQuery.append(" 				                   FROM amortizaciones a ");
		stringSqlQuery.append(" 				                   LEFT OUTER JOIN (SELECT ca.id_oper, ");
		stringSqlQuery.append(" 				                                       ca.numero_recibo, ");
		stringSqlQuery.append(" 				                                       max(c.fecha_cobro) ultima_fecha_cobro, ");
		stringSqlQuery.append(" 				                                       SUM(NVL(ca.amortizacion, 0)) cobro_amort_capital, ");
		stringSqlQuery.append(" 				                                       SUM(NVL(ca.interes, 0)) cobro_amort_interes, ");
		stringSqlQuery.append(" 				                                       SUM(NVL(ca.iva, 0)) cobro_amort_iva, ");
		stringSqlQuery.append(" 				                                       SUM(NVL(ca.amortizacion, 0) + NVL(ca.interes, 0) + NVL(ca.iva, 0)) importe ");
		stringSqlQuery.append(" 				                                       FROM cobros_amortizacion ca ");
		stringSqlQuery.append(" 				                                       inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append(" 				                                       inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= TO_DATE(:fechaFin, 'dd/MM/yyyy') ");
		stringSqlQuery.append(" 				                                       GROUP BY ca.id_oper, ca.numero_recibo) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");
		stringSqlQuery.append(" group by a.id_oper) ria on opers.id_oper = ria.id_oper ");
		stringSqlQuery.append(" 				)da on da.id_pros_oper = pr.id_pros_oper ");		
		
		stringSqlQuery.append(" left outer join( ");
		stringSqlQuery.append("      select   ");
		stringSqlQuery.append("      imp.id_Oper  ");
		stringSqlQuery.append("      , imp.saldo ");
		stringSqlQuery.append("      , imp.recibos recibos_Impagados  ");
		stringSqlQuery.append("      , imp.ria num_Recibo_Ria  ");
		stringSqlQuery.append("      , imp.fecha_fin+1 Fecha_Impagado   ");
		stringSqlQuery.append("      from   ");
		stringSqlQuery.append("      (  ");
		stringSqlQuery.append("         select   ");
		stringSqlQuery.append("         si.id_oper  ");
		stringSqlQuery.append("         , (sum(si.amortiza) + sum(si.pena)) - (sum(si.cobro_amortiza) + sum(si.cobro_pena)) saldo  ");
		stringSqlQuery.append("         , count(si.numero_recibo) recibos  ");
		stringSqlQuery.append("         , min(si.numero_recibo) ria   ");
		stringSqlQuery.append("         , min(si.fecha_fin) fecha_fin  ");
		stringSqlQuery.append("         from   ");
		stringSqlQuery.append("         (   ");
		stringSqlQuery.append("            select a.id_oper  ");
		stringSqlQuery.append("            , a.numero_recibo  ");
		stringSqlQuery.append("            , a.amortizacion + a.extra + a.interes + a.iva amortiza  ");
		stringSqlQuery.append("            , nvl(cobro_amortizacion,0) + nvl(cobro_interes,0) + nvl(cobro_iva,0) cobro_amortiza  ");
		stringSqlQuery.append("            , nvl(p.importe,0) + nvl(p.iva,0) pena ");
		stringSqlQuery.append("            , nvl(cobro_pena,0) + nvl(cobro_iva_pena,0) cobro_pena  ");
		stringSqlQuery.append("            , a.fecha_fin    ");
		stringSqlQuery.append("            from amortizaciones a   ");
		stringSqlQuery.append("            inner join operaciones o on a.id_oper = o.id_oper   ");
		stringSqlQuery.append("            inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper    ");
		stringSqlQuery.append("            left join   ");
		stringSqlQuery.append("            (   ");
		stringSqlQuery.append("               select   ");
		stringSqlQuery.append("               ca.id_oper  ");
		stringSqlQuery.append("               , ca.numero_recibo  ");
		stringSqlQuery.append("               , sum(ca.amortizacion) cobro_amortizacion  ");
		stringSqlQuery.append("               , sum(ca.interes) cobro_interes  ");
		stringSqlQuery.append("               , sum(ca.iva) cobro_iva   ");
		stringSqlQuery.append("               from cobros_amortizacion ca   ");
		stringSqlQuery.append("               inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append("               inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro   ");
		stringSqlQuery.append("               in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)   ");
		stringSqlQuery.append("               group by ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("               )cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo   ");
		stringSqlQuery.append("            left join penalizaciones p on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo   ");
		stringSqlQuery.append("            left join   ");
		stringSqlQuery.append("            (   ");
		stringSqlQuery.append("               select   ");
		stringSqlQuery.append("               p.id_oper  ");
		stringSqlQuery.append("               , max(p.id_penalizacion) id_penalizacion  ");
		stringSqlQuery.append("               , aux_1 numero_recibo  ");
		stringSqlQuery.append("               , sum(cp.importe) cobro_pena  ");
		stringSqlQuery.append("               , sum(cp.iva) cobro_iva_pena   ");
		stringSqlQuery.append("               from penalizaciones p   ");
		stringSqlQuery.append("               left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion   ");
		stringSqlQuery.append("               inner join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro and dc.id_tipo_aplicacion_cobro  ");
		stringSqlQuery.append("               in ( 1, 2, 3, 4, 5, 6, 10, 11, 12)   ");
		stringSqlQuery.append("               group by p.id_oper, aux_1   ");
		stringSqlQuery.append("               )ccp on ccp.id_penalizacion = p.id_penalizacion   ");
		stringSqlQuery.append("            where (a.amortizacion + a.extra + a.interes + a.iva > nvl(cobro_amortizacion,0) + nvl(cobro_interes,0) + nvl(cobro_iva,0))   ");
		stringSqlQuery.append("            and fecha_fin + 1 < sysdate   ");
		stringSqlQuery.append("         ) si    ");
		stringSqlQuery.append("         group by si.id_oper   ");
		stringSqlQuery.append("      ) imp ");
		stringSqlQuery.append(" ) im on im.id_oper = op.id_oper ");
		stringSqlQuery.append(" where op.id_propietario != 80 ");
		stringSqlQuery.append(" and op.fecha_activacion between TO_DATE(:fechaInicio,'dd/MM/yyyy') and TO_DATE(:fechaFin,'dd/MM/yyyy') + 1 ");
		stringSqlQuery.append(" order by op.fecha_activacion ");
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		
		if (idPeriodo != null) {
			query.setParameter("idPeriodo", idPeriodo);
		}
		if (fechaFin != null) {
			query.setParameter("fechaFin", fechaFin);
		}
		if (fechaInicio != null) {
			query.setParameter("fechaInicio", fechaInicio);
		}
		
	}

	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {

	}

	
	/* (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCapacidadPredictivaScore.class);

	}
	
}
