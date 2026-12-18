package finanmadrid.persistencia.filters.amortizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlSaldosVidaAutoCapital;

public class SaldosTablaReversoMemoriaNiveladosSqlFilter extends SqlFilter {
	
	private Long idOper; 
	private Long numeroRecibo;
	private Long conteoEjecucion;
	
	
	public SaldosTablaReversoMemoriaNiveladosSqlFilter(Long idOper) {
		this.idOper = idOper;
	}
	
	public SaldosTablaReversoMemoriaNiveladosSqlFilter(Long idOper, Long numeroRecibo) {
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	public SaldosTablaReversoMemoriaNiveladosSqlFilter(Long idOper, Long numeroRecibo, Long conteoEjecucion) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
		this.conteoEjecucion = conteoEjecucion;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        select  ");
		stringSqlQuery.append("         sum(case when de.ID_ACCESORIO=2 then de.AMORTIZACION else 0 end) saldo_capital_auto ");
		stringSqlQuery.append("        ,sum(case when de.ID_ACCESORIO=3 then de.AMORTIZACION else 0 end) saldo_capital_vida ");
		stringSqlQuery.append("        ,sum(case when de.ID_ACCESORIO=1 then de.AMORTIZACION else 0 end) saldo_principal ");
		stringSqlQuery.append("        ,sum(case when de.ID_ACCESORIO=4 then de.AMORTIZACION else 0 end) saldo_comision_apertura ");
		stringSqlQuery.append("        ,sum(case when de.ID_ACCESORIO=5 then de.AMORTIZACION else 0 end) saldo_comision_apertura_iva ");
		stringSqlQuery.append("        , de.id_oper ");
	
	}


	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append("        from fmatf_t_amortiza_mensualidad_nivelada de ");
		stringSqlQuery.append("        where de.id_oper = :idOper ");
		
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		if (numeroRecibo != null) {
			stringSqlQuery.append("and de.numero_recibo >= :numeroRecibo ");
		}
		if (conteoEjecucion != null) {
			stringSqlQuery.append("and de.conteo_ejecucion = :conteoEjecucion ");
		}
		stringSqlQuery.append("group by de.id_oper ");
				
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
		
		if (numeroRecibo != null) {
			query.setParameter("numeroRecibo", numeroRecibo);	
		}
		if (conteoEjecucion != null) {
			query.setParameter("conteoEjecucion", conteoEjecucion);	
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
