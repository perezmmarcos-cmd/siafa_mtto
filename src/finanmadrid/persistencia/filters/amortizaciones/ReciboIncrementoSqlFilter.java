package finanmadrid.persistencia.filters.amortizaciones;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.amortizacion.SqlReciboIncremento;

/**
 * 
 * @author amarroqu
 *
 */
public class ReciboIncrementoSqlFilter extends SqlFilter {

	private Long idOper;
	private Long numeroRecibo;

	public ReciboIncrementoSqlFilter(Long idOper,Long numeroRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" Select A.Id_Oper, A.Numero_Recibo ");
		stringSqlQuery.append(", Sum(Case When Ps.Id_Tipo_Seguro = 1 Then Cs.Prima_Total Else 0 End) monto_Auto ");
		stringSqlQuery.append(", sum(case when ps.id_tipo_seguro = 2 then cs.prima_total else 0 end) monto_vida ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {

		stringSqlQuery.append(" From Amortizaciones A ");
		stringSqlQuery.append(" Left Join Fmatf_T_Rel_Amortiza_Seguro Ras On A.Id_Oper = Ras.Id_Oper And A.Numero_Recibo = Ras.Numero_Recibo ");
		stringSqlQuery.append(" Left Join Fmatf_T_Poliza_Seguros Ps on ras.ID_POLIZA_SEGUROS = ps.ID_POLIZA_SEGUROS ");
		stringSqlQuery.append(" left join Fmatf_T_Cotizacion_Seguro cs on ps.id_cotizacion_seguro = cs.id_cotizacion_seguro ");
		stringSqlQuery.append(" where ps.id_estatus_poliza = 1 ");

	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" and a.id_oper = :idOper ");
		stringSqlQuery.append(" and a.numero_recibo = :numeroRecibo ");
				
	}

	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper",idOper);
		 query.setParameter("numeroRecibo",numeroRecibo);	 
	}

	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" group by A.Id_Oper, A.Numero_Recibo ");
	}

	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlReciboIncremento.class);
		
	}

}
