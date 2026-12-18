package finanmadrid.persistencia.filters.regulatorios.eprc;

import org.hibernate.Query;
import org.hibernate.SQLQuery;

import finanmadrid.persistencia.filters.SqlFilter;
import finanmadrid.persistencia.pojo.reportes.eprc.SqlPorcentajeSaldoSinAtrasos;

/**
 * 
 * @author MCHAVEZ
 * @since 27/03/2023
 *
 */
public class PorcentajeSaldoSinAtrasosIpacSqlFilter extends SqlFilter {
	
	
	private Long idOper;
	private Long idPeriodo;
	

	public PorcentajeSaldoSinAtrasosIpacSqlFilter(Long idOper, Long idPeriodo) {
		super();
		this.idOper = idOper;
		this.idPeriodo = idPeriodo;

	}

	
	@Override
	protected void addProjection(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" select ec.id_oper, ec.saldo_cartera, ec.recibos_impagados   ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringSqlQuery) {
		stringSqlQuery.append(" from fmatf_t_eprc_cibco_comercial ec  ");

		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringSqlQuery) {		
		stringSqlQuery.append(" where ec.id_oper = :idOper and id_periodo in (:idPeriodo - 1, :idPeriodo - 2, :idPeriodo - 3, :idPeriodo - 4 )  ");
	}
	
	@Override
	protected void addOptionalParameters(Query query) {
		
		query.setParameter("idOper", idOper);
		query.setParameter("idPeriodo", idPeriodo);

	}
	
	@Override
	protected void addGrouping(StringBuilder stringSqlQuery) {
	}
	
	@Override
	protected void addEntidad(SQLQuery query) {
		query.addEntity(SqlPorcentajeSaldoSinAtrasos.class);
	}

}

