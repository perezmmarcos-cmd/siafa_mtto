package finanmadrid.persistencia.filters.procesos.comisiones;

import org.hibernate.Query;

import finanmadrid.persistencia.filters.HqlFilter;

public class ComisionistaPorRfcOperacionHqlFilter extends HqlFilter{
	private Long idOper;
	private String rfc;

	
	public ComisionistaPorRfcOperacionHqlFilter(Long idOper, String rfc){
		super();
		this.idOper = idOper;
		this.rfc = rfc;
	}
	
	
	@Override
	protected void addOptionalParameters(Query query) {
		query.setParameter("idOper", idOper);
		query.setParameter("rfc", rfc);
		
	}


	@Override
	protected void addProjection(StringBuilder stringHqlQuery) {
		stringHqlQuery.append("select catc.idComisionista ");
		
	}

	@Override
	protected void addRequiredRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append(" from Operaciones as o ");
		stringHqlQuery.append(" inner join o.relComisionistaOperacioneses as relc ");
		stringHqlQuery.append(" inner join relc.id.catComisionistas as catc ");
		
	}
	
	@Override
	protected void addOptionalRestrictions(StringBuilder stringHqlQuery) {
		stringHqlQuery.append(" where catc.comRfc = :rfc and o.idOper = :idOper ");
		
	}

	
	
}
