package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlReporteCobranzaMultiva;

public class ReporteCobranzaMultivaSqlFilter extends SqlFilter {
	private Long periodo;
	
	
	public ReporteCobranzaMultivaSqlFilter(Long periodo) {
		super();
		this.periodo = periodo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select    ");
		stringSqlQuery.append(" to_number(op.numero_contrato) NO_CREDITO   ");
		stringSqlQuery.append(" , cso.descripcion ESTATUS   ");
		stringSqlQuery.append(" , prop.descripcion PROPIETARIO  ");
		stringSqlQuery.append(" , ts.tasa_anual TASA_DE_INTERES   ");
		stringSqlQuery.append(" , sum(nvl(atc.capital_no_exigible,0)) CAPITAL_VIGENTE   ");
		stringSqlQuery.append(" , max(nvl(atc.sig_cuota_interes,0)) * (EXTRACT(DAY FROM sysdate)/30) INTERES_VIGENTE   ");
		stringSqlQuery.append(" , max(nvl(atc.sig_cuota_iva,0)) * (EXTRACT(DAY FROM sysdate)/30) IVA_VIGENTE    ");
		stringSqlQuery.append(" , sum(nvl(atc.capital_exigible,0)) CAPITAL_VENCIDO   ");
		stringSqlQuery.append(" , sum(nvl(atc.interes_exigible,0)) INTERES_VENCIDO   ");
		stringSqlQuery.append(" , sum(nvl(atc.iva_exigible,0)) IVA_VENCIDO   ");
		stringSqlQuery.append(" , sum(nvl(atc.moratorio,0)) MORATORIOS_1   ");
		stringSqlQuery.append(" , sum(nvl(atc.iva_moratorio,0)) IVA_MORATORIO   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 1 and 30 then nvl(atc.capital_exigible,0) else 0 end) capital_1_30   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 1 and 30 then nvl(atc.interes_exigible,0) else 0 end) interes_1_30   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 1 and 30 then nvl(atc.iva_exigible,0) else 0 end) iva_1_30   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 31 and 60 then nvl(atc.capital_exigible,0) else 0 end) capital_31_60   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 31 and 60 then nvl(atc.interes_exigible,0) else 0 end) interes_31_60   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 31 and 60 then nvl(atc.iva_exigible,0) else 0 end) iva_31_60   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 61 and 90 then nvl(atc.capital_exigible,0) else 0 end) capital_61_90   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 61 and 90 then nvl(atc.interes_exigible,0) else 0 end) interes_61_90   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 61 and 90 then nvl(atc.iva_exigible,0) else 0 end) iva_61_90   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 91 and 120 then nvl(atc.capital_exigible,0) else 0 end) capital_91_120   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 91 and 120 then nvl(atc.interes_exigible,0) else 0 end) interes_91_120   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 91 and 120 then nvl(atc.iva_exigible,0) else 0 end) iva_91_120   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 121 and 150 then nvl(atc.capital_exigible,0) else 0 end) capital_121_150   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 121 and 150 then nvl(atc.interes_exigible,0) else 0 end) interes_121_150   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 121 and 150 then nvl(atc.iva_exigible,0) else 0 end) iva_121_150   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 151 and 180 then nvl(atc.capital_exigible,0) else 0 end) capital_151_180   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 151 and 180 then nvl(atc.interes_exigible,0) else 0 end) interes_151_180   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 151 and 180 then nvl(atc.iva_exigible,0) else 0 end) iva_151_180   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 181 and 210 then nvl(atc.capital_exigible,0) else 0 end) capital_181_210   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 181 and 210 then nvl(atc.interes_exigible,0) else 0 end) interes_181_210   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento between 181 and 210 then nvl(atc.iva_exigible,0) else 0 end) iva_181_210   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento > 210 then nvl(atc.capital_exigible,0) else 0 end) capital_221   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento > 210 then nvl(atc.interes_exigible,0) else 0 end) interes_221   ");
		stringSqlQuery.append(" , sum(case when atc.dias_vencimiento > 210 then nvl(atc.iva_exigible,0) else 0 end) iva_221   ");
		stringSqlQuery.append(" , sum(nvl(atc.capital_no_exigible,0))    ");
		stringSqlQuery.append(" + max(nvl(atc.sig_cuota_interes,0)) * (EXTRACT(DAY FROM sysdate)/30)    ");
		stringSqlQuery.append(" + max(nvl(atc.sig_cuota_iva,0)) * (EXTRACT(DAY FROM sysdate)/30)   ");
		stringSqlQuery.append(" + sum(nvl(atc.capital_exigible,0))    ");
		stringSqlQuery.append(" + sum(nvl(atc.interes_exigible,0))    ");
		stringSqlQuery.append(" + sum(nvl(atc.iva_exigible,0))    ");
		stringSqlQuery.append(" + sum(nvl(atc.moratorio,0))    ");
		stringSqlQuery.append(" + sum(nvl(atc.iva_moratorio,0)) TOTAL   ");

	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op   ");
		stringSqlQuery.append(" inner join fmatf_t_cat_propietario prop on op.id_propietario = prop.id_propietario   ");
		stringSqlQuery.append(" inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25)  ");
		stringSqlQuery.append(" inner join cat_status_operacion cso on po.cve_status = cso.cve_status   ");
		stringSqlQuery.append(" inner join vw_tasas_operaciones ts ON  op.id_pros_oper = ts.id_pros_oper   ");
		stringSqlQuery.append(" left outer join (   ");

		stringSqlQuery.append(" SELECT a.id_oper,a.fecha_fin+1 fecha_vencimiento   ");
		stringSqlQuery.append(" , case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then trunc(sysdate) - a.fecha_fin else 0 end dias_vencimiento         ");
		stringSqlQuery.append(" , sum(case when a.fecha_fin >= vfpc.fecha_fin and a.fecha_inicio < a.fecha_fin and nvl(a.interes,0) > 0 then nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.capital,0) else 0 end) capital_no_exigible   ");
		stringSqlQuery.append(" , max(case when a.fecha_fin = vfpc.fecha_fin and a.fecha_inicio < a.fecha_fin and nvl(a.interes,0) > 0 then nvl(a.interes,0) else 0 end) sig_cuota_interes   ");
		stringSqlQuery.append(" , max(case when a.fecha_fin = vfpc.fecha_fin and a.fecha_inicio < a.fecha_fin and nvl(a.interes,0) > 0 then nvl(a.iva,0) else 0 end) sig_cuota_iva   ");
		stringSqlQuery.append(" , sum(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(a.amortizacion,0)  + nvl(a.extra,0) - nvl(cobros_a.capital,0) else 0 end) capital_exigible   ");
		stringSqlQuery.append(" , sum(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(a.interes,0) - nvl(cobros_a.interes,0) else 0 end) interes_exigible   ");
		stringSqlQuery.append(" , sum(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(a.iva,0) -  nvl(cobros_a.iva,0) else 0 end ) iva_exigible           ");
		stringSqlQuery.append(" , max(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(mora.importe,0) else 0 end) moratorio    ");
		stringSqlQuery.append(" , max(case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then nvl(mora.iva,0) else 0 end) iva_moratorio          ");
		stringSqlQuery.append(" FROM amortizaciones a    ");
		stringSqlQuery.append(" inner join operaciones op on a.id_oper = op.id_oper and op.id_propietario in (select cat1.id_propietario from fmatf_t_cat_propietario cat1)    ");
		stringSqlQuery.append(" left join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = "+periodo+"   ");
		stringSqlQuery.append(" LEFT OUTER JOIN (    ");
		stringSqlQuery.append(" SELECT ca.id_oper   ");
		stringSqlQuery.append(" ,ca.numero_recibo   ");
		stringSqlQuery.append(" , max(c.fecha_cobro) ultima_fecha_cobro    ");
		stringSqlQuery.append(" ,SUM(NVL(ca.amortizacion,0)) capital   ");
		stringSqlQuery.append(" ,SUM(NVL(ca.interes,0)) interes   ");
		stringSqlQuery.append(" ,SUM(NVL(ca.iva,0)) iva    ");
		stringSqlQuery.append(" ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe            ");
		stringSqlQuery.append(" FROM cobros_amortizacion ca    ");
		stringSqlQuery.append(" inner join operaciones op on ca.id_oper = op.id_oper and op.id_propietario in (select cat1.id_propietario from fmatf_t_cat_propietario cat1)   ");
		stringSqlQuery.append(" inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro    ");
		stringSqlQuery.append(" inner join cobros c on dc.id_cobro = c.id_cobro   ");
		stringSqlQuery.append(" GROUP BY ca.id_oper, ca.numero_recibo    ");
		stringSqlQuery.append(" ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo          ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append(" select p.id_oper,p.aux_1 numero_recibo   ");
		stringSqlQuery.append(" , sum(nvl(p.importe,0) - nvl(cbr.importe,0)) importe   ");
		stringSqlQuery.append(" , sum(nvl(p.iva,0) - nvl(cbr.iva,0)) iva   ");
		stringSqlQuery.append(" from penalizaciones p        ");
		stringSqlQuery.append(" inner join operaciones op on p.id_oper = op.id_oper and op.id_propietario in (select cat1.id_propietario from fmatf_t_cat_propietario cat1)    ");
		stringSqlQuery.append(" left join (   ");
		stringSqlQuery.append(" select cp.id_penalizacion, cp.id_det_cobro   ");
		stringSqlQuery.append(" , sum(nvl(cp.importe,0)) importe   ");
		stringSqlQuery.append(" , sum(nvl(cp.iva,0)) iva   ");
		stringSqlQuery.append(" from cobros_penalizacion cp    ");
		stringSqlQuery.append(" group by cp.id_penalizacion, cp.id_det_cobro   ");
		stringSqlQuery.append(" ) cbr on p.id_penalizacion = cbr.id_penalizacion   ");
		stringSqlQuery.append(" group by p.id_oper, p.aux_1   ");
		stringSqlQuery.append(" ) mora on a.id_oper = mora.id_oper AND a.numero_recibo = mora.numero_recibo   ");
		stringSqlQuery.append(" where a.fecha_fin  > a.Fecha_inicio and a.interes > 0   ");
		stringSqlQuery.append(" group by a.id_oper,a.fecha_fin +1, trunc(sysdate) - a.fecha_fin        ");
		stringSqlQuery.append(" , case when  NVL(cobros_a.importe,0) < (NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0)) and a.fecha_fin+1 <= vfpc.Fecha_inicio then trunc(sysdate) - a.fecha_fin else 0 end   ");
		stringSqlQuery.append(" ) atc on op.id_oper = atc.id_oper    ");
		stringSqlQuery.append(" where op.id_propietario in (select cat1.id_propietario from fmatf_t_cat_propietario cat1)   ");
		stringSqlQuery.append(" group by to_number(op.numero_contrato), cso.descripcion, ts.tasa_anual, prop.descripcion  ");
		stringSqlQuery.append(" order by to_number(op.numero_contrato)  ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReporteCobranzaMultiva.class);
	}

}
