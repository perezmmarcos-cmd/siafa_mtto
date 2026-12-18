package finanmadrid.persistencia.filters.autorizaciones.solicitudesAnteriores;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlConsultaAmortizaciones;

public class ConsultaAmortizacionesTodoSqlFilter extends SqlFilter {

private Long idOper;
	
	public ConsultaAmortizacionesTodoSqlFilter(){
		super();
	}
	
	public ConsultaAmortizacionesTodoSqlFilter(Long idOper){
		super();
		this.idOper = idOper;
	}
	
	
	protected void addCountProjection(StringBuilder stringSqlQuery) {}
	
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("select  ");
		stringSqlQuery.append("aaa.numero_recibo NUMERO_RECIBO ");
		stringSqlQuery.append(",aaa.fecha_inicio FECHA_INICIO ");
		stringSqlQuery.append(",aaa.fecha_fin FECHA_FIN ");
		stringSqlQuery.append(",aaa.amortizacion COBRO_AMORTIZACION ");
		stringSqlQuery.append(",aaa.interes COBRO_INTERES ");
		stringSqlQuery.append(",aaa.iva COBRO_IVA ");
		stringSqlQuery.append(",aaa.pago_capital PAGO_AMORTIZACION ");
		stringSqlQuery.append(",aaa.pago_interes PAGO_INTERES ");
		stringSqlQuery.append(",aaa.pago_iva PAGO_IVA ");
		stringSqlQuery.append(", NULL ID_DET_COBRO ");
		stringSqlQuery.append(", NULL ID_COBRO ");
		stringSqlQuery.append(", NULL ID_TIPO_COBRO ");
	}
	
	
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from VW_TABLA_AMORTIZA aaa where aaa.id_oper = "+idOper+" ");
		stringSqlQuery.append(" order by aaa.numero_recibo asc ");

	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {}
	
	@Override
	protected void addOptionalParameters(Query query) {
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {}

	@Override
	protected void addEntidad(SQLQuery query) {
		
		query.addEntity(SqlConsultaAmortizaciones.class);
	}
	
}
