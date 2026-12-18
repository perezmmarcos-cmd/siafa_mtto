package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlCalculadoContraAsignado;

public class ConsultaCalculadoContraAsignadoSqlFilter extends SqlFilter {
	
	public ConsultaCalculadoContraAsignadoSqlFilter() {
		super();
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlCalculadoContraAsignado.class);
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addOptionalParameters(Query query) {
		
				
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	 rownum indicador  ");
		stringSqlQuery.append("	,pe.id_oper ");
		stringSqlQuery.append("	,nvl(pe.importe,0) + nvl(iva,0) monto_asignado ");
		stringSqlQuery.append("	,nvl(calculo.monto_calculado,0) monto_calculado ");
		stringSqlQuery.append("	,pe.AUD_USUARIO ");
		stringSqlQuery.append("	,pe.ID_PENALIZACION ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
		stringSqlQuery.append("	from penalizaciones pe ");
		stringSqlQuery.append("	inner join( ");
		stringSqlQuery.append("	select  ");
		stringSqlQuery.append("	sum(de.monto_calculado)monto_calculado  ");
		stringSqlQuery.append("	,de.id_oper ");
		stringSqlQuery.append("	,de.numero_recibo ");
		stringSqlQuery.append("	from fmatf_t_impago_mora_calculado de ");
		stringSqlQuery.append("	group by de.id_oper ");
		stringSqlQuery.append("	,de.numero_recibo ");
		stringSqlQuery.append("	order by de.numero_recibo ");
		stringSqlQuery.append("	)calculo on pe.id_oper = calculo.id_oper and pe.AUX_1 = calculo.numero_recibo  ");
		stringSqlQuery.append("	where (nvl(pe.importe,0) + nvl(iva,0)) <> nvl(calculo.monto_calculado,0) ");
		stringSqlQuery.append("	and pe.AUD_USUARIO is null ");
		stringSqlQuery.append("	and (nvl(pe.importe,0) + nvl(iva,0)) <> 0 ");


	}

}
