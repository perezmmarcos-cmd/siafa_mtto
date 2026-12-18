package finanmadrid.persistencia.filters.consultas;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlSaldosAmortiza;

public class DatosOperacionSaldoNoDevengadoSqlFilter extends SqlFilter {
	private Long idOper;
	
	public DatosOperacionSaldoNoDevengadoSqlFilter(Long idOper) {
		super();
		this.idOper = idOper;
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addProjection(java.lang.StringBuilder)
	 */
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select  ");
		stringSqlQuery.append(" l.id_Oper ");
		stringSqlQuery.append(" , sum(l.Saldo_Amortizacion) Saldo_Insoluto ");
		stringSqlQuery.append(" , sum(Case When l.Fecha_Fin + 1 < Sysdate Then l.Saldo_Amortizacion Else 0 End) Vencido ");
		stringSqlQuery.append(" , sum(Case When l.Fecha_Fin + 1 >= Sysdate Then l.Saldo_Amortizacion Else 0 End) No_Devengado ");
		stringSqlQuery.append(" , sum(Case When l.Fecha_Fin + 1 < Sysdate Then l.Saldo_Amortizacion + l.Saldo_Interes + l.Saldo_iva Else 0 End) pendiente  ");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addRequiredRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from  (  ");
		stringSqlQuery.append(" 	select  ");
		stringSqlQuery.append(" 	  a.Id_Oper ");
		stringSqlQuery.append(" 	, a.fecha_fin ");
		stringSqlQuery.append(" 	, a.amortizacion + a.extra - Nvl(ca.Cobro_Amortizacion,0) Saldo_Amortizacion ");
		stringSqlQuery.append(" 	, a.interes - Nvl(ca.Cobro_interes,0) Saldo_interes ");
		stringSqlQuery.append(" 	, a.iva - Nvl(ca.Cobro_iva,0) Saldo_iva  ");
		stringSqlQuery.append(" 	from Amortizaciones a  ");
		stringSqlQuery.append(" 	left Join ( ");
		stringSqlQuery.append(" 		select  ");
		stringSqlQuery.append(" 		  cam.Id_Oper ");
		stringSqlQuery.append(" 		, cam.Numero_Recibo ");
		stringSqlQuery.append(" 		, sum(cam.Amortizacion) Cobro_Amortizacion ");
		stringSqlQuery.append(" 		, sum(cam.Interes) Cobro_Interes ");
		stringSqlQuery.append(" 		, sum(cam.iva) cobro_iva  ");
		stringSqlQuery.append(" 		from Cobros_Amortizacion cam ");
		stringSqlQuery.append(" 		group By cam.Id_Oper, cam.Numero_Recibo  ");
		stringSqlQuery.append(" 	) Ca On A.Id_Oper = Ca.Id_Oper And A.Numero_Recibo = Ca.Numero_Recibo ");
		stringSqlQuery.append(" 	where A.Id_Oper = :idOper  ");
		stringSqlQuery.append(" ) l ");
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalRestrictions(java.lang.StringBuilder)
	 */
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addOptionalParameters(org.hibernate.Query)
	 */
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
		
	}

	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addGrouping(java.lang.StringBuilder)
	 */
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by Id_Oper  ");
	}
	
	/*
	 * (non-Javadoc)
	 * @see finanmadrid.persistencia.filters.SqlFilter#addEntidad(org.hibernate.SQLQuery)
	 */
	@Override	
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSaldosAmortiza.class);
	}
}
