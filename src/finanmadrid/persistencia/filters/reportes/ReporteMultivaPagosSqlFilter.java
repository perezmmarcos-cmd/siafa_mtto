package finanmadrid.persistencia.filters.reportes;

import java.util.Date;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.dominio.archivos.ArchivoConstantes.ArchivosExcelHoja;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.ReporteMultivaPagos;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ReporteMultivaPagosSqlFilter extends SqlFilter{

	private Long periodo;
	private Date fechaInicio;
	private Date fechaFin;
	private ArchivosExcelHoja reporte;
	
	public ReporteMultivaPagosSqlFilter(ArchivosExcelHoja reporte, Long periodo, Date fechaInicio, Date fechaFin) {
		super();
		this.periodo = periodo;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.reporte = reporte;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cbr.contrato, cbr.estatus, cbr.fecha_cobro  ");
		stringSqlQuery.append(", sum(nvl(cbr.exigibles,0)) pagos ");
		stringSqlQuery.append(", sum(case when cbr.saldo_capital > 0 then cbr.Adelantado + case when cbr.Anticipado > 0 and cbr.Adelantado > 0 then cbr.Anticipado else 0 end else 0 end) adelantados ");
		stringSqlQuery.append(", sum(case when cbr.saldo_capital > 0 and cbr.Adelantado <= 0 then cbr.Anticipado else 0 end) anticipados ");
		stringSqlQuery.append(", sum(cbr.Liquidacion_Total) liquidaciones_totales ");
		stringSqlQuery.append(", sum(case when cbr.saldo_capital <= 0 and cbr.adelantado > 0 then cbr.adelantado else 0 end) liquidaciones_adelantadas ");
		stringSqlQuery.append(", sum(case when cbr.saldo_capital <= 0 and cbr.Anticipado > 0 then cbr.Anticipado else 0 end) liquidaciones_anticipadas ");
		stringSqlQuery.append(", sum(nvl(cbr.incrementos,0)) incrementos ");
		stringSqlQuery.append(", max(nvl(ria.mensualidad,0)) cuota   ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {	
		stringSqlQuery.append("from ( ");
		stringSqlQuery.append("        select ");
		stringSqlQuery.append("          c.fecha_cobro, a.numero_recibo, dc.id_det_cobro ");
		stringSqlQuery.append("          ,to_number(op.numero_contrato) contrato, cso.descripcion Estatus ");
		stringSqlQuery.append("        , sum(case when a.fecha_inicio < a.fecha_fin and a.fecha_fin +1 <= vfpc.Fecha_inicio ");
		stringSqlQuery.append("               then nvl(cnt.capital,0) + nvl(cnt.interes,0) + nvl(cnt.iva,0) ");
		stringSqlQuery.append("               else  0 end) exigibles ");
		stringSqlQuery.append("        , sum(case when a.fecha_inicio < a.fecha_fin and a.fecha_fin +1 > vfpc.Fecha_inicio ");
		stringSqlQuery.append("               then nvl(cnt.capital,0) + nvl(cnt.interes,0) + nvl(cnt.iva,0)  ");
		stringSqlQuery.append("               else  0 end) Adelantado ");
		stringSqlQuery.append("        , sum(case when a.fecha_inicio >= a.fecha_fin and nvl(cnt.interes,0) <= 0 and dc.id_tipo_aplicacion_cobro not in (4,5,6) ");
		stringSqlQuery.append("               then nvl(cnt.capital,0) + nvl(cnt.interes,0) + nvl(cnt.iva,0)  ");
		stringSqlQuery.append("               else  0 end) Anticipado ");
		stringSqlQuery.append("        , sum(case when a.fecha_inicio >= a.fecha_fin and nvl(cnt.interes,0) > 0 and dc.id_tipo_aplicacion_cobro in (4,5,6) ");
		stringSqlQuery.append("               then nvl(cnt.capital,0) + nvl(cnt.interes,0) + nvl(cnt.iva,0)  ");
		stringSqlQuery.append("               else  0 end) Liquidacion_Total ");
		stringSqlQuery.append("        , 0 incrementos  ");
		stringSqlQuery.append("        , sld.saldo_capital ");

		stringSqlQuery.append("        from operaciones op  ");
		stringSqlQuery.append("        inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("        inner join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("        inner join ( ");
		stringSqlQuery.append("              select ac.id_oper, ac.numero_recibo, ac.referencia ");
		stringSqlQuery.append("              , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,14010309)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) capital ");
		stringSqlQuery.append("              , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) interes     ");
		stringSqlQuery.append("              , sum(nvl(case when (ac.id_cuenta in (14030002,14030100,14030200,14040200) or (ac.id_cuenta in (24030804,24030806) and ac.id_transaccion = 225) )and ct.id_proceso = 2 then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) IVA ");
		stringSqlQuery.append("              from asientos_contables ac  ");
		stringSqlQuery.append("              inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("              inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso = 2 ");
		stringSqlQuery.append("              where ac.id_cuenta in (13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,51400000,14030002,14030100,14030200,14040200,24030806,24030804,14010309) ");
		stringSqlQuery.append("              group by ac.id_oper, ac.numero_recibo, ac.referencia ");
		stringSqlQuery.append("        ) cnt on op.id_oper = cnt.id_oper  ");
		stringSqlQuery.append("        inner join det_cobros dc on cnt.referencia  = dc.id_det_cobro  ");
		stringSqlQuery.append("        inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) between :fechaInicio and :fechaFin ");
		stringSqlQuery.append("        inner join amortizaciones a on cnt.id_oper = a.id_oper and cnt.numero_recibo = a.numero_recibo  ");
		stringSqlQuery.append("        left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo ");
		stringSqlQuery.append("        left join ( ");
		stringSqlQuery.append("            select cnt.id_oper, cnt.numero_recibo, dc.id_det_cobro ");
		stringSqlQuery.append("            , a.insoluto ");
		stringSqlQuery.append("            , nvl(cnt.capital,0) cobro_capital ");
		stringSqlQuery.append("            , sum(nvl(cnt.capital,0)) over (partition by cnt.id_oper, cnt.numero_recibo, dc.id_det_cobro order by co.fecha_cobro asc rows unbounded preceding) cobro_capital_acum ");
		stringSqlQuery.append("            , a.insoluto - sum(nvl(cnt.capital,0)) over (partition by cnt.id_oper, cnt.numero_recibo, dc.id_det_cobro order by co.fecha_cobro asc rows unbounded preceding) saldo_capital ");
		stringSqlQuery.append("            from (         ");
		stringSqlQuery.append("                  select ac.id_oper, ac.numero_recibo, ac.referencia ");
		stringSqlQuery.append("                  , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,14010309)  then case ac.naturaleza when 'C' then ac.importe else -ac.importe  end else 0 end,0)) capital ");
		stringSqlQuery.append("                  from asientos_contables ac  ");
		stringSqlQuery.append("                  inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("                  inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso = 2 ");
		stringSqlQuery.append("                  where ac.id_cuenta in (13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,51400000,14030002,14030100,14030200,14040200,24030806,14010309)                   ");
		stringSqlQuery.append("                  group by ac.id_oper, ac.numero_recibo, ac.referencia ");
		stringSqlQuery.append("            ) cnt  ");
		stringSqlQuery.append("            inner join det_cobros dc on cnt.referencia = dc.id_det_cobro ");
		stringSqlQuery.append("            inner join cobros co on dc.id_cobro = co.id_cobro  ");
		stringSqlQuery.append("            inner join amortizaciones a on cnt.id_oper = a.id_oper and  cnt.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append("            group by cnt.id_oper, cnt.numero_recibo,dc.id_det_cobro, co.fecha_cobro, a.insoluto, a.amortizacion, nvl(cnt.capital,0) ");
		stringSqlQuery.append("            order by cnt.id_oper, cnt.numero_recibo, co.fecha_cobro ");
		stringSqlQuery.append("        ) sld on a.id_oper = sld.id_oper and  a.numero_recibo = sld.numero_recibo and  dc.id_det_cobro = sld.id_det_cobro ");
//		stringSqlQuery.append("        left outer join (  ");
//		stringSqlQuery.append("              select a.id_oper,  a.amortizacion + a.interes mensualidad  ");
//		stringSqlQuery.append("              from amortizaciones a  ");
//		stringSqlQuery.append("              inner join (  ");
//		stringSqlQuery.append("                    SELECT a.id_oper  ");
//		stringSqlQuery.append("                    , min(a.fecha_fin) fecha_fin           ");
//		stringSqlQuery.append("                    FROM amortizaciones a  ");
//		stringSqlQuery.append("                    LEFT OUTER JOIN (   ");
//		stringSqlQuery.append("                          SELECT ca.id_oper  ");
//		stringSqlQuery.append("                          ,ca.numero_recibo  ");
//		stringSqlQuery.append("                          ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");
//		stringSqlQuery.append("                          FROM cobros_amortizacion ca  ");
//		stringSqlQuery.append("                          inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
//		stringSqlQuery.append("                          inner join cobros co on dc.id_cobro = co.id_cobro  ");
//		stringSqlQuery.append("                          GROUP BY ca.id_oper, ca.numero_recibo   ");
//		stringSqlQuery.append("                    ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");
//		stringSqlQuery.append("                    where NVL(cobros_a.importe,0) <= 0  ");
//		stringSqlQuery.append("                    group by a.id_oper  ");
//		stringSqlQuery.append("              ) cu on a.id_oper = cu.id_oper and a.fecha_fin = cu.fecha_fin ");
//		stringSqlQuery.append("              where a.fecha_inicio < a.fecha_fin ");
//		stringSqlQuery.append("        ) ria on op.id_oper = ria.id_oper  ");
		stringSqlQuery.append("        where op.id_propietario = :propietario  ");
		stringSqlQuery.append("        group by c.fecha_cobro, ");
		stringSqlQuery.append("        to_number(op.numero_contrato),sld.saldo_capital , cso.descripcion, a.numero_recibo, dc.id_det_cobro, c.fecha_cobro ");
//		stringSqlQuery.append("        order by to_number(op.numero_contrato), c.fecha_cobro , a.numero_recibo ");
		stringSqlQuery.append("        union all ");		
		stringSqlQuery.append("        select c.fecha_contable, ac.numero_recibo, ac.referencia, to_number(op.numero_contrato) contrato, cso.descripcion Estatus  ");
		stringSqlQuery.append("        , 0 exigibles  ");
		stringSqlQuery.append("        , 0 Adelantado  ");
		stringSqlQuery.append("        , 0 Anticipado  ");
		stringSqlQuery.append("        , 0 Liquidacion_Total  ");
		stringSqlQuery.append("        , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300)  then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) incrementos ");
		stringSqlQuery.append("        , 0 saldo_capital ");
		stringSqlQuery.append("        from asientos_contables ac   ");
		stringSqlQuery.append("        inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo ");
		stringSqlQuery.append("        inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso = 14  ");
		stringSqlQuery.append("        inner join operaciones op on ac.id_oper = op.id_oper ");
		stringSqlQuery.append("        inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append("        inner join cat_status_operacion cso on po.cve_status = cso.cve_status  ");
		stringSqlQuery.append("        where ac.id_cuenta in (13120200,13533200,13120100,13530300)  ");
		stringSqlQuery.append("        and op.id_propietario = :propietario ");
		stringSqlQuery.append("        and trunc(c.fecha_contable)  between :fechaInicio and :fechaFin ");
		stringSqlQuery.append("        group by c.fecha_contable, ac.numero_recibo, ac.referencia, to_number(op.numero_contrato), cso.descripcion ");
		stringSqlQuery.append(") cbr ");
		stringSqlQuery.append("left outer join (  ");
		stringSqlQuery.append("      select to_number(op.numero_contrato) contrato,  a.amortizacion + a.interes mensualidad  ");
		stringSqlQuery.append("      from amortizaciones a  ");
		stringSqlQuery.append("      inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario = :propietario  ");
		stringSqlQuery.append("      inner join (  ");
		stringSqlQuery.append("            SELECT a.id_oper  ");
		stringSqlQuery.append("            , min(a.fecha_fin) fecha_fin ");
		stringSqlQuery.append("            FROM amortizaciones a  ");
		stringSqlQuery.append("            LEFT OUTER JOIN (   ");
		stringSqlQuery.append("                   SELECT ca.id_oper  ");
		stringSqlQuery.append("                   ,ca.numero_recibo  ");
		stringSqlQuery.append("                   ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe ");
		stringSqlQuery.append("                   FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("                   inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
		stringSqlQuery.append("                   inner join cobros co on dc.id_cobro = co.id_cobro  ");
		stringSqlQuery.append("                   GROUP BY ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("           ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo ");
		stringSqlQuery.append("           where NVL(cobros_a.importe,0) <= 0  ");
		stringSqlQuery.append("           group by a.id_oper  ");
		stringSqlQuery.append("      ) cu on a.id_oper = cu.id_oper and a.fecha_fin = cu.fecha_fin ");
		stringSqlQuery.append("      where a.fecha_inicio < a.fecha_fin ");
		stringSqlQuery.append(") ria on cbr.contrato = ria.contrato  ");
		
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("propietario", Propietario.MULTIVA.getId());
		query.setParameter("periodo", periodo);
		query.setParameter("fechaInicio", fechaInicio);
		query.setParameter("fechaFin", fechaFin);
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by cbr.contrato, cbr.estatus, cbr.fecha_cobro ");
		
		stringSqlQuery.append("having ");
		switch(reporte){
		case GENERAL:
			stringSqlQuery.append(" sum(cbr.exigibles) > 0 ");		
			stringSqlQuery.append(" or sum(case when cbr.saldo_capital > 0 then cbr.Adelantado + case when cbr.Anticipado > 0 and cbr.Adelantado > 0 then cbr.Anticipado else 0 end else 0 end) > 0 ");
			stringSqlQuery.append(" or sum(case when cbr.saldo_capital > 0 and cbr.Adelantado <= 0 then cbr.Anticipado else 0 end) > 0 ");
			stringSqlQuery.append(" or sum(cbr.Liquidacion_Total) > 0 ");
			stringSqlQuery.append(" or sum(case when cbr.saldo_capital <= 0 and cbr.adelantado > 0 then cbr.adelantado else 0 end) > 0 ");
			stringSqlQuery.append(" or sum(case when cbr.saldo_capital <= 0 and cbr.Anticipado > 0 then cbr.Anticipado else 0 end) > 0 ");
			stringSqlQuery.append(" or sum(cbr.incrementos) > 0 ");
			break;
		case PAGOS:
			stringSqlQuery.append("sum(cbr.exigibles) > 0 ");
			break;
		case ADELANTADOS:
			stringSqlQuery.append(" sum(case when cbr.saldo_capital > 0 then cbr.Adelantado + case when cbr.Anticipado > 0 and cbr.Adelantado > 0 then cbr.Anticipado else 0 end else 0 end) > 0 ");
			break;
		case ANTICPADOS:
			stringSqlQuery.append(" sum(case when cbr.saldo_capital > 0 and cbr.Adelantado <= 0 then cbr.Anticipado else 0 end) > 0 ");
			break;
		case LIQUIDACIONES_ADELANTADAS:
			stringSqlQuery.append(" sum(case when cbr.saldo_capital <= 0 and cbr.adelantado > 0 then cbr.adelantado else 0 end) > 0 ");
			break;
		case LIQUIDACIONES_ANTICIPADAS:
			stringSqlQuery.append(" sum(case when cbr.saldo_capital <= 0 and cbr.Anticipado > 0 then cbr.Anticipado else 0 end) > 0 ");
			break;
		case LIQUIDACIONES_TOTALES:
			stringSqlQuery.append(" sum(cbr.Liquidacion_Total) > 0 ");
			break;
		case INCREMENTOS:
			stringSqlQuery.append(" sum(cbr.incrementos) > 0 ");
			break;				
		default:
			break;
		}
		
		stringSqlQuery.append("order by cbr.contrato, cbr.fecha_cobro ");
	}

	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(ReporteMultivaPagos.class);
		
	}
}

