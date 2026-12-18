package finanmadrid.persistencia.filters.procesos.cierre;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.beans.operaciones.OperaStsParams.EstatusCartera;
import finanmadrid.constantes.ConstantesContable;
import finanmadrid.constantes.SiafaConstantes;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlProvisionIntereses;

/**
 * 
 * @author AMARROQUIN
 *
 */
public class ProvisionInteresesSqlFilter extends SqlFilter {
	
	private Long idOper;
	private Long numeroRecibo;
	
	public ProvisionInteresesSqlFilter() {
		super();
	}

	public ProvisionInteresesSqlFilter(Long idOper, Long numeroRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select op.id_oper, a.numero_recibo ");
		stringSqlQuery.append(", a.interes - nvl(con.prov_interes,0) interes ");
		stringSqlQuery.append(", a.iva - nvl(con.prov_iva,0) iva");
		stringSqlQuery.append(", null capital_no_exigible ");
		stringSqlQuery.append(", null capital_exigible ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("from operaciones op ");
		if (idOper == null && numeroRecibo == null) {
			stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
			stringSqlQuery.append("left join vw_fecha_periodo_conta vfp on vfp.abierto = :estatusPeriodo ");
		}
		stringSqlQuery.append("left join amortizaciones a on  op.id_oper = a.id_oper ");		
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("     select ac.id_oper, ac.numero_recibo ");
		stringSqlQuery.append("     , sum(case when ac.id_cuenta in (13190800,13190500,13720100,13720200) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end) prov_interes ");
		stringSqlQuery.append("     , sum(case when ac.id_cuenta in (14030002,14030100,14030200,14040200) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe end else 0 end) prov_iva ");
		stringSqlQuery.append("     from asientos_contables ac ");
		stringSqlQuery.append("     left join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion ");
		stringSqlQuery.append("     where ct.id_proceso = 6 and ac.id_cuenta in (13190800,13190500,13720100,13720200,14030002,14030100,14030200,14040200) ");
		stringSqlQuery.append("     group by ac.id_oper, ac.numero_recibo ");
		stringSqlQuery.append(") con on a.id_oper = con.id_oper and a.numero_recibo = con.numero_recibo ");
		stringSqlQuery.append("where ((a.interes - nvl(con.prov_interes,0)) <> 0 or (a.iva - nvl(con.prov_iva,0)) <> 0) ");
		
		if (idOper != null && numeroRecibo != null) {
			stringSqlQuery.append("and op.id_oper = :idOper and a.numero_recibo = :numeroRecibo ");
			
		} else {
		
			stringSqlQuery.append("and op.id_estatus_cartera = :estatusCartera and po.cve_status in (:carteraViva) and a.fecha_fin = vfp.Fecha_fin ");
			stringSqlQuery.append("union all ");
			stringSqlQuery.append("select cd.id_oper, 0 numero_recibo ");
			stringSqlQuery.append(", case when tao.tasa_anual > 0 or tao.tasa_anual is not null then nvl(con.insoluto,0) * tao.tasa_anual/12 else 0 end interes  ");
			stringSqlQuery.append(", (case when tao.tasa_anual > 0 or tao.tasa_anual is not null then nvl(con.insoluto,0) * tao.tasa_anual/12 else 0 end) * nvl(iva.valor,0) iva ");
			stringSqlQuery.append(", null capital_no_exigible  ");
			stringSqlQuery.append(", null capital_exigible  ");
			stringSqlQuery.append("from  FMATF_T_CONTINGENCIA_DETALLE cd ");
			stringSqlQuery.append("left join operaciones op on cd.id_oper = op.id_oper ");
			stringSqlQuery.append("left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper ");
			stringSqlQuery.append("left join VW_TASAS_OPERACIONES tao on cd.id_oper = tao.id_oper ");
			stringSqlQuery.append("left join ( ");
			stringSqlQuery.append("     select vpvc.id_pros_oper, ci.valor ");
			stringSqlQuery.append("    from vw_pros_vehiculo_cotizacion vpvc ");
			stringSqlQuery.append("    left join cotizaciones c on vpvc.id_cotizacion = c.id_cotizacion ");
			stringSqlQuery.append("    left join cat_iva ci on c.cve_iva = ci.cve_iva ");
			stringSqlQuery.append(") iva on tao.id_pros_oper = iva.id_pros_oper ");
			stringSqlQuery.append("left join (  ");
			stringSqlQuery.append("      SELECT a.id_oper ");
			stringSqlQuery.append("      , min(a.numero_recibo) ");
			stringSqlQuery.append("      , max(a.insoluto) insoluto ");
			stringSqlQuery.append("      ,sum(NVL(cobros_a.importe,0)) cobroImporte");
			stringSqlQuery.append("      FROM amortizaciones a  ");
			stringSqlQuery.append("      left join operaciones op on a.id_oper = op.id_oper  ");
			stringSqlQuery.append("      left join ( ");
			stringSqlQuery.append("            SELECT ca.id_oper, ca.numero_recibo ");
			stringSqlQuery.append("            ,SUM(NVL(ca.amortizacion,0) ) + sum(NVL(ca.interes,0))+ sum(NVL(ca.iva,0)) importe ");
			stringSqlQuery.append("            FROM cobros_amortizacion ca ");
			stringSqlQuery.append("            left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro ");
			stringSqlQuery.append("            left join cobros c on dc.id_cobro = c.id_cobro   ");
			stringSqlQuery.append("            left join VW_FECHA_PERIODO_CONTA cpc on cpc.abierto = :estatusPeriodo ");
			stringSqlQuery.append("            where trunc(c.fecha_cobro) <= cpc.fecha_fin  ");
			stringSqlQuery.append("            GROUP BY ca.id_oper, ca.numero_recibo   ");
			stringSqlQuery.append("      ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo    ");
			stringSqlQuery.append("      left join VW_FECHA_PERIODO_CONTA cpc on cpc.abierto = :estatusPeriodo  ");
			stringSqlQuery.append("      where  ROUND(NVL(cobros_a.importe,0),2)   < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)  ");
			stringSqlQuery.append("      and a.fecha_fin > add_months(cpc.fecha_fin,-1) ");
			stringSqlQuery.append("      group by a.id_oper ");
			stringSqlQuery.append(") con on cd.id_oper = con.id_oper ");
			stringSqlQuery.append("left join VW_FECHA_PERIODO_CONTA cpc on cpc.abierto = :estatusPeriodo ");
			stringSqlQuery.append("where cpc.Fecha_fin between cd.fecha_inicio and cd.fecha_fin ");	
			stringSqlQuery.append("and op.id_estatus_cartera = :estatusCartera and po.cve_status in (:carteraViva) ");
			stringSqlQuery.append("and (  cd.fecha_inicio < cpc.Fecha_inicio or (con.cobroImporte=0 and  cd.fecha_inicio = cpc.Fecha_inicio)  ) ");
			
		}
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if (idOper == null && numeroRecibo == null) {
			query.setParameter("estatusPeriodo", SiafaConstantes.ACTIVO);
			query.setParameter("estatusCartera", EstatusCartera.VIGENTE.getId());
			query.setParameterList("carteraViva", ConstantesContable.CARTERA_VIVA);
		} else {
			query.setParameter("idOper", idOper);
			query.setParameter("numeroRecibo", numeroRecibo);
		}
		System.out.println("QUERY PROVISION:" + query.getQueryString() );
	}


	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}


	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlProvisionIntereses.class);
	}

}
