package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlDiasDeAtrasoContratosCliente;

/**
 * 
 * @author MCHAVEZ
 * @since 22/01/2022
 *
 */
public class EvaluaDiasDeAtrasoClienteIpacSqlFilter extends SqlFilter {
	
	
	private Long idPersona;
	private Long idPeriodo;
	

	public EvaluaDiasDeAtrasoClienteIpacSqlFilter(Long idPersona, Long idPeriodo) {
		super();
		this.idPersona = idPersona;
		this.idPeriodo = idPeriodo;

	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select vcp.id_persona, count(vcp.id_persona) contratos_cliente, sum(nvl(ria.recibos_impagados,0)*30) recibos_impagados   ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from operaciones op  ");
		stringSqlQuery.append("     inner join prospecto_operaciones po on op.id_pros_oper = po.id_pros_oper and po.cve_status in (7,8,19,20,23,25) ");
		stringSqlQuery.append("     inner join vw_clientes_prospecto vcp on op.id_pros_oper = vcp.ID_PROS_OPER  ");
		stringSqlQuery.append("     left outer join (   ");
		stringSqlQuery.append("          SELECT a.id_oper  ");
		stringSqlQuery.append("          , max(MONTHS_BETWEEN(cpc.fecha_fin,a.fecha_fin)) meses_atraso             ");
		stringSqlQuery.append("          , count(*) recibos_impagados  ");
		stringSqlQuery.append("          FROM amortizaciones a  ");
		stringSqlQuery.append("          left join operaciones op on a.id_oper = op.id_oper  ");
		stringSqlQuery.append("          left join (   ");
		stringSqlQuery.append("                SELECT ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("                ,SUM(NVL(ca.amortizacion,0) + NVL(ca.interes,0) + NVL(ca.iva,0)) importe    ");
		stringSqlQuery.append("                FROM cobros_amortizacion ca   ");
		stringSqlQuery.append("                left join det_cobros dc on ca.id_det_cobro = dc.id_det_cobro   ");
		stringSqlQuery.append("                left join cobros c on dc.id_cobro = c.id_cobro   ");
		stringSqlQuery.append("                left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :idPeriodo  ");
		stringSqlQuery.append("                where trunc(c.fecha_cobro) <= cpc.fecha_fin  ");
		stringSqlQuery.append("                GROUP BY ca.id_oper, ca.numero_recibo   ");
		stringSqlQuery.append("          ) cobros_a ON a.id_oper = cobros_a.id_oper AND a.numero_recibo = cobros_a.numero_recibo    ");
		stringSqlQuery.append("          left join VW_FECHA_PERIODO_CONTA cpc on cpc.id_periodo = :idPeriodo  ");
		stringSqlQuery.append("          where ROUND(NVL(cobros_a.importe,0),2) < ROUND(NVL(a.amortizacion,0) + NVL(a.interes,0) + NVL(a.iva,0) + NVL(a.extra,0),2)   ");
		stringSqlQuery.append("          and a.fecha_fin <= add_months(cpc.fecha_fin,-1)   "); 
		stringSqlQuery.append("          and op.id_tipo_cartera = 2 and op.id_propietario = 44   ");
		stringSqlQuery.append("          group by a.id_oper  ");
		stringSqlQuery.append("    ) ria on op.id_oper = ria.id_oper      ");		
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append(" where op.id_tipo_cartera = 2 and op.id_propietario = 44 and vcp.id_persona = :idPersona  ");
		stringSqlQuery.append(" group by  vcp.id_persona ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idPersona", idPersona);
		query.setParameter("idPeriodo", idPeriodo);

	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDiasDeAtrasoContratosCliente.class);
	}

}

