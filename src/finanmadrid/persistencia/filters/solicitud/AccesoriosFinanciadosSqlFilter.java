package finanmadrid.persistencia.filters.solicitud;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlAccesorios;

public class AccesoriosFinanciadosSqlFilter extends SqlFilter {
	
	private Long idProsOper; 
	
	public AccesoriosFinanciadosSqlFilter(Long idProsOper) {
		this.idProsOper = idProsOper;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
	
		stringSqlQuery.append("	  select v.id_pros_oper ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 1 then t.monto else 0.0 end ) AUTO ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 2 then t.monto else 0.0 end ) SEGURO_DE_VIDA ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 3 then t.monto else 0.0 end ) SEGURO_DE_AUTO ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 4 then t.monto else 0.0 end / (ci.valor + 1)) COMISION_APERTURA ");
		stringSqlQuery.append("  , SUM((case when  coa.id_accesorio_financiado = 4 then t.monto else 0.0 end / (ci.valor + 1))* ci.valor)  IVA_COMISION_APERTURA ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 5 then ''|| t.monto || '' else '0.0' end ) LOCALIZADOR ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 6 then t.monto else 0.0 end ) GARANTIA_EXTENDIDA ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 7 then t.monto else 0.0 end ) ACCESORIOS ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 8 then t.monto else 0.0 end ) SEGURO_ESPECIAL ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 9 then t.monto else 0.0 end ) ASISTENCIA_INTEGRAL ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 10 then t.monto else 0.0 end ) GARANTIA_ESTETICA ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 11 then t.monto else 0.0 end ) PLUS_KEY ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 12 then t.monto else 0.0 end ) CERO_DEDUCIBLE ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 13 then t.monto else 0.0 end ) LLANTA_RIN ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 14 then t.monto else 0.0 end ) ASISTENCIA_FUNERARIA ");
		stringSqlQuery.append("  , SUM(case when  coa.id_accesorio_financiado = 15 then t.monto else 0.0 end ) CAR_COVER ");

	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("from vw_pros_vehiculo_cotizacion v ");
		stringSqlQuery.append("inner join residencia_movtos_cotizacion t on v.id_cotizacion = t.id_cotizacion ");
		stringSqlQuery.append("inner join CAT_OPCIONES_ACCESORIOS coa on t.id_opcion_accesorio = coa.id_opcion_accesorio ");
		stringSqlQuery.append("inner join cat_accesorios_financiados caf on coa.id_accesorio_financiado = caf.id_accesorio_financiado ");
		stringSqlQuery.append("inner join cotizaciones c on v.id_cotizacion = c.id_cotizacion ");
		stringSqlQuery.append("inner join cat_iva ci on c.cve_iva = ci.cve_iva ");
	}

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("where t.id_forma_liquidacion = 1 ");
		stringSqlQuery.append("and v.id_pros_oper = :idProsOper ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idProsOper", idProsOper);
	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("group by v.id_pros_oper "); 
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlAccesorios.class);

	}

	

	
	
}
