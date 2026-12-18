package finanmadrid.persistencia.filters.cobros;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlDatosComi;

public class NominalPagadoCovidDeudaSqlFilter extends SqlFilter {	

	public NominalPagadoCovidDeudaSqlFilter() {
		
	}
	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" (sum(tabla.AMORTIZACION+tabla.interes+tabla.IVA+tabla.EXTRA)-sum(tabla.pago_capital+tabla.pago_interes+tabla.PAGO_IVA)) comision ");
		stringSqlQuery.append(" ,(COVID.interes_covid_deuda + COVID.iva_covid_deuda) iva ");
		stringSqlQuery.append(" ,tabla.id_oper, null id_pros_oper, null recibo ");
		stringSqlQuery.append(" from FMATF_T_CONTINGENCIA_DETALLE contin ");
		stringSqlQuery.append(" inner join VW_TABLA_AMORTIZA tabla on tabla.id_oper = contin.id_oper ");
		stringSqlQuery.append(" left join( ");
		stringSqlQuery.append(" select     ");
		stringSqlQuery.append(" (nvl(COMI.original_comision_interes,0)) - (nvl(RIO.comision,0))  interes_covid_deuda    ");
		stringSqlQuery.append(" ,(nvl(COMI.original_comision_iva,0)) - (nvl(RIO.iva_comision,0))  iva_covid_deuda    ");
		stringSqlQuery.append(" ,aa.id_oper ");
		stringSqlQuery.append(" from operaciones aa      ");
		stringSqlQuery.append(" left join(     ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" bb.id_oper ");
		stringSqlQuery.append(" , nvl(sum(bb.comision),0) comision    ");
		stringSqlQuery.append(" , nvl(sum(bb.iva_comision),0)  iva_comision      ");
		stringSqlQuery.append(" from fmatf_t_saldo_comision_interes bb  ");
		stringSqlQuery.append(" group by bb.id_oper   ");
		stringSqlQuery.append(" )RIO on aa.id_oper = RIO.id_oper  ");
		stringSqlQuery.append(" left join(     ");
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" co.original_comision_interes ");
		stringSqlQuery.append(" ,co.original_comision_iva ");
		stringSqlQuery.append(" ,o.id_oper ");
		stringSqlQuery.append(" from prospecto_operaciones pro  ");
		stringSqlQuery.append(" inner join operaciones o on pro.id_pros_oper =o.id_pros_oper ");
		stringSqlQuery.append(" inner join vw_pros_vehiculo_cotizacion vw on pro.id_pros_oper = vw.id_pros_oper  ");
		stringSqlQuery.append(" inner join cotizaciones co on vw.id_cotizacion = co.id_cotizacion ");
		stringSqlQuery.append(" )COMI on aa.id_oper = COMI.id_oper    ");
		stringSqlQuery.append(" )COVID on tabla.id_oper = COVID.id_oper ");
		stringSqlQuery.append(" having (sum(tabla.AMORTIZACION+tabla.interes+tabla.IVA+tabla.EXTRA)-sum(tabla.pago_capital+tabla.pago_interes+tabla.PAGO_IVA)) <= 1  ");
		stringSqlQuery.append(" and  (COVID.interes_covid_deuda + COVID.iva_covid_deuda) > 0 ");
		stringSqlQuery.append(" group by COVID.interes_covid_deuda ");
		stringSqlQuery.append(" ,COVID.iva_covid_deuda ");
		stringSqlQuery.append(" ,tabla.id_oper ");
	
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}


	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
		
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlDatosComi.class);

	}
	
}
