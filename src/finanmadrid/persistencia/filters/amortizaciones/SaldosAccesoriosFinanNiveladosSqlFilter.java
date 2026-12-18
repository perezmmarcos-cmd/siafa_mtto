package finanmadrid.persistencia.filters.amortizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlSaldosVidaAutoCapital;

public class SaldosAccesoriosFinanNiveladosSqlFilter extends SqlFilter {
	
	private Long idOper; 
	private Long numeroRecibo;
	
	
	public SaldosAccesoriosFinanNiveladosSqlFilter(Long idOper) {
		this.idOper = idOper;
	}
	
	public SaldosAccesoriosFinanNiveladosSqlFilter(Long idOper, Long numeroRecibo) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        select  ");
		stringSqlQuery.append("         sum(case when de.ID_ACCESORIO=2 then de.CAPITAL else 0 end) saldo_capital_auto ");
		stringSqlQuery.append("        ,sum(case when de.ID_ACCESORIO=3 then de.CAPITAL else 0 end) saldo_capital_vida ");
		stringSqlQuery.append("        ,sum(case when de.ID_ACCESORIO=1 then de.CAPITAL else 0 end) saldo_principal ");
		stringSqlQuery.append("        ,sum(case when de.ID_ACCESORIO=4 then de.CAPITAL else 0 end) saldo_comision_apertura ");
		stringSqlQuery.append("        ,sum(case when de.ID_ACCESORIO=5 then de.CAPITAL else 0 end) saldo_comision_apertura_iva ");
		
		stringSqlQuery.append("        , de.id_oper ");
	
	}


	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        from FMATF_T_AMORTIZACIONES_DETALLE de ");
		stringSqlQuery.append("        where de.id_oper = :idOper ");
		
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (numeroRecibo != null) {
			stringSqlQuery.append("and de.numero_recibo >= :numeroRecibo ");
		}
		
		stringSqlQuery.append("group by de.id_oper ");
				
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
		
		if (numeroRecibo != null) {
			query.setParameter("numeroRecibo", numeroRecibo);	
		}
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlSaldosVidaAutoCapital.class);
		
	}

	
	
}
