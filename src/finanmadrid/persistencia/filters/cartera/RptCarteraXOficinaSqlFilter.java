package finanmadrid.persistencia.filters.cartera;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.ConstantesContable;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptCarteraXOficina;

/**
 *
 *  
 * @author amarroqu
 *
 */

public class RptCarteraXOficinaSqlFilter extends SqlFilter {
	
	private Date fechaActivacion;
	private Long idPeriodo;
	
	public RptCarteraXOficinaSqlFilter(Date fechaActivacion, Long idPeriodo) {
		super();
		this.fechaActivacion = fechaActivacion;
		this.idPeriodo = idPeriodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    select ofi.nombre oficina ");
		stringSqlQuery.append("    , count(*) numero_contratos ");
		stringSqlQuery.append("    , sum(nvl(atc.saldo_capital,0)) saldo_capital  ");
		stringSqlQuery.append("    , sum(nvl(atc.capital_impagado,0)) capital_impagado  ");
		stringSqlQuery.append("    , sum(atc.recibos_impagados) recibos_impagados ");
		stringSqlQuery.append("    , avg(atc.meses_atraso) meses_atraso_prom ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    from operaciones op  ");
		stringSqlQuery.append("    inner join prospecto_operaciones po  on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva)  ");
		stringSqlQuery.append("    inner join datos_per_niveles pre on po.id_datos_per_nivel = pre.id_datos_per_nivel  ");
		stringSqlQuery.append("    inner join datos_per_niveles ofi on pre.id_nivel_1 = ofi.id_nivel_1 and ofi.id_nivel_2 is null ");
		stringSqlQuery.append("    left join vw_fecha_periodo_conta vfp on vfp.ID_PERIODO = :periodo ");
		stringSqlQuery.append("    left outer join (  ");
		stringSqlQuery.append("         SELECT a.id_oper  ");
		stringSqlQuery.append("          , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)  ");
		stringSqlQuery.append("                     then nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.cobro_amort_capital,0) else 0 end) saldo_capital  ");
		stringSqlQuery.append("          , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)  ");
		stringSqlQuery.append("                           and a.fecha_fin < vfpc.Fecha_fin ");
		stringSqlQuery.append("                     then nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.cobro_amort_capital,0) else 0 end) capital_impagado ");
		stringSqlQuery.append("          , max(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(vfpc.Fecha_fin,1),a.fecha_fin) > 0   ");
		stringSqlQuery.append("                    then MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) else 0 end) meses_atraso  ");
		stringSqlQuery.append("          , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) > 0   ");
		stringSqlQuery.append("                    then 1 else 0 end) recibos_impagados        ");
		stringSqlQuery.append("          , max(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) then a.FECHA_FIN + 1 else null end) ultimo_exigible  ");
		stringSqlQuery.append("          FROM amortizaciones a   ");
		stringSqlQuery.append("          inner join operaciones op on a.id_oper = op.id_oper  ");
		stringSqlQuery.append("          inner join prospecto_operaciones po  on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("          left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo  ");
		stringSqlQuery.append("          LEFT OUTER JOIN (   ");
		stringSqlQuery.append("              SELECT ca.id_oper  ");
		stringSqlQuery.append("                  ,ca.numero_recibo  ");
		stringSqlQuery.append("                  , max(c.fecha_cobro) ultima_fecha_cobro   ");
		stringSqlQuery.append("                  ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital  ");
		stringSqlQuery.append("                  ,SUM(NVL(ca.interes,0)) cobro_amort_interes  ");
		stringSqlQuery.append("                  ,SUM(NVL(ca.iva,0)) cobro_amort_iva   ");
		stringSqlQuery.append("                  ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe           ");
		stringSqlQuery.append("              FROM cobros_amortizacion ca   ");
		stringSqlQuery.append("              inner join operaciones op on ca.id_oper = op.id_oper  ");
		stringSqlQuery.append("              inner join prospecto_operaciones po  on op.id_pros_oper = po.id_pros_oper and po.cve_status in (:carteraViva) ");
		stringSqlQuery.append("              left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo  ");
		stringSqlQuery.append("              inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("              inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= vfpc.fecha_fin  ");
		stringSqlQuery.append("              GROUP BY ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("          ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo         ");
		stringSqlQuery.append("          group by a.id_oper ");
		stringSqlQuery.append("    ) atc on op.id_oper = atc.id_oper ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("    where trunc(op.fecha_activacion) >= :fechaActivacion ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);		
		query.setParameter("periodo", idPeriodo);
		query.setParameter("fechaActivacion", fechaActivacion);
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by ofi.nombre  ");
		stringSqlQuery.append(" order by ofi.nombre desc ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptCarteraXOficina.class);
	}


	



}
