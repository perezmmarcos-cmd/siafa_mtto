package finanmadrid.persistencia.filters.cobros;

import java.util.Date;

import org.apache.commons.lang.ArrayUtils;
import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.comun.dominio.parser.Parser;
import finanmadrid.constantes.ConstantesContable.ProcesosContables;
import finanmadrid.constantes.SiafaConstantes.EstatusOperacionGrupos;
import finanmadrid.constantes.SiafaConstantes.Propietario;
import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.SqlRptDispersionCobranza;

/**
 *
 *  
 * @author amarroqu
 *
 */
public class RptDispersionCobranzaSqlFilter extends SqlFilter {
	
	
	private Long[] idPropietarios;
	private Long[] carterasCIBanco;
	
	private Long tipoCartera;
	private Long estatusCartera;
	
	private Long idPeriodo;
	private Date fechaInicio;
	private Date fechaFin;

	
	public RptDispersionCobranzaSqlFilter(Long idPeriodo, Date fechaInicio, Date fechaFin, Long[] idPropietarios, Long[] carterasCIBanco, Long tipoCartera, Long estatusCartera) {
		super();
		
		this.idPropietarios = idPropietarios;
		this.carterasCIBanco = carterasCIBanco;
		
		this.tipoCartera = tipoCartera;
		this.estatusCartera = estatusCartera;
		
		this.idPeriodo = idPeriodo;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select cp.descripcion propietario  ");
		stringSqlQuery.append(" , to_number(op.numero_contrato) NUMERO_CONTRATO  ");

		stringSqlQuery.append(" , nvl(atc.ex_capital_actual,0)  CAPITAL_EXIGIBLE  ");
		stringSqlQuery.append(" , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin <= add_months(vfpc.Fecha_fin,-1) then nvl(cbr.capital,0) else 0 end) COBRO_CAPITAL_EXIGIBLE  ");
		stringSqlQuery.append(" , sum(case when (trunc(a.fecha_inicio) >= trunc(a.fecha_fin) and ((a.interes > 0 and ria.fecha_fin is null) or a.interes <= 0)) and  ((ria.fecha_fin is null and atc.fecha_fin is null) or ria.fecha_fin <= vfpc.Fecha_fin) then nvl(cbr.capital,0) else 0 end)  REDUCCION_CAPITAL_ORDINARIA  ");

		stringSqlQuery.append(" , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(cbr.capital,0) else 0 end) COBRO_CAPITAL_ANTICIPADO  ");
		stringSqlQuery.append(" , sum(case when (trunc(a.fecha_inicio) >= trunc(a.fecha_fin) and ((a.interes > 0 and ria.fecha_fin is null) or a.interes <= 0)) and ((ria.fecha_fin is null and atc.fecha_fin is not null) or ria.fecha_fin > vfpc.Fecha_fin) then nvl(cbr.capital,0) else 0 end)  REDUCCION_CAPITAL_ANTCIPADA  ");

		stringSqlQuery.append(" , nvl(atc.ex_interes_actual,0)  INTERES_EXIGIBLE  ");
		stringSqlQuery.append(" , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin <= add_months(vfpc.Fecha_fin,-1) then nvl(cbr.interes,0) else 0 end) COBRO_INTERES_EXIGIBLE  ");
		stringSqlQuery.append(" , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(cbr.interes,0) else 0 end) COBRO_INTERES_ANTICIPADO  ");
		stringSqlQuery.append(" , sum(case when trunc(a.fecha_inicio) >= trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(cbr.interes,0) else 0 end) INTERES_LIQUIDACION_ANTICIPADA          ");

		stringSqlQuery.append(" , nvl(atc.ex_iva_actual,0)  IVA_EXIGIBLE  ");
		stringSqlQuery.append(" , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin <= add_months(vfpc.Fecha_fin,-1) then nvl(cbr.iva,0) else 0 end) COBRO_IVA_EXIGIBLE  ");
		stringSqlQuery.append(" , sum(case when trunc(a.fecha_inicio) < trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(cbr.iva,0) else 0 end) COBRO_IVA_ANTICIPADO  ");
		stringSqlQuery.append(" , sum(case when trunc(a.fecha_inicio) >= trunc(a.fecha_fin) and a.fecha_fin > add_months(vfpc.Fecha_fin,-1)  then nvl(cbr.iva,0) else 0 end) IVA_LIQUIDACION_ANTICIPADA      ");

		stringSqlQuery.append(" , sum(nvl(p.penalizacion,0) + nvl(p.penalizacion_iva,0)) INTERESES_MORATORIOS  ");
		stringSqlQuery.append(" , sum(nvl(cbr.moratorio,0) ) COB_PENALIZACION  ");
		stringSqlQuery.append(" , sum(nvl(cbr.moratorio_iva,0) ) IVA_POR_PAGAR  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op  ");
		stringSqlQuery.append(" left join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper  ");
		stringSqlQuery.append(" left join fmatf_t_cat_propietario cp on op.id_propietario = cp.id_propietario  ");
		stringSqlQuery.append(" left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo  ");
		stringSqlQuery.append(" left outer join ( ");
		stringSqlQuery.append("         select  conta.id_oper, conta.numero_recibo, conta.referencia,conta.fecha_contable ");
		stringSqlQuery.append("         , conta.capital, conta.interes, conta.iva ");
		stringSqlQuery.append("         , conta.moratorio, conta.moratorio_iva ");
		stringSqlQuery.append("         from ( ");
		stringSqlQuery.append("                 select ac.id_oper, ac.numero_recibo, ac.referencia,c.fecha_contable  ");
		stringSqlQuery.append("                 , sum(nvl(case when ac.id_cuenta in (13120200,13533200,13120100,13530300,14010309)  then case ac.naturaleza when 'C' then -ac.importe else ac.importe  end else 0 end,0)) capital  ");
		stringSqlQuery.append("                 , sum(nvl(case when ac.id_cuenta in (13190500,13720200,13190800,13720100,51400000)  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) interes      ");
		stringSqlQuery.append("                 , sum(nvl(case when ac.id_cuenta in (14030002,14030100,14030200,14040200) or (ac.id_cuenta in (24030806,24030804) and ac.id_transaccion = 225)  then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) IVA  ");
		stringSqlQuery.append("                 , sum(nvl(case when ac.id_cuenta in (51420000,51460000) then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) moratorio  ");
		stringSqlQuery.append("                 , sum(nvl(case when ac.id_cuenta in (24030806) and ac.id_transaccion <> 225 then case ac.naturaleza when 'C' then ac.importe * -1 else ac.importe  end else 0 end,0)) moratorio_iva  ");
		stringSqlQuery.append("                 from asientos_contables ac   ");
		stringSqlQuery.append("                 inner join operaciones op on ac.id_oper = op.id_oper ");
		if(idPropietarios != null){
			stringSqlQuery.append("                 and op.id_propietario in (:idPropietarios) ");
		}
		stringSqlQuery.append("                 inner join contabilidad c on ac.id_contabilidad = c.id_contabilidad and c.id_periodo = :periodo          ");
		stringSqlQuery.append("                 inner join cat_transacciones ct on ac.id_transaccion = ct.id_transaccion and ct.id_proceso = :proceso  ");
		stringSqlQuery.append("                 where ac.id_cuenta in (13120200,13120100,13533200,13530300,13190800,13190500,13720100,13720200,51400000,14030002,14030100,14030200,14040200,24030806,51420000,51460000,24030804,14010309)  ");
		stringSqlQuery.append("                 group by ac.id_oper, ac.numero_recibo, ac.referencia,c.fecha_contable  ");
		stringSqlQuery.append("         ) conta  ");
		stringSqlQuery.append("         inner join det_cobros dc on conta.referencia = dc.id_det_cobro  ");
		stringSqlQuery.append("         inner join cobros co on dc.id_cobro = co.id_cobro  ");
		if (fechaInicio != null && fechaFin != null) {
			stringSqlQuery.append(" and co.fecha_cobro between TO_DATE(:fechaInicio ,'DD/MM/YYYY HH24:MI:SS') and TO_DATE(:fechaFin,'DD/MM/YYYY HH24:MI:SS') ");
		}
		stringSqlQuery.append(" ) cbr on op.id_oper = cbr.id_oper  ");		
	
		stringSqlQuery.append(" left outer join amortizaciones a on op.id_oper = a.id_oper and cbr.numero_recibo = a.numero_recibo ");
		stringSqlQuery.append(" left outer join (  ");
		stringSqlQuery.append("     select p.id_oper, p.aux_1 numero_recibo, max(p.importe) penalizacion, max(p.iva) penalizacion_iva  ");
		stringSqlQuery.append("     from penalizaciones p  ");
		stringSqlQuery.append("     inner join cobros_penalizacion cpe on p.id_penalizacion = cpe.id_penalizacion        ");
		stringSqlQuery.append("     group by p.id_oper, p.aux_1  ");
		stringSqlQuery.append(" ) p on a.id_oper = p.id_oper and a.numero_recibo = p.numero_recibo  ");
		stringSqlQuery.append(" left outer join (  ");
		stringSqlQuery.append("       select a.id_oper  ");
		stringSqlQuery.append("       , max(case when a.fecha_fin = vfpc.Fecha_fin and a.interes > 0 and a.fecha_inicio < a.fecha_fin then a.fecha_fin else null end) fecha_fin  ");
		stringSqlQuery.append("       , max(case when a.fecha_fin = add_months(vfpc.Fecha_fin,-1) and a.interes > 0 and a.fecha_inicio < a.fecha_fin then nvl(a.amortizacion,0) + nvl(a.extra,0) else 0 end) ex_capital_actual        ");
		stringSqlQuery.append("       , max(case when a.fecha_fin = add_months(vfpc.Fecha_fin,-1) and a.interes > 0 and a.fecha_inicio < a.fecha_fin then nvl(a.interes,0) else 0 end) ex_interes_actual      ");
		stringSqlQuery.append("       , max(case when a.fecha_fin = add_months(vfpc.Fecha_fin,-1) and a.interes > 0 and a.fecha_inicio < a.fecha_fin then nvl(a.iva,0) else 0 end) ex_iva_actual  ");
		stringSqlQuery.append("       from amortizaciones a   ");
		stringSqlQuery.append("       left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo  ");
		stringSqlQuery.append("       group by a.id_oper  ");
		stringSqlQuery.append(" ) atc on op.id_oper = atc.id_oper ");
		stringSqlQuery.append(" left outer join (   ");
		stringSqlQuery.append("      SELECT a.id_oper ");
		stringSqlQuery.append("      , min(a.fecha_fin) fecha_fin ");
		stringSqlQuery.append("       FROM amortizaciones a   ");
		stringSqlQuery.append("       LEFT OUTER JOIN (   ");
		stringSqlQuery.append("           SELECT ca.id_oper   ");
		stringSqlQuery.append("               ,ca.numero_recibo   ");
		stringSqlQuery.append("               , max(co.fecha_cobro) ultima_fecha_cobro   ");
		stringSqlQuery.append("               ,SUM(NVL(ca.amortizacion,0)) cobro_amort_capital   ");
		stringSqlQuery.append("               ,SUM(NVL(ca.interes,0)) cobro_amort_interes   ");
		stringSqlQuery.append("               ,SUM(NVL(ca.iva,0)) cobro_amort_iva   ");
		stringSqlQuery.append("               ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe   ");
		stringSqlQuery.append("           FROM cobros_amortizacion ca   ");
		stringSqlQuery.append("           inner join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("           left outer join vw_fecha_periodo_conta vfpc on vfpc.id_periodo = :periodo  ");
		stringSqlQuery.append("           inner join cobros co on dc.id_cobro = co.id_cobro and co.fecha_cobro <= vfpc.Fecha_fin      ");
		stringSqlQuery.append("           GROUP BY ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("       ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo   ");
		stringSqlQuery.append("       where ROUND(NVL(cobros_a.importe,0),2) <= 0   ");
		stringSqlQuery.append("       group by a.id_oper  ");
		stringSqlQuery.append(" ) ria on op.id_oper = ria.id_oper  ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		String aux = "where ";
		
		if(idPropietarios != null && idPropietarios.length > 0){
			stringSqlQuery.append(aux +" op.id_propietario in (:idPropietarios) ");
			aux = "and ";
		}
		
		if (tipoCartera != null) {
			stringSqlQuery.append(aux +" op.id_tipo_cartera  = :tipoCartera ");
			aux = "and ";
		}
		
		if (estatusCartera != null) {
			stringSqlQuery.append(aux +" po.cve_status in (:carteraViva) ");
			aux = "and ";
		}
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("proceso", ProcesosContables.COBROS.getId());
		query.setParameter("periodo", idPeriodo);
		
		if(idPropietarios != null && idPropietarios.length > 0){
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
			query.setParameterList("idPropietarios", propietarios);
		}
		
		if (tipoCartera != null) {
			query.setParameter("tipoCartera", tipoCartera);	
		}
		
		if (estatusCartera != null) {
			EstatusOperacionGrupos estatusOperacionGrupo = EstatusOperacionGrupos.getEstatusOperacionById(estatusCartera);
			query.setParameterList("carteraViva", estatusOperacionGrupo.getGroup());
		}
		
		if (fechaInicio != null && fechaFin != null) {
			query.setParameter("fechaInicio", Parser.shDateFormato(fechaInicio, "dd/MM/yyyy")+" 00:00:00");
			query.setParameter("fechaFin", Parser.shDateFormato(fechaFin, "dd/MM/yyyy")+" 23:59:59");
		}
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by cp.descripcion, to_number(op.numero_contrato), fecha_activacion,nvl(atc.ex_capital_actual,0), nvl(atc.ex_interes_actual,0), nvl(atc.ex_iva_actual,0)  ");
		stringSqlQuery.append("order by op.fecha_activacion ");
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlRptDispersionCobranza.class);
	}
}
