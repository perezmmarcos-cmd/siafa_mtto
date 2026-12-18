package finanmadrid.persistencia.filters.cartera;

import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptSaldosCartera;

/**
 *
 *  
 * @author amarroqu
 *
 */

public class RptSaldosCarteraSqlFilter extends SqlFilter {
	
	private Long idPeriodo;
	private Long[] idPropietarios;
	private Long estatusCartera;
	private Long[] carterasCIBanco;
	
	public RptSaldosCarteraSqlFilter(Long idPeriodo, Long estatusCartera, Long[] idPropietariosArray, Long[] carterasCIBanco) {
		super();
		this.idPeriodo = idPeriodo;
		this.estatusCartera = estatusCartera;
		this.idPropietarios = idPropietariosArray;		
		this.carterasCIBanco = carterasCIBanco;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select cp.descripcion propietario ");
		stringSqlQuery.append(", to_number(op.numero_contrato) NUMERO_CONTRATO ");
		stringSqlQuery.append(", vcp.nombre || decode(vcp.tp,1,' ' || vcp.paterno || ' ' || vcp.materno ,'') nombre_cliente ");

		stringSqlQuery.append(", nvl(atc.saldo_capital,0) saldo_capital ");
		stringSqlQuery.append(", nvl(coma.pendiente,0) com_pendiente ");
		stringSqlQuery.append(", nvl(coma.iva,0) com_pendiente_iva ");

		stringSqlQuery.append(", nvl(atc.saldo_interes,0) interes_impagado ");
		stringSqlQuery.append(", nvl(atc.saldo_iva,0) iva_impagado ");

		stringSqlQuery.append(", nvl(atc.ex_capital_anticipado,0) ex_capital_anticipado ");
		stringSqlQuery.append(", nvl(atc.ex_interes_anticipado,0) ex_interes_anticipado ");
		stringSqlQuery.append(", nvl(atc.ex_iva_anticipado,0) ex_iva_anticipado ");
		stringSqlQuery.append(", case when po.cve_status in (9,18,21) then atc.ultima_fecha_cobro else null end fecha_liquidacion ");
		stringSqlQuery.append(", cso.descripcion estatus_operativo ");
		stringSqlQuery.append(", atc.fecha_vencimiento_ria  ");
		stringSqlQuery.append(", atc.recibos_impagados ");
		stringSqlQuery.append(", atc.meses_atraso ");
		stringSqlQuery.append(", case when atc.ultimo_exigible >= vfp.Fecha_fin+1 then months_between(atc.ultimo_exigible,vfp.Fecha_inicio) else 0 end plazo_remanente ");
		stringSqlQuery.append(", atc.ultimo_exigible ");
		
			
			
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from operaciones op ");
		stringSqlQuery.append("left join prospecto_operaciones po  on op.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("left join vw_clientes_prospecto vcp on po.id_pros_oper = vcp.ID_PROS_OPER ");
		stringSqlQuery.append("left join cat_status_operacion cso on po.cve_status = cso.cve_status ");
		stringSqlQuery.append("left join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario ");
		stringSqlQuery.append("left join vw_fecha_periodo_conta vfp on vfp.ID_PERIODO = :periodo ");
		stringSqlQuery.append("left join ( ");
		stringSqlQuery.append("      select iniac.id_oper ");
		stringSqlQuery.append("            , sum(pendiente)  pendiente ");
		stringSqlQuery.append("            , sum(iva)  iva ");
		stringSqlQuery.append("      from ( ");
		stringSqlQuery.append("            select ac.id_oper ");
		stringSqlQuery.append("            , c.id_periodo        ");
		stringSqlQuery.append("            , nvl(sum(case when ac.id_cuenta = 14080200 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  pendiente            ");
		stringSqlQuery.append("            , nvl(sum(case when ac.id_cuenta = 14080201 then case when ac.naturaleza = 'D' then ac.importe else -1 * ac.importe end else 0 end),0)  iva ");
		stringSqlQuery.append("            from contabilidad c  ");
		stringSqlQuery.append("            inner join asientos_contables ac on c.id_contabilidad = ac.id_contabilidad ");
		stringSqlQuery.append("            inner join operaciones op on ac.id_oper = op.id_oper and op.id_propietario in (:idPropietario) ");
		stringSqlQuery.append("            inner join VW_FECHA_PERIODO_CONTA vfpc ON  c.id_periodo =  vfpc.ID_PERIODO and vfpc.ID_PERIODO <= :periodo ");
		stringSqlQuery.append("            where ac.id_cuenta in (14080200,14080201)  ");
		stringSqlQuery.append("            group by ac.id_oper, c.id_periodo ");
		stringSqlQuery.append("            union all ");
		stringSqlQuery.append("            select sid.id_oper ");
		stringSqlQuery.append("            , 0 id_periodo ");
		stringSqlQuery.append("            , nvl(sid.c_14080200,0) pendiente ");
		stringSqlQuery.append("            , nvl(sid.c_14080201,0) iva ");
		stringSqlQuery.append("            from saldos_iniciales_diciembre sid ");
		stringSqlQuery.append("            inner join operaciones op on sid.id_oper = op.id_oper and op.id_propietario in (:idPropietario) ");
		stringSqlQuery.append("      ) iniac ");
		stringSqlQuery.append("      group by iniac.id_oper ");
		stringSqlQuery.append(") coma on op.id_oper = coma.id_oper ");
		stringSqlQuery.append("left outer join ( ");
		stringSqlQuery.append("     SELECT a.id_oper ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) then nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.cobro_amort_capital,0) else 0 end) saldo_capital ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and a.fecha_fin <= vfpc.Fecha_fin then nvl(a.interes,0) - nvl(cobros_a.cobro_amort_interes,0) else 0 end) saldo_interes ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and a.fecha_fin <= vfpc.Fecha_fin then nvl(a.iva,0) -  nvl(cobros_a.cobro_amort_iva,0) else 0 end ) saldo_iva         ");
		stringSqlQuery.append("      , max(cobros_a.ultima_fecha_cobro) ultima_fecha_cobro ");		
		stringSqlQuery.append("      , min(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) > 0  ");
		stringSqlQuery.append("                then a.fecha_fin else null end)+1 fecha_vencimiento_ria ");
		stringSqlQuery.append("      , max(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(add_months(vfpc.Fecha_fin,1),a.fecha_fin) > 0  ");
		stringSqlQuery.append("                then MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) else 0 end) meses_atraso ");
		stringSqlQuery.append("      , sum(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) and MONTHS_BETWEEN(vfpc.Fecha_fin,a.fecha_fin) > 0  ");
		stringSqlQuery.append("                then 1 else 0 end) recibos_impagados       ");
		stringSqlQuery.append("      , max(case when  NVL(cobros_a.importe,0) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2) then a.FECHA_FIN + 1 else null end) ultimo_exigible ");
		
		stringSqlQuery.append("      , max(case when a.fecha_fin = vfpc.Fecha_fin and a.interes > 0 then nvl(a.amortizacion,0) + nvl(a.extra,0) - nvl(cobros_a.cobro_amort_capital,0) else 0 end) ex_capital_anticipado       ");
		stringSqlQuery.append("      , max(case when a.fecha_fin = vfpc.Fecha_fin and a.interes > 0 then nvl(a.interes,0) - nvl(cobros_a.cobro_amort_interes,0) else 0 end) ex_interes_anticipado ");
		stringSqlQuery.append("      , max(case when a.fecha_fin = vfpc.Fecha_fin and a.interes > 0 then nvl(a.iva,0) - nvl(cobros_a.cobro_amort_iva,0) else 0 end) ex_iva_anticipado ");
		
		stringSqlQuery.append("      FROM amortizaciones a  ");
		stringSqlQuery.append("      inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario in (:idPropietario) ");
		stringSqlQuery.append("      left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("      LEFT OUTER JOIN (  ");
		stringSqlQuery.append("          SELECT ca.id_oper ");
		stringSqlQuery.append("              ,ca.numero_recibo ");
		stringSqlQuery.append("              , max(c.fecha_cobro) ultima_fecha_cobro  ");
		stringSqlQuery.append("              ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital ");
		stringSqlQuery.append("              ,SUM(NVL(ca.interes,0)) cobro_amort_interes ");
		stringSqlQuery.append("              ,SUM(NVL(ca.iva,0)) cobro_amort_iva  ");
		stringSqlQuery.append("              ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe          ");
		stringSqlQuery.append("          FROM cobros_amortizacion ca  ");
		stringSqlQuery.append("          inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario in (:idPropietario) ");
		stringSqlQuery.append("          left join vw_fecha_periodo_conta vfpc on vfpc.ID_PERIODO = :periodo ");
		stringSqlQuery.append("          inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro  ");
		stringSqlQuery.append("          inner join cobros c on dc.id_cobro = c.id_cobro and trunc(c.fecha_cobro) <= vfpc.fecha_fin ");
		stringSqlQuery.append("          GROUP BY ca.id_oper, ca.numero_recibo  ");
		stringSqlQuery.append("      ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo        ");
		stringSqlQuery.append("      group by a.id_oper              ");
		stringSqlQuery.append(") atc on op.id_oper = atc.id_oper ");
		
		
 
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		if (idPropietarios != null && idPropietarios.length > 0) {
			stringSqlQuery.append(aux +" op.id_propietario in (:idPropietario) ");
			aux = "and ";
		}
		
		if (estatusCartera != null) {
			stringSqlQuery.append(aux +" po.cve_status in (:carteraViva) ");
			aux = "and ";
		}		
		
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {

		query.setParameter("periodo", idPeriodo);
		
		if (estatusCartera != null) {
			EstatusOperacionGrupos estatusOperacionGrupo = EstatusOperacionGrupos.getEstatusOperacionById(estatusCartera);
			query.setParameterList("carteraViva", estatusOperacionGrupo.getGroup());
		}

		if (idPropietarios != null && idPropietarios.length > 0) {
			
			Long[] propietarios = new Long[0];	
			for (Long id: idPropietarios) {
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
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("order by op.fecha_activacion desc ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptSaldosCartera.class);
	}


	



}
