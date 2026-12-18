package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlImpagadosPendientes;

public class SaldosPendientesSqlFilter extends SqlFilter{
	private Long idOper;
	
	public SaldosPendientesSqlFilter(Long idOper) {
		this.idOper = idOper;
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlImpagadosPendientes.class);
		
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
		
		stringSqlQuery.append(" select id_Oper  ");
		stringSqlQuery.append(" , sum(Case When Fecha_Fin + 1 < Sysdate Then Saldo_Amortizacion Else 0 End) impagado_amortiza  ");
		stringSqlQuery.append(" , sum(Case When Fecha_Fin + 1 < Sysdate Then Saldo_Interes Else 0 End) impagado_interes  ");
		stringSqlQuery.append(" , sum(Case When Fecha_Fin + 1 < Sysdate Then Saldo_iva Else 0 End) impagado_iva  ");
		stringSqlQuery.append(" , sum(Saldo_Amortizacion+Saldo_Interes+Saldo_iva) pendiente_total   ");
		stringSqlQuery.append(" , sum(Saldo_Amortizacion) pendiente_amortiza   ");
		stringSqlQuery.append(" , sum(Saldo_Interes) pendiente_interes   ");
		stringSqlQuery.append(" , sum(Saldo_iva) pendiente_iva   ");
		stringSqlQuery.append(" from   ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select A.Id_Oper, fecha_fin, amortizacion + extra - Nvl(Cobro_Amortizacion,0) Saldo_Amortizacion  ");
		stringSqlQuery.append(" , interes - Nvl(Cobro_interes,0) Saldo_interes  ");
		stringSqlQuery.append(" , iva - Nvl(Cobro_iva,0) Saldo_iva   ");
		stringSqlQuery.append(" from Amortizaciones a   ");
		stringSqlQuery.append(" left Join   ");
		stringSqlQuery.append(" (   ");
		stringSqlQuery.append(" select Id_Oper, Numero_Recibo  ");
		stringSqlQuery.append(" , sum(Amortizacion) Cobro_Amortizacion  ");
		stringSqlQuery.append(" , sum(Interes) Cobro_Interes  ");
		stringSqlQuery.append(" , sum(iva) cobro_iva   ");
		stringSqlQuery.append(" from Cobros_Amortizacion   ");
		stringSqlQuery.append(" group By Id_Oper, Numero_Recibo   ");
		stringSqlQuery.append(" )Ca On A.Id_Oper = Ca.Id_Oper And A.Numero_Recibo = Ca.Numero_Recibo where A.Id_Oper ="+getIdOper()+" ");
		stringSqlQuery.append(" ) group by Id_Oper   ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		
	}

	public Long getIdOper() {
		return idOper;
	}

	public void setIdOper(Long idOper) {
		this.idOper = idOper;
	}
	
	

}
