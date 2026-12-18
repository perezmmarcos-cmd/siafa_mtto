package finanmadrid.persistencia.filters.autorizaciones.solicitudesAnteriores;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaAmortizaciones;

public class ConsultaAmortizacionesSqlFilter extends SqlFilter {

private Long idProsOper;
	
	public ConsultaAmortizacionesSqlFilter(){
		super();
	}
	
	public ConsultaAmortizacionesSqlFilter(Long idProsOper){
		super();
		this.idProsOper = idProsOper;
	}
	
	
	protected void addCountProjection(StringBuilder stringSqlQuery) {}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select xy.numero_recibo as NUMERO_RECIBO, ");
		stringSqlQuery.append(" xy.fecha_inicio as FECHA_INICIO, ");
		stringSqlQuery.append(" xy.fecha_fin as FECHA_FIN, ");
		stringSqlQuery.append(" xy.amortizacion as COBRO_AMORTIZACION, ");
		stringSqlQuery.append(" xy.iva as COBRO_IVA, ");
		stringSqlQuery.append(" xy.interes as COBRO_INTERES, ");
		stringSqlQuery.append(" ca.pago_amortizacion as PAGO_AMORTIZACION, ");
		stringSqlQuery.append(" ca.pago_interes as PAGO_INTERES, ");
		stringSqlQuery.append(" ca.pago_iva as PAGO_IVA, ");
		stringSqlQuery.append(" dc.id_det_cobro as ID_DET_COBRO, ");
		stringSqlQuery.append(" c.id_cobro as ID_COBRO, ");
		stringSqlQuery.append(" tc.id_tipo_cobro as ID_TIPO_COBRO ");
	}
	
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from( ");
		stringSqlQuery.append(" select * from amortizaciones am ");
		stringSqlQuery.append(" where am.id_oper in ( select o.id_oper from operaciones o where o.id_pros_oper = :idProsOper ) ");
		stringSqlQuery.append(" ) xy ");
		stringSqlQuery.append(" inner join vw_cobros_amortizados ca on ca.id_oper = xy.id_oper and ca.numero_recibo = xy.numero_recibo ");
		stringSqlQuery.append(" left join det_cobros dc on dc.id_det_cobro = ca.id_det_cobro ");
		stringSqlQuery.append(" left join cobros c on c.id_cobro = dc.id_cobro ");
		stringSqlQuery.append(" left join cat_tipos_cobro tc on tc.id_tipo_cobro = c.id_tipo_cobro ");
		stringSqlQuery.append(" order by xy.numero_recibo ");
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {}
	
	@Override
	protected void addOptionalParameters(Query query) {
		if(this.idProsOper != null){
			query.setParameter("idProsOper", idProsOper);
		}
		
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlConsultaAmortizaciones.class);
	}
	
}
