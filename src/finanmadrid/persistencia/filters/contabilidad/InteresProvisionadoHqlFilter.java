package finanmadrid.persistencia.filters.contabilidad;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

/**
 * 
 * @author amarroqu
 *
 */
public class InteresProvisionadoHqlFilter extends HqlFilter {

	private Long idOper;
	private Long numeroRecibo;
	

	public InteresProvisionadoHqlFilter(Long idOper, Long numeroRecibo) {
		super();
		this.idOper = idOper;
		this.numeroRecibo = numeroRecibo;
	}

	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select new finanmadrid.persistencia.pojo.SqlProvisionIntereses( ");
		stringHqlQuery.append(" op.idOper  ");
		stringHqlQuery.append(", ac.numeroRecibo ");
		stringHqlQuery.append(", sum(case when ccc.idCuenta in (13190800,13190500,13720100,13720200) then case when ac.naturaleza = 'C' then -ac.importe else ac.importe end else 0 end)  ");
		stringHqlQuery.append(", sum(case when ccc.idCuenta in (14030002,14030100,14030200,14040200) then case when ac.naturaleza = 'C' then -ac.importe else ac.importe end else 0 end)  ");
		stringHqlQuery.append(")  ");
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("from AsientosContables ac ");
		stringHqlQuery.append("inner join ac.catTransacciones as ct ");
		stringHqlQuery.append("inner join ct.catProcesos as cp ");
		stringHqlQuery.append("inner join ac.catCuentasContables as ccc ");
		stringHqlQuery.append("inner join ac.operaciones as op ");
		stringHqlQuery.append("where ccc.idCuenta in (13190800,13190500,13720100,13720200,14030002,14030100,14030200,14040200) ");
		stringHqlQuery.append("and cp.idProceso = 6 ");
	}
	

	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("and  op.idOper = :idOper ");
		stringHqlQuery.append("and  ac.numeroRecibo = :numeroRecibo ");
		stringHqlQuery.append("group by  op.idOper, ac.numeroRecibo ");
	}

	@Override
	protected void addOptionalParameters(Query query) {
			 query.setParameter("idOper",idOper);
			 query.setParameter("numeroRecibo",numeroRecibo);
	}

}
