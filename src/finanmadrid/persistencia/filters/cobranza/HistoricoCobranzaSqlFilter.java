package finanmadrid.persistencia.filters.cobranza;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.SqlHistoricoCobranza;

public class HistoricoCobranzaSqlFilter extends SqlFilter {
	
	private Long periodo;
	private Long idCartera;


	public HistoricoCobranzaSqlFilter(Long periodo, Long idCartera) {
		super();
		this.periodo = periodo;
		this.idCartera = idCartera;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select ");
		stringSqlQuery.append("  de.id_oper ");
		stringSqlQuery.append(" ,ca.descripcion                          cartera ");
		stringSqlQuery.append(" ,op.numero_contrato                      numero_contrato ");
		stringSqlQuery.append(" ,de.impagados                            numero_impagados                                                                                      ");
		stringSqlQuery.append(" ,nvl(de.monto,0)                         monto_entrada ");
		stringSqlQuery.append(" ,de.id_cobranza                          periodo_cobranza ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from detalle_cartera de ");
		stringSqlQuery.append(" inner join cartera ca on de.id_cartera = ca.id_cartera ");
		stringSqlQuery.append(" inner join operaciones op on de.id_oper = op.id_oper  ");
		stringSqlQuery.append(" where de.id_cobranza = "+periodo+" and de.id_cartera = "+idCartera+" ");		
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
		query.addEntity(SqlHistoricoCobranza.class);
	}

}
