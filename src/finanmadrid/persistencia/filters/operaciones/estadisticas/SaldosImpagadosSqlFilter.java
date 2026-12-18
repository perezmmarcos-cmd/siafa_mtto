package finanmadrid.persistencia.filters.operaciones.estadisticas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSaldosImpagados;

/**
 * 
 * @author amarroqu
 */
public class SaldosImpagadosSqlFilter extends SqlFilter {
	
	
	public static final Integer INSERT = 1;	
	private Integer operacion;
	private Long idOper;
	

	
	public SaldosImpagadosSqlFilter(final Long idOper) {
		super();
		this.idOper = idOper;
	}
	
	public SaldosImpagadosSqlFilter(final Long idOper, final Integer operacion) {
		super();
		this.idOper = idOper;
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		
		if(operacion != null && INSERT.equals(operacion)) {
			stringSqlQuery.append("insert into saldos_impagados (id_oper,SALDOS_IMPAGADOS,RECIBOS_IMPAGADOS,NUM_RECIBO_RIA) ");
		}
		
		stringSqlQuery.append("select si.id_oper ");
		stringSqlQuery.append(", (sum(si.amortiza) + sum(si.pena)) - (sum(si.cobro_amortiza) + sum(si.cobro_pena)) SALDOS_IMPAGADOS ");
		stringSqlQuery.append(", count(si.numero_recibo) RECIBOS_IMPAGADOS ");
		stringSqlQuery.append(", min(si.numero_recibo) NUM_RECIBO_RIA ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from ( ");
		stringSqlQuery.append("     select a.id_oper,");
		stringSqlQuery.append("           a.numero_recibo,");
		stringSqlQuery.append("           a.amortizacion + a.extra + a.interes + a.iva amortiza,");
		stringSqlQuery.append("           nvl(cobro_amortizacion, 0) + nvl(cobro_interes, 0) + ");
		stringSqlQuery.append("           nvl(cobro_iva, 0) cobro_amortiza, ");
		stringSqlQuery.append("           nvl(p.importe, 0) + nvl(p.iva, 0) pena, ");
		stringSqlQuery.append("           nvl(cobro_pena, 0) + nvl(cobro_iva_pena, 0) cobro_pena ");
		stringSqlQuery.append("      from amortizaciones a ");
		stringSqlQuery.append("      inner join operaciones o on a.id_oper = o.id_oper and o.id_oper = :idOper ");
		stringSqlQuery.append("      inner join prospecto_operaciones po on o.id_pros_oper = po.id_pros_oper ");
		stringSqlQuery.append("      left join ( ");
		stringSqlQuery.append("                  select ca.id_oper,");
		stringSqlQuery.append("                       ca.numero_recibo,");
		stringSqlQuery.append("                       sum(ca.amortizacion) cobro_amortizacion,");
		stringSqlQuery.append("                       sum(ca.interes) cobro_interes,");
		stringSqlQuery.append("                       sum(ca.iva) cobro_iva");
		stringSqlQuery.append("                  from cobros_amortizacion ca");
		stringSqlQuery.append("                  inner join amortizaciones a on ca.id_oper = a.id_oper and ca.numero_recibo = a.numero_recibo");
		stringSqlQuery.append("                  inner join det_cobros dc ON ca.id_det_cobro = dc.id_det_cobro and dc.id_tipo_aplicacion_cobro in (1, 2, 3, 4, 5, 6, 10, 11, 12)");
		stringSqlQuery.append("                  where ca.id_oper = :idOper ");
		stringSqlQuery.append("                  group by ca.id_oper, ca.numero_recibo");
		stringSqlQuery.append("      ) cca on cca.id_oper = a.id_oper and cca.numero_recibo = a.numero_recibo");
		stringSqlQuery.append("      left join penalizaciones p on p.id_oper = a.id_oper and p.aux_1 = a.numero_recibo");
		stringSqlQuery.append("      left join (");
		stringSqlQuery.append("                  select p.id_oper,");
		stringSqlQuery.append("                       max(p.id_penalizacion) id_penalizacion,");
		stringSqlQuery.append("                       aux_1 numero_recibo,");
		stringSqlQuery.append("                       sum(cp.importe) cobro_pena,");
		stringSqlQuery.append("                       sum(cp.iva) cobro_iva_pena");
		stringSqlQuery.append("                  from penalizaciones p");
		stringSqlQuery.append("                  left join cobros_penalizacion cp on cp.id_penalizacion = p.id_penalizacion");
		stringSqlQuery.append("                  inner join det_cobros dc on dc.id_det_cobro = cp.id_det_cobro and dc.id_tipo_aplicacion_cobro in (1, 2, 3, 4, 5, 6, 10, 11, 12)");
		stringSqlQuery.append("                  where p.id_oper = :idOper ");
		stringSqlQuery.append("                  group by p.id_oper, aux_1");
		stringSqlQuery.append("      ) ccp on ccp.id_penalizacion = p.id_penalizacion");
		stringSqlQuery.append("      where (round(a.amortizacion + a.extra + a.interes + a.iva,2) > round(nvl(cobro_amortizacion, 0) + nvl(cobro_interes, 0) + nvl(cobro_iva, 0),2) )");
		stringSqlQuery.append("      and fecha_fin + 1 < sysdate");
		stringSqlQuery.append(") si ");
		stringSqlQuery.append("group by si.id_oper");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper",idOper);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSaldosImpagados.class);
	}
	
}
